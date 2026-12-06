package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class h4d implements td, rl3 {
    public final i4d a;

    public h4d(i4d i4dVar) {
        this.a = i4dVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        ata ataVar;
        ata ataVar2;
        int i2;
        String str;
        i4d i4dVar = this.a;
        WallpapersListActivity wallpapersListActivity = i4dVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        wd wdVar2 = new wd(3, null, parentActivity);
        wallpapersListActivity.M = wdVar2;
        wdVar2.j0 = false;
        wdVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof k4d) {
                k4d k4dVar = (k4d) valueAt;
                TLRPC.WallPaper wallPaper = k4dVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    gk7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new hj7(messagesStorage, k4dVar.k.id, (byte) 3));
                    wallpapersListActivity.c0.remove(k4dVar);
                    wallpapersListActivity.a0.remove(k4dVar.a());
                } else {
                    valueAt = wallPaper;
                }
            }
            if (valueAt instanceof TLRPC.WallPaper) {
                iArr[0] = iArr[0] + 1;
                TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) valueAt;
                TL_account.saveWallPaper savewallpaper = new TL_account.saveWallPaper();
                savewallpaper.settings = new TLRPC.TL_wallPaperSettings();
                savewallpaper.unsave = true;
                if (valueAt instanceof TLRPC.TL_wallPaperNoFile) {
                    TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                    tL_inputWallPaperNoFile.id = wallPaper2.id;
                    savewallpaper.wallpaper = tL_inputWallPaperNoFile;
                } else {
                    TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                    tL_inputWallPaper.id = wallPaper2.id;
                    tL_inputWallPaper.access_hash = wallPaper2.access_hash;
                    savewallpaper.wallpaper = tL_inputWallPaper;
                }
                String str2 = wallPaper2.slug;
                if (str2 != null && str2.equals(wallpapersListActivity.P)) {
                    if (svb.g1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.P = str;
                    svb.I.v(null);
                    svb.u1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(savewallpaper, new xza(i4dVar, iArr, (byte) 28));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.E0(true);
        }
        longSparseArray.clear();
        ataVar = ((e) wallpapersListActivity).simpleActionBar;
        ataVar.L();
        ataVar2 = ((e) wallpapersListActivity).simpleActionBar;
        ataVar2.x(true);
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        ata ataVar;
        ata ataVar2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String b;
        WallpapersListActivity wallpapersListActivity = this.a.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < longSparseArray.size(); i9++) {
            Object valueAt = longSparseArray.valueAt(i9);
            if (valueAt instanceof TLRPC.TL_wallPaper) {
                Typeface typeface = ul.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + qh7.s1(uic.t0).P2 + "/bg/" + tL_wallPaper.slug;
                StringBuilder sb2 = new StringBuilder();
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                if (wallPaperSettings != null) {
                    if (wallPaperSettings.blur) {
                        sb2.append("blur");
                    }
                    if (tL_wallPaper.settings.motion) {
                        if (sb2.length() > 0) {
                            sb2.append("+");
                        }
                        sb2.append("motion");
                    }
                }
                if (sb2.length() > 0) {
                    StringBuilder l = f10.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof k4d) {
                b = ((k4d) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        ataVar = ((e) wallpapersListActivity).simpleActionBar;
        ataVar.L();
        ataVar2 = ((e) wallpapersListActivity).simpleActionBar;
        ataVar2.x(true);
        if (arrayList.size() <= 1) {
            long j = ((fk7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != uic.h(i5).e() && charSequence == null) {
                long j2 = ((fk7) arrayList.get(0)).a;
                Bundle k = gu2.k("scrollToTopOnResume", true);
                if (ai3.B(j2)) {
                    k.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (ai3.D(j2)) {
                        k.putLong("user_id", j2);
                    } else if (ai3.y(j2)) {
                        k.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!qh7.s1(i6).C(k, xl3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                yt7.f(i7).k(yt7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new gw1(k), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                vea.B(i8).q0(tea.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.I0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((fk7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                vea.B(i4).q0(tea.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                vea.B(i3).q0(tea.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        xl3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }
}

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
public final class i0d implements fd, ak3 {
    public final j0d a;

    public i0d(j0d j0dVar) {
        this.a = j0dVar;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        cpa cpaVar;
        cpa cpaVar2;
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
                Typeface typeface = hl.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + ef7.s1(wec.t0).N2 + "/bg/" + tL_wallPaper.slug;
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
                    StringBuilder l = b00.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof l0d) {
                b = ((l0d) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        cpaVar = ((e) wallpapersListActivity).simpleActionBar;
        cpaVar.x();
        cpaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        cpaVar2.o(true);
        if (arrayList.size() <= 1) {
            long j = ((th7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != wec.h(i5).e() && charSequence == null) {
                long j2 = ((th7) arrayList.get(0)).a;
                Bundle l2 = ls2.l("scrollToTopOnResume", true);
                if (ig3.B(j2)) {
                    l2.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (ig3.D(j2)) {
                        l2.putLong("user_id", j2);
                    } else if (ig3.y(j2)) {
                        l2.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!ef7.s1(i6).C(l2, gk3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                lq7.f(i7).k(lq7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new cv1(l2), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                kba.B(i8).q0(iba.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.H0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((th7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                kba.B(i4).q0(iba.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                kba.B(i3).q0(iba.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        gk3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        cpa cpaVar;
        cpa cpaVar2;
        int i2;
        String str;
        j0d j0dVar = this.a;
        WallpapersListActivity wallpapersListActivity = j0dVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        id idVar2 = new id(3, null, parentActivity);
        wallpapersListActivity.M = idVar2;
        idVar2.j0 = false;
        idVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof l0d) {
                l0d l0dVar = (l0d) valueAt;
                TLRPC.WallPaper wallPaper = l0dVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    uh7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.c(new wg7(messagesStorage, l0dVar.k.id, (byte) 3));
                    wallpapersListActivity.c0.remove(l0dVar);
                    wallpapersListActivity.a0.remove(l0dVar.a());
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
                    if (xrb.e1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.P = str;
                    xrb.I.v(null);
                    xrb.s1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(savewallpaper, new bwa(j0dVar, iArr, (byte) 28));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.D0(true);
        }
        longSparseArray.clear();
        cpaVar = ((e) wallpapersListActivity).simpleActionBar;
        cpaVar.x();
        cpaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        cpaVar2.o(true);
    }
}

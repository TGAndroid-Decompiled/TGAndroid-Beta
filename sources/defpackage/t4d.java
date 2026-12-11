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
public final class t4d implements ud, ul3 {
    public final u4d a;

    public t4d(u4d u4dVar) {
        this.a = u4dVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        qta qtaVar;
        qta qtaVar2;
        int i2;
        String str;
        u4d u4dVar = this.a;
        WallpapersListActivity wallpapersListActivity = u4dVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        ce ceVar2 = new ce(3, null, parentActivity);
        wallpapersListActivity.M = ceVar2;
        ceVar2.j0 = false;
        ceVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof w4d) {
                w4d w4dVar = (w4d) valueAt;
                TLRPC.WallPaper wallPaper = w4dVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    zk7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new ak7(messagesStorage, w4dVar.k.id, (byte) 3));
                    wallpapersListActivity.c0.remove(w4dVar);
                    wallpapersListActivity.a0.remove(w4dVar.a());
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
                    if (jwb.g1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.P = str;
                    jwb.I.v(null);
                    jwb.u1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(savewallpaper, new g1b(u4dVar, iArr, (byte) 27));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.F0(true);
        }
        longSparseArray.clear();
        qtaVar = ((e) wallpapersListActivity).simpleActionBar;
        qtaVar.L();
        qtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        qtaVar2.x(true);
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        qta qtaVar;
        qta qtaVar2;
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
                Typeface typeface = am.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + li7.s1(djc.t0).P2 + "/bg/" + tL_wallPaper.slug;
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
                    StringBuilder l = j10.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof w4d) {
                b = ((w4d) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        qtaVar = ((e) wallpapersListActivity).simpleActionBar;
        qtaVar.L();
        qtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        qtaVar2.x(true);
        if (arrayList.size() <= 1) {
            long j = ((yk7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != djc.h(i5).e() && charSequence == null) {
                long j2 = ((yk7) arrayList.get(0)).a;
                Bundle k = ku2.k("scrollToTopOnResume", true);
                if (fi3.B(j2)) {
                    k.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (fi3.D(j2)) {
                        k.putLong("user_id", j2);
                    } else if (fi3.y(j2)) {
                        k.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!li7.s1(i6).C(k, am3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                ru7.f(i7).k(ru7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new hw1(k), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                ifa.B(i8).q0(gfa.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.J0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((yk7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                ifa.B(i4).q0(gfa.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                ifa.B(i3).q0(gfa.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        am3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }
}

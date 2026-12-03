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
public final class k2d implements md, ll3 {
    public final l2d a;

    public k2d(l2d l2dVar) {
        this.a = l2dVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void n(pd pdVar, int i) {
        ara araVar;
        ara araVar2;
        int i2;
        String str;
        l2d l2dVar = this.a;
        WallpapersListActivity wallpapersListActivity = l2dVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        pd pdVar2 = new pd(3, null, parentActivity);
        wallpapersListActivity.M = pdVar2;
        pdVar2.j0 = false;
        pdVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof n2d) {
                n2d n2dVar = (n2d) valueAt;
                TLRPC.WallPaper wallPaper = n2dVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    oj7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.c(new qi7(messagesStorage, n2dVar.k.id, (byte) 3));
                    wallpapersListActivity.c0.remove(n2dVar);
                    wallpapersListActivity.a0.remove(n2dVar.a());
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
                    if (wtb.e1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.P = str;
                    wtb.I.v(null);
                    wtb.s1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(savewallpaper, new yxa(l2dVar, iArr, (byte) 28));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.E0(true);
        }
        longSparseArray.clear();
        araVar = ((e) wallpapersListActivity).simpleActionBar;
        araVar.M();
        araVar2 = ((e) wallpapersListActivity).simpleActionBar;
        araVar2.w(true);
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
        ara araVar;
        ara araVar2;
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
                Typeface typeface = ol.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + yg7.s1(xgc.t0).N2 + "/bg/" + tL_wallPaper.slug;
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
                    StringBuilder l = z00.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof n2d) {
                b = ((n2d) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        araVar = ((e) wallpapersListActivity).simpleActionBar;
        araVar.M();
        araVar2 = ((e) wallpapersListActivity).simpleActionBar;
        araVar2.w(true);
        if (arrayList.size() <= 1) {
            long j = ((nj7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != xgc.h(i5).e() && charSequence == null) {
                long j2 = ((nj7) arrayList.get(0)).a;
                Bundle l2 = wt2.l("scrollToTopOnResume", true);
                if (uh3.B(j2)) {
                    l2.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (uh3.D(j2)) {
                        l2.putLong("user_id", j2);
                    } else if (uh3.y(j2)) {
                        l2.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!yg7.s1(i6).C(l2, rl3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                ds7.f(i7).k(ds7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new bw1(l2), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                cda.B(i8).q0(ada.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.I0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((nj7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                cda.B(i4).q0(ada.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                cda.B(i3).q0(ada.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        rl3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }
}

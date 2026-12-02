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
public final class l2d implements md, ll3 {
    public final m2d a;

    public l2d(m2d m2dVar) {
        this.a = m2dVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void n(pd pdVar, int i) {
        bra braVar;
        bra braVar2;
        int i2;
        String str;
        m2d m2dVar = this.a;
        WallpapersListActivity wallpapersListActivity = m2dVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        pd pdVar2 = new pd(3, null, parentActivity);
        wallpapersListActivity.M = pdVar2;
        pdVar2.j0 = false;
        pdVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof o2d) {
                o2d o2dVar = (o2d) valueAt;
                TLRPC.WallPaper wallPaper = o2dVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    pj7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.c(new ri7(messagesStorage, o2dVar.k.id, (byte) 3));
                    wallpapersListActivity.c0.remove(o2dVar);
                    wallpapersListActivity.a0.remove(o2dVar.a());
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
                    if (xtb.e1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.P = str;
                    xtb.I.v(null);
                    xtb.s1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(savewallpaper, new zxa(m2dVar, iArr, (byte) 28));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.E0(true);
        }
        longSparseArray.clear();
        braVar = ((e) wallpapersListActivity).simpleActionBar;
        braVar.M();
        braVar2 = ((e) wallpapersListActivity).simpleActionBar;
        braVar2.w(true);
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        bra braVar;
        bra braVar2;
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
                b = "https://" + zg7.s1(ygc.t0).N2 + "/bg/" + tL_wallPaper.slug;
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
            } else if (valueAt instanceof o2d) {
                b = ((o2d) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        braVar = ((e) wallpapersListActivity).simpleActionBar;
        braVar.M();
        braVar2 = ((e) wallpapersListActivity).simpleActionBar;
        braVar2.w(true);
        if (arrayList.size() <= 1) {
            long j = ((oj7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != ygc.h(i5).e() && charSequence == null) {
                long j2 = ((oj7) arrayList.get(0)).a;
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
                    if (!zg7.s1(i6).C(l2, rl3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                es7.f(i7).k(es7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new bw1(l2), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                dda.B(i8).q0(bda.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.I0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((oj7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                dda.B(i4).q0(bda.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                dda.B(i3).q0(bda.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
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

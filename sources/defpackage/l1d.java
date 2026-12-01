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
public final class l1d implements ed, sk3 {
    public final m1d a;

    public l1d(m1d m1dVar) {
        this.a = m1dVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        kqa kqaVar;
        kqa kqaVar2;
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
                Typeface typeface = gl.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + fg7.s1(bgc.t0).N2 + "/bg/" + tL_wallPaper.slug;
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
                    StringBuilder l = m00.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof o1d) {
                b = ((o1d) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        kqaVar = ((e) wallpapersListActivity).simpleActionBar;
        kqaVar.M();
        kqaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        kqaVar2.x(true);
        if (arrayList.size() <= 1) {
            long j = ((ui7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != bgc.h(i5).e() && charSequence == null) {
                long j2 = ((ui7) arrayList.get(0)).a;
                Bundle l2 = et2.l("scrollToTopOnResume", true);
                if (bh3.B(j2)) {
                    l2.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (bh3.D(j2)) {
                        l2.putLong("user_id", j2);
                    } else if (bh3.y(j2)) {
                        l2.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!fg7.s1(i6).C(l2, yk3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                nr7.f(i7).k(nr7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new ov1(l2), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                nca.B(i8).q0(lca.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.H0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((ui7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                nca.B(i4).q0(lca.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                nca.B(i3).q0(lca.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        yk3Var.finishFragment();
        return true;
    }

    @Override
    public final void r(hd hdVar, int i) {
        kqa kqaVar;
        kqa kqaVar2;
        int i2;
        String str;
        m1d m1dVar = this.a;
        WallpapersListActivity wallpapersListActivity = m1dVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        hd hdVar2 = new hd(3, null, parentActivity);
        wallpapersListActivity.M = hdVar2;
        hdVar2.j0 = false;
        hdVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof o1d) {
                o1d o1dVar = (o1d) valueAt;
                TLRPC.WallPaper wallPaper = o1dVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    vi7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.c(new xh7(messagesStorage, o1dVar.k.id, (byte) 3));
                    wallpapersListActivity.c0.remove(o1dVar);
                    wallpapersListActivity.a0.remove(o1dVar.a());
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
                    if (ctb.e1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.P = str;
                    ctb.I.v(null);
                    ctb.s1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(savewallpaper, new fxa(m1dVar, iArr, (byte) 28));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.D0(true);
        }
        longSparseArray.clear();
        kqaVar = ((e) wallpapersListActivity).simpleActionBar;
        kqaVar.M();
        kqaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        kqaVar2.x(true);
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }
}

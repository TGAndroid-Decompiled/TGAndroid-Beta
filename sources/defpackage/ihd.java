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
public final class ihd implements wd, vo3 {
    public final jhd a;

    public ihd(jhd jhdVar) {
        this.a = jhdVar;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void p(ee eeVar, int i) {
        z2b z2bVar;
        z2b z2bVar2;
        int i2;
        String str;
        jhd jhdVar = this.a;
        WallpapersListActivity wallpapersListActivity = jhdVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        ee eeVar2 = new ee(3, null, parentActivity);
        wallpapersListActivity.P = eeVar2;
        eeVar2.m0 = false;
        eeVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof lhd) {
                lhd lhdVar = (lhd) valueAt;
                TLRPC.WallPaper wallPaper = lhdVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    sr7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new vq7(messagesStorage, lhdVar.k.id, (byte) 3));
                    wallpapersListActivity.f0.remove(lhdVar);
                    wallpapersListActivity.d0.remove(lhdVar.a());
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
                if (str2 != null && str2.equals(wallpapersListActivity.S)) {
                    if (j6c.e1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.S = str;
                    j6c.I.v(null);
                    j6c.s1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(savewallpaper, new x9b(jhdVar, iArr, (byte) 28));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.M0(true);
        }
        longSparseArray.clear();
        z2bVar = ((e) wallpapersListActivity).simpleActionBar;
        z2bVar.J();
        z2bVar2 = ((e) wallpapersListActivity).simpleActionBar;
        z2bVar2.w(true);
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        z2b z2bVar;
        z2b z2bVar2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String b;
        WallpapersListActivity wallpapersListActivity = this.a.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < longSparseArray.size(); i9++) {
            Object valueAt = longSparseArray.valueAt(i9);
            if (valueAt instanceof TLRPC.TL_wallPaper) {
                Typeface typeface = cm.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + ep7.s1(ztc.w0).S2 + "/bg/" + tL_wallPaper.slug;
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
                    StringBuilder l = y40.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof lhd) {
                b = ((lhd) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        z2bVar = ((e) wallpapersListActivity).simpleActionBar;
        z2bVar.J();
        z2bVar2 = ((e) wallpapersListActivity).simpleActionBar;
        z2bVar2.w(true);
        if (arrayList.size() <= 1) {
            long j = ((rr7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != ztc.h(i5).e() && charSequence == null) {
                long j2 = ((rr7) arrayList.get(0)).a;
                Bundle m = xv2.m("scrollToTopOnResume", true);
                if (gl3.B(j2)) {
                    m.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (gl3.D(j2)) {
                        m.putLong("user_id", j2);
                    } else if (gl3.y(j2)) {
                        m.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!ep7.s1(i6).C(m, bp3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                v18.f(i7).k(v18.s, new Object[0]);
                wallpapersListActivity.presentFragment(new zw1(m), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                noa.B(i8).q0(loa.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.Q0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((rr7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                noa.B(i4).q0(loa.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                noa.B(i3).q0(loa.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        bp3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }
}

package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveWallPaper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class nid implements we, yp3 {
    public final oid a;

    public nid(oid oidVar) {
        this.a = oidVar;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        v3b v3bVar;
        v3b v3bVar2;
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
                Typeface typeface = cn.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + cq7.w1(yuc.w0).S2 + "/bg/" + tL_wallPaper.slug;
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
                    StringBuilder l = y50.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof qid) {
                b = ((qid) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        v3bVar = ((e) wallpapersListActivity).simpleActionBar;
        v3bVar.M();
        v3bVar2 = ((e) wallpapersListActivity).simpleActionBar;
        v3bVar2.z(true);
        if (arrayList.size() <= 1) {
            long j = ((ps7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != yuc.h(i5).e() && charSequence == null) {
                long j2 = ((ps7) arrayList.get(0)).a;
                Bundle m = yw2.m("scrollToTopOnResume", true);
                if (im3.B(j2)) {
                    m.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (im3.D(j2)) {
                        m.putLong("user_id", j2);
                    } else if (im3.y(j2)) {
                        m.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!cq7.w1(i6).C(m, eq3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                v28.f(i7).k(v28.s, new Object[0]);
                wallpapersListActivity.presentFragment(new wx1(m), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                epa.B(i8).q0(cpa.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.Q0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((ps7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                epa.B(i4).q0(cpa.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                epa.B(i3).q0(cpa.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        eq3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        v3b v3bVar;
        v3b v3bVar2;
        int i2;
        String str;
        oid oidVar = this.a;
        WallpapersListActivity wallpapersListActivity = oidVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        ef efVar2 = new ef(3, null, parentActivity);
        wallpapersListActivity.P = efVar2;
        efVar2.m0 = false;
        efVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof qid) {
                qid qidVar = (qid) valueAt;
                TLRPC.WallPaper wallPaper = qidVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    qs7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new tr7(messagesStorage, qidVar.k.id, (byte) 3));
                    wallpapersListActivity.f0.remove(qidVar);
                    wallpapersListActivity.d0.remove(qidVar.a());
                } else {
                    valueAt = wallPaper;
                }
            }
            if (valueAt instanceof TLRPC.WallPaper) {
                iArr[0] = iArr[0] + 1;
                TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) valueAt;
                TLMethod_account_saveWallPaper tLMethod_account_saveWallPaper = new TLMethod_account_saveWallPaper();
                tLMethod_account_saveWallPaper.settings = new TLRPC.TL_wallPaperSettings();
                tLMethod_account_saveWallPaper.unsave = true;
                if (valueAt instanceof TLRPC.TL_wallPaperNoFile) {
                    TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                    tL_inputWallPaperNoFile.id = wallPaper2.id;
                    tLMethod_account_saveWallPaper.wallpaper = tL_inputWallPaperNoFile;
                } else {
                    TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                    tL_inputWallPaper.id = wallPaper2.id;
                    tL_inputWallPaper.access_hash = wallPaper2.access_hash;
                    tLMethod_account_saveWallPaper.wallpaper = tL_inputWallPaper;
                }
                String str2 = wallPaper2.slug;
                if (str2 != null && str2.equals(wallpapersListActivity.S)) {
                    if (d7c.f1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.S = str;
                    d7c.I.v(null);
                    d7c.t1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_saveWallPaper, new s7d(oidVar, iArr, (byte) 3));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.M0(true);
        }
        longSparseArray.clear();
        v3bVar = ((e) wallpapersListActivity).simpleActionBar;
        v3bVar.M();
        v3bVar2 = ((e) wallpapersListActivity).simpleActionBar;
        v3bVar2.z(true);
    }
}

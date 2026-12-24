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
public final class had implements vd, im3 {
    public final iad a;

    public had(iad iadVar) {
        this.a = iadVar;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        dxa dxaVar;
        dxa dxaVar2;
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
                Typeface typeface = bm.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + pk7.u1(znc.t0).P2 + "/bg/" + tL_wallPaper.slug;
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
                    StringBuilder m = o40.m(b, "?mode=");
                    m.append(sb2.toString());
                    b = m.toString();
                }
            } else if (valueAt instanceof kad) {
                b = ((kad) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        dxaVar = ((e) wallpapersListActivity).simpleActionBar;
        dxaVar.K();
        dxaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        dxaVar2.w(true);
        if (arrayList.size() <= 1) {
            long j = ((dn7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != znc.h(i5).e() && charSequence == null) {
                long j2 = ((dn7) arrayList.get(0)).a;
                Bundle j3 = xu2.j("scrollToTopOnResume", true);
                if (qi3.B(j2)) {
                    j3.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (qi3.D(j2)) {
                        j3.putLong("user_id", j2);
                    } else if (qi3.y(j2)) {
                        j3.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!pk7.u1(i6).C(j3, om3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                xw7.f(i7).k(xw7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new zv1(j3), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                pia.B(i8).q0(nia.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.J0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j4 = ((dn7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                pia.B(i4).q0(nia.b(charSequence.toString(), j4, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                pia.B(i3).q0(nia.b(sb.toString(), j4, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        om3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }

    @Override
    public final void u(de deVar, int i) {
        dxa dxaVar;
        dxa dxaVar2;
        int i2;
        String str;
        iad iadVar = this.a;
        WallpapersListActivity wallpapersListActivity = iadVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        de deVar2 = new de(3, null, parentActivity);
        wallpapersListActivity.M = deVar2;
        deVar2.j0 = false;
        deVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof kad) {
                kad kadVar = (kad) valueAt;
                TLRPC.WallPaper wallPaper = kadVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    en7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new gm7(messagesStorage, kadVar.k.id, (byte) 3));
                    wallpapersListActivity.c0.remove(kadVar);
                    wallpapersListActivity.a0.remove(kadVar.a());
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
                if (str2 != null && str2.equals(wallpapersListActivity.P)) {
                    if (p0c.e1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.P = str;
                    p0c.I.v(null);
                    p0c.s1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_saveWallPaper, new qzc(iadVar, iArr, (byte) 3));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.F0(true);
        }
        longSparseArray.clear();
        dxaVar = ((e) wallpapersListActivity).simpleActionBar;
        dxaVar.K();
        dxaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        dxaVar2.w(true);
    }
}

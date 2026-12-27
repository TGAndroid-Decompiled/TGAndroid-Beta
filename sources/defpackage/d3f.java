package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class d3f implements ve, tp3 {
    public final e3f a;

    public d3f(e3f e3fVar) {
        this.a = e3fVar;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void o(df dfVar, int i) {
        n4b n4bVar;
        n4b n4bVar2;
        int i2;
        String str;
        e3f e3fVar = this.a;
        WallpapersListActivity wallpapersListActivity = e3fVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        df dfVar2 = new df(3, null, parentActivity);
        wallpapersListActivity.P = dfVar2;
        dfVar2.m0 = false;
        dfVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof g3f) {
                g3f g3fVar = (g3f) valueAt;
                TLRPC.WallPaper wallPaper = g3fVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    at7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new bs7(messagesStorage, g3fVar.k.id, (byte) 3));
                    wallpapersListActivity.f0.remove(g3fVar);
                    wallpapersListActivity.d0.remove(g3fVar.a());
                } else {
                    valueAt = wallPaper;
                }
            }
            if (valueAt instanceof TLRPC.WallPaper) {
                iArr[0] = iArr[0] + 1;
                TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) valueAt;
                ?? tLMethod = new TLMethod();
                tLMethod.settings = new TLRPC.TL_wallPaperSettings();
                tLMethod.unsave = true;
                if (valueAt instanceof TLRPC.TL_wallPaperNoFile) {
                    TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                    tL_inputWallPaperNoFile.id = wallPaper2.id;
                    tLMethod.wallpaper = tL_inputWallPaperNoFile;
                } else {
                    TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                    tL_inputWallPaper.id = wallPaper2.id;
                    tL_inputWallPaper.access_hash = wallPaper2.access_hash;
                    tLMethod.wallpaper = tL_inputWallPaper;
                }
                String str2 = wallPaper2.slug;
                if (str2 != null && str2.equals(wallpapersListActivity.S)) {
                    if (ord.f1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.S = str;
                    ord.I.v(null);
                    ord.t1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ase(e3fVar, iArr, (byte) 4));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.M0(true);
        }
        longSparseArray.clear();
        n4bVar = ((e) wallpapersListActivity).simpleActionBar;
        n4bVar.L();
        n4bVar2 = ((e) wallpapersListActivity).simpleActionBar;
        n4bVar2.y(true);
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        n4b n4bVar;
        n4b n4bVar2;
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
                Typeface typeface = an.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + kq7.w1(mfe.w0).S2 + "/bg/" + tL_wallPaper.slug;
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
                    StringBuilder l = w50.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof g3f) {
                b = ((g3f) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        n4bVar = ((e) wallpapersListActivity).simpleActionBar;
        n4bVar.L();
        n4bVar2 = ((e) wallpapersListActivity).simpleActionBar;
        n4bVar2.y(true);
        if (arrayList.size() <= 1) {
            long j = ((zs7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != mfe.h(i5).e() && charSequence == null) {
                long j2 = ((zs7) arrayList.get(0)).a;
                Bundle m = sw2.m("scrollToTopOnResume", true);
                if (dm3.B(j2)) {
                    m.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (dm3.D(j2)) {
                        m.putLong("user_id", j2);
                    } else if (dm3.y(j2)) {
                        m.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!kq7.w1(i6).C(m, zp3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                e38.f(i7).k(e38.s, new Object[0]);
                wallpapersListActivity.presentFragment(new rx1(m), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                wpa.B(i8).q0(upa.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.Q0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((zs7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                wpa.B(i4).q0(upa.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                wpa.B(i3).q0(upa.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        zp3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }
}

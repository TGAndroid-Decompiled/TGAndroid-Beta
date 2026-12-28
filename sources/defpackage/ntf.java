package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class ntf implements re, tm3 {
    public final otf a;

    public ntf(otf otfVar) {
        this.a = otfVar;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        mta mtaVar;
        mta mtaVar2;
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
            if (valueAt instanceof w1d) {
                Typeface typeface = nm.a;
                w1d w1dVar = (w1d) valueAt;
                b = "https://" + gj7.w1(b6f.w0).S2 + "/bg/" + w1dVar.slug;
                StringBuilder sb2 = new StringBuilder();
                t1d t1dVar = w1dVar.settings;
                if (t1dVar != null) {
                    if (t1dVar.blur) {
                        sb2.append("blur");
                    }
                    if (w1dVar.settings.motion) {
                        if (sb2.length() > 0) {
                            sb2.append("+");
                        }
                        sb2.append("motion");
                    }
                }
                if (sb2.length() > 0) {
                    StringBuilder l = h50.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof qtf) {
                b = ((qtf) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        mtaVar = ((e) wallpapersListActivity).simpleActionBar;
        mtaVar.M();
        mtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        mtaVar2.y(true);
        if (arrayList.size() <= 1) {
            long j = ((wl7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != b6f.h(i5).e() && charSequence == null) {
                long j2 = ((wl7) arrayList.get(0)).a;
                Bundle m = du2.m("scrollToTopOnResume", true);
                if (fj3.B(j2)) {
                    m.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (fj3.D(j2)) {
                        m.putLong("user_id", j2);
                    } else if (fj3.y(j2)) {
                        m.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!gj7.w1(i6).C(m, zm3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                yv7.f(i7).k(yv7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new yv1(m), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                vfa.B(i8).q0(tfa.c(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.Q0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((wl7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                vfa.B(i4).q0(tfa.c(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                vfa.B(i3).q0(tfa.c(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        zm3Var.finishFragment();
        return true;
    }

    @Override
    public final void u(ze zeVar, int i) {
        mta mtaVar;
        mta mtaVar2;
        int i2;
        String str;
        otf otfVar = this.a;
        WallpapersListActivity wallpapersListActivity = otfVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        ze zeVar2 = new ze(3, null, parentActivity);
        wallpapersListActivity.P = zeVar2;
        zeVar2.m0 = false;
        zeVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof qtf) {
                qtf qtfVar = (qtf) valueAt;
                s1d s1dVar = qtfVar.k;
                if (s1dVar != null && s1dVar.id < 0) {
                    xl7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new wk7(messagesStorage, qtfVar.k.id, (byte) 3));
                    wallpapersListActivity.f0.remove(qtfVar);
                    wallpapersListActivity.d0.remove(qtfVar.a());
                } else {
                    valueAt = s1dVar;
                }
            }
            if (valueAt instanceof s1d) {
                iArr[0] = iArr[0] + 1;
                s1d s1dVar2 = (s1d) valueAt;
                ?? tLMethod = new TLMethod();
                tLMethod.settings = new TLObject();
                tLMethod.unsave = true;
                if (valueAt instanceof x1d) {
                    ?? tLObject = new TLObject();
                    tLObject.id = s1dVar2.id;
                    tLMethod.wallpaper = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.id = s1dVar2.id;
                    tLObject2.access_hash = s1dVar2.access_hash;
                    tLMethod.wallpaper = tLObject2;
                }
                String str2 = s1dVar2.slug;
                if (str2 != null && str2.equals(wallpapersListActivity.S)) {
                    if (aje.f1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.S = str;
                    aje.I.v(null);
                    aje.t1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new xif(otfVar, iArr, (byte) 3));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.M0(true);
        }
        longSparseArray.clear();
        mtaVar = ((e) wallpapersListActivity).simpleActionBar;
        mtaVar.M();
        mtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        mtaVar2.y(true);
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }
}

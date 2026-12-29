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
public final class ixf implements re, um3 {
    public final kxf a;

    public ixf(kxf kxfVar) {
        this.a = kxfVar;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        gva gvaVar;
        gva gvaVar2;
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
            if (valueAt instanceof q4d) {
                Typeface typeface = nm.a;
                q4d q4dVar = (q4d) valueAt;
                b = "https://" + mk7.w1(t9f.w0).S2 + "/bg/" + q4dVar.slug;
                StringBuilder sb2 = new StringBuilder();
                n4d n4dVar = q4dVar.settings;
                if (n4dVar != null) {
                    if (n4dVar.blur) {
                        sb2.append("blur");
                    }
                    if (q4dVar.settings.motion) {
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
            } else if (valueAt instanceof mxf) {
                b = ((mxf) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        gvaVar = ((e) wallpapersListActivity).simpleActionBar;
        gvaVar.M();
        gvaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        gvaVar2.y(true);
        if (arrayList.size() <= 1) {
            long j = ((bn7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != t9f.h(i5).e() && charSequence == null) {
                long j2 = ((bn7) arrayList.get(0)).a;
                Bundle m = eu2.m("scrollToTopOnResume", true);
                if (gj3.B(j2)) {
                    m.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (gj3.D(j2)) {
                        m.putLong("user_id", j2);
                    } else if (gj3.y(j2)) {
                        m.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!mk7.w1(i6).C(m, an3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                ex7.f(i7).k(ex7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new yv1(m), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                oha.B(i8).q0(mha.c(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.Q0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((bn7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                oha.B(i4).q0(mha.c(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                oha.B(i3).q0(mha.c(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        an3Var.finishFragment();
        return true;
    }

    @Override
    public final void u(ze zeVar, int i) {
        gva gvaVar;
        gva gvaVar2;
        int i2;
        String str;
        kxf kxfVar = this.a;
        WallpapersListActivity wallpapersListActivity = kxfVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        ze zeVar2 = new ze(3, null, parentActivity);
        wallpapersListActivity.P = zeVar2;
        zeVar2.m0 = false;
        zeVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof mxf) {
                mxf mxfVar = (mxf) valueAt;
                m4d m4dVar = mxfVar.k;
                if (m4dVar != null && m4dVar.id < 0) {
                    cn7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new cm7(messagesStorage, mxfVar.k.id, (byte) 3));
                    wallpapersListActivity.f0.remove(mxfVar);
                    wallpapersListActivity.d0.remove(mxfVar.a());
                } else {
                    valueAt = m4dVar;
                }
            }
            if (valueAt instanceof m4d) {
                iArr[0] = iArr[0] + 1;
                m4d m4dVar2 = (m4d) valueAt;
                ?? tLMethod = new TLMethod();
                tLMethod.settings = new TLObject();
                tLMethod.unsave = true;
                if (valueAt instanceof r4d) {
                    ?? tLObject = new TLObject();
                    tLObject.id = m4dVar2.id;
                    tLMethod.wallpaper = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.id = m4dVar2.id;
                    tLObject2.access_hash = m4dVar2.access_hash;
                    tLMethod.wallpaper = tLObject2;
                }
                String str2 = m4dVar2.slug;
                if (str2 != null && str2.equals(wallpapersListActivity.S)) {
                    if (yle.f1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.S = str;
                    yle.I.v(null);
                    yle.t1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new jmf(kxfVar, iArr, (byte) 4));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.M0(true);
        }
        longSparseArray.clear();
        gvaVar = ((e) wallpapersListActivity).simpleActionBar;
        gvaVar.M();
        gvaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        gvaVar2.y(true);
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }
}

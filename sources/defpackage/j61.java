package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class j61 implements m7f, re, vz2, keb, we6, ti7, u57, nv2, OnSuccessListener, txa {
    public final byte a;
    public final boolean b;
    public final Object c;

    public j61(yn8 yn8Var, int i) {
        this.a = (byte) 5;
        this.c = yn8Var;
        this.b = i;
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                k61 k61Var = (k61) obj;
                ArrayList arrayList2 = k61Var.k;
                ArrayList arrayList3 = k61Var.j;
                if (z) {
                    k61Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    k61Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                k61Var.e.run();
                return;
            default:
                hk4 hk4Var = (hk4) obj;
                LongSparseIntArray longSparseIntArray = hk4Var.L;
                hk4Var.H = i;
                if (z) {
                    hk4Var.C0(hk4Var.J, arrayList, true);
                    hk4Var.J = arrayList;
                    for (int i3 = 0; i3 < hk4Var.J.size(); i3++) {
                        hk4Var.K.remove(hk4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!fj3.B(keyAt) && !hk4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    hk4Var.C0(hk4Var.K, arrayList, false);
                    hk4Var.K = arrayList;
                    for (int i6 = 0; i6 < hk4Var.K.size(); i6++) {
                        Long l = (Long) hk4Var.K.get(i6);
                        hk4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                hk4Var.u0();
                hk4Var.t0(false);
                hk4Var.K0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((ap8) obj).i0((n10) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        g36 g36Var = (g36) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            g36Var.setOnDismissListener(new c36(g36Var, this.b, (byte) 1));
        }
        g36Var.dismiss();
        return false;
    }

    @Override
    public final void c(boolean z) {
        zj3 zj3Var = (zj3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (zj3Var.b != 1) {
                z2 = false;
            }
            deb debVar = zj3Var.s;
            if (z2) {
                if (!debVar.z) {
                    return;
                }
            } else if (!debVar.p) {
                return;
            }
            debVar.S(z2);
        }
    }

    @Override
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        long k;
        int i2;
        byte b = this.a;
        long j = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                try {
                    oh9 u = dv5.u(nz6.a(c37Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        d47Var.t();
                        int l0 = d47Var.t.l0();
                        d47Var.t();
                        k = d47Var.t.k();
                        i2 = l0;
                    }
                    return d47Var.o(c37Var, u, i2, k);
                } catch (RuntimeException e) {
                    cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return bmh.b(e);
                }
            default:
                try {
                    dv5 a = w41.a((IBinder) obj);
                    bv5 p = dv5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(nz6.a(c37Var.c, bundle));
                    }
                    oh9 g = p.g();
                    if (!z) {
                        d47Var.t();
                        i3 = d47Var.t.l0();
                        d47Var.t();
                        j = d47Var.t.k();
                    }
                    return d47Var.o(c37Var, g, i3, j);
                } catch (RuntimeException e2) {
                    cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return bmh.b(e2);
                }
        }
    }

    @Override
    public final void i(pxa pxaVar, float f, float f2) {
        vxa vxaVar = (vxa) this.c;
        if (!vxaVar.d && !vxaVar.e && !vxaVar.f && this.b) {
            vxaVar.c(f, f2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((no8) obj).E(((yn8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void l(long j) {
        uo uoVar = ((ud2) this.c).a.F3;
        if (uoVar != null) {
            uoVar.t(ki6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = pvh.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((s81) obj).z0(z);
                return;
            case 2:
                yv1 yv1Var = (yv1) obj;
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var != null) {
                    if (z) {
                        yv1Var.finishFragment();
                        return;
                    } else {
                        rs1Var.I();
                        return;
                    }
                }
                return;
            case 7:
                mg5 mg5Var = ((rf5) obj).b;
                mg5Var.S2.C(0, null);
                UndoView Y0 = mg5Var.Y0();
                if (z) {
                    i2 = 101;
                }
                Y0.j(i2, 0L, null);
                return;
            default:
                kz9 kz9Var = (kz9) obj;
                kz9Var.c.C(0, null);
                UndoView undoView = kz9Var.M;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public j61(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

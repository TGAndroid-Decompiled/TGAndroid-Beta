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
public final class n71 implements zge, ve, q23, upb, bl6, wp7, rc7, fy2, OnSuccessListener, v8b {
    public final byte a;
    public final boolean b;
    public final Object c;

    public n71(iw8 iw8Var, int i) {
        this.a = (byte) 5;
        this.c = iw8Var;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        ((kx8) obj).i0((c20) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        d96 d96Var = (d96) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            d96Var.setOnDismissListener(new z86(d96Var, this.b, (byte) 1));
        }
        d96Var.dismiss();
        return false;
    }

    @Override
    public final void c(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                o71 o71Var = (o71) obj;
                ArrayList arrayList2 = o71Var.k;
                ArrayList arrayList3 = o71Var.j;
                if (z) {
                    o71Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    o71Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                o71Var.e.run();
                return;
            default:
                zn4 zn4Var = (zn4) obj;
                LongSparseIntArray longSparseIntArray = zn4Var.L;
                zn4Var.H = i;
                if (z) {
                    zn4Var.C0(zn4Var.J, arrayList, true);
                    zn4Var.J = arrayList;
                    for (int i3 = 0; i3 < zn4Var.J.size(); i3++) {
                        zn4Var.K.remove(zn4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!dm3.B(keyAt) && !zn4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    zn4Var.C0(zn4Var.K, arrayList, false);
                    zn4Var.K = arrayList;
                    for (int i6 = 0; i6 < zn4Var.K.size(); i6++) {
                        Long l = (Long) zn4Var.K.get(i6);
                        zn4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                zn4Var.u0();
                zn4Var.t0(false);
                zn4Var.K0();
                return;
        }
    }

    @Override
    public final void g(boolean z) {
        xm3 xm3Var = (xm3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (xm3Var.b != 1) {
                z2 = false;
            }
            npb npbVar = xm3Var.s;
            if (z2) {
                if (!npbVar.z) {
                    return;
                }
            } else if (!npbVar.p) {
                return;
            }
            npbVar.S(z2);
        }
    }

    @Override
    public final void i(r8b r8bVar, float f, float f2) {
        x8b x8bVar = (x8b) this.c;
        if (!x8bVar.d && !x8bVar.e && !x8bVar.f && this.b) {
            x8bVar.c(f, f2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((xw8) obj).E(((iw8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        long j;
        int i2;
        byte b = this.a;
        long j2 = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                try {
                    tq9 u = t06.u(l67.a(z97Var.c, (Bundle) obj));
                    if (z) {
                        j = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        ab7Var.t();
                        int l0 = ab7Var.t.l0();
                        ab7Var.t();
                        j = ab7Var.t.j();
                        i2 = l0;
                    }
                    return ab7Var.o(z97Var, u, i2, j);
                } catch (RuntimeException e) {
                    rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return kvg.b(e);
                }
            default:
                try {
                    t06 a = z51.a((IBinder) obj);
                    r06 p = t06.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(l67.a(z97Var.c, bundle));
                    }
                    tq9 g = p.g();
                    if (!z) {
                        ab7Var.t();
                        i3 = ab7Var.t.l0();
                        ab7Var.t();
                        j2 = ab7Var.t.j();
                    }
                    return ab7Var.o(z97Var, g, i3, j2);
                } catch (RuntimeException e2) {
                    rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return kvg.b(e2);
                }
        }
    }

    @Override
    public final void m(long j) {
        hp hpVar = ((cg2) this.c).a.F3;
        if (hpVar != null) {
            hpVar.t(qo6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((x91) obj).z0(z);
                return;
            case 2:
                rx1 rx1Var = (rx1) obj;
                eu1 eu1Var = rx1Var.e0;
                if (eu1Var != null) {
                    if (z) {
                        rx1Var.finishFragment();
                        return;
                    } else {
                        eu1Var.H();
                        return;
                    }
                }
                return;
            case 7:
                pl5 pl5Var = ((rk5) obj).b;
                pl5Var.S2.C(0, null);
                UndoView Y0 = pl5Var.Y0();
                if (z) {
                    i2 = 101;
                }
                Y0.j(i2, 0L, null);
                return;
            default:
                y8a y8aVar = (y8a) obj;
                y8aVar.c.C(0, null);
                UndoView undoView = y8aVar.M;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = x4h.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public n71(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

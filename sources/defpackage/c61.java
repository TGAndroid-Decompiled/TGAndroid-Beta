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
public final class c61 implements zlc, vd, r03, fgb, pe6, ti7, q57, ew2, OnSuccessListener, eza {
    public final byte a;
    public final boolean b;
    public final Object c;

    public c61(eo8 eo8Var, int i) {
        this.a = (byte) 5;
        this.c = eo8Var;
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
                d61 d61Var = (d61) obj;
                ArrayList arrayList2 = d61Var.k;
                ArrayList arrayList3 = d61Var.j;
                if (z) {
                    d61Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    d61Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                d61Var.e.run();
                return;
            default:
                kj4 kj4Var = (kj4) obj;
                LongSparseIntArray longSparseIntArray = kj4Var.I;
                kj4Var.E = i;
                if (z) {
                    kj4Var.v0(kj4Var.G, arrayList, true);
                    kj4Var.G = arrayList;
                    for (int i3 = 0; i3 < kj4Var.G.size(); i3++) {
                        kj4Var.H.remove(kj4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!ri3.B(keyAt) && !kj4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    kj4Var.v0(kj4Var.H, arrayList, false);
                    kj4Var.H = arrayList;
                    for (int i6 = 0; i6 < kj4Var.H.size(); i6++) {
                        Long l = (Long) kj4Var.H.get(i6);
                        kj4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                kj4Var.n0();
                kj4Var.m0(false);
                kj4Var.D0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((fp8) obj).i0((y00) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        t26 t26Var = (t26) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            t26Var.setOnDismissListener(new p26(t26Var, this.b, (byte) 0));
        }
        t26Var.dismiss();
        return false;
    }

    @Override
    public final void e(zya zyaVar, float f, float f2) {
        hza hzaVar = (hza) this.c;
        if (!hzaVar.d && !hzaVar.e && !hzaVar.f && this.b) {
            hzaVar.c(f, f2);
        }
    }

    @Override
    public final void i(boolean z) {
        kj3 kj3Var = (kj3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (kj3Var.b != 1) {
                z2 = false;
            }
            yfb yfbVar = kj3Var.s;
            if (z2) {
                if (!yfbVar.z) {
                    return;
                }
            } else if (!yfbVar.p) {
                return;
            }
            yfbVar.S(z2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((so8) obj).D(((eo8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        long n;
        int i2;
        byte b = this.a;
        long j = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                try {
                    fi9 u = wu5.u(hz6.a(x27Var.c, (Bundle) obj));
                    if (z) {
                        n = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        a47Var.t();
                        int l0 = a47Var.t.l0();
                        a47Var.t();
                        n = a47Var.t.n();
                        i2 = l0;
                    }
                    return a47Var.o(x27Var, u, i2, n);
                } catch (RuntimeException e) {
                    zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return dye.b(e);
                }
            default:
                try {
                    wu5 a = o41.a((IBinder) obj);
                    tu5 p = wu5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(hz6.a(x27Var.c, bundle));
                    }
                    fi9 f = p.f();
                    if (!z) {
                        a47Var.t();
                        i3 = a47Var.t.l0();
                        a47Var.t();
                        j = a47Var.t.n();
                    }
                    return a47Var.o(x27Var, f, i3, j);
                } catch (RuntimeException e2) {
                    zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return dye.b(e2);
                }
        }
    }

    @Override
    public final void m(long j) {
        io ioVar = ((ee2) this.c).a.C3;
        if (ioVar != null) {
            ioVar.t(fi6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((l81) obj).s0(z);
                return;
            case 2:
                gw1 gw1Var = (gw1) obj;
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var != null) {
                    if (z) {
                        gw1Var.finishFragment();
                        return;
                    } else {
                        ws1Var.H();
                        return;
                    }
                }
                return;
            case 7:
                sf5 sf5Var = ((ue5) obj).b;
                sf5Var.P2.C(0, null);
                UndoView X0 = sf5Var.X0();
                if (z) {
                    i2 = 101;
                }
                X0.j(i2, 0L, null);
                return;
            default:
                zz9 zz9Var = (zz9) obj;
                zz9Var.c.C(0, null);
                UndoView undoView = zz9Var.J;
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
        SharedPreferences.Editor edit = s7f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public c61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

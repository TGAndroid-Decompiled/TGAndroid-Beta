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
public final class t61 implements hvc, wd, w13, cob, yj6, qo7, mb7, kx2, OnSuccessListener, f7b {
    public final byte a;
    public final boolean b;
    public final Object c;

    public t61(av8 av8Var, int i) {
        this.a = (byte) 5;
        this.c = av8Var;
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
                u61 u61Var = (u61) obj;
                ArrayList arrayList2 = u61Var.k;
                ArrayList arrayList3 = u61Var.j;
                if (z) {
                    u61Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    u61Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                u61Var.e.run();
                return;
            default:
                bn4 bn4Var = (bn4) obj;
                LongSparseIntArray longSparseIntArray = bn4Var.L;
                bn4Var.H = i;
                if (z) {
                    bn4Var.C0(bn4Var.J, arrayList, true);
                    bn4Var.J = arrayList;
                    for (int i3 = 0; i3 < bn4Var.J.size(); i3++) {
                        bn4Var.K.remove(bn4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!gl3.B(keyAt) && !bn4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    bn4Var.C0(bn4Var.K, arrayList, false);
                    bn4Var.K = arrayList;
                    for (int i6 = 0; i6 < bn4Var.K.size(); i6++) {
                        Long l = (Long) bn4Var.K.get(i6);
                        bn4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                bn4Var.t0();
                bn4Var.s0(false);
                bn4Var.K0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((cw8) obj).i0((e10) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        d86 d86Var = (d86) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            d86Var.setOnDismissListener(new z76(d86Var, this.b, (byte) 0));
        }
        d86Var.dismiss();
        return false;
    }

    @Override
    public final void h(boolean z) {
        zl3 zl3Var = (zl3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (zl3Var.b != 1) {
                z2 = false;
            }
            vnb vnbVar = zl3Var.s;
            if (z2) {
                if (!vnbVar.z) {
                    return;
                }
            } else if (!vnbVar.p) {
                return;
            }
            vnbVar.S(z2);
        }
    }

    @Override
    public final Object i(w97 w97Var, v87 v87Var, int i) {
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
                    hp9 u = uz5.u(g57.a(v87Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        w97Var.t();
                        int l0 = w97Var.t.l0();
                        w97Var.t();
                        k = w97Var.t.k();
                        i2 = l0;
                    }
                    return w97Var.o(v87Var, u, i2, k);
                } catch (RuntimeException e) {
                    v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return l9f.b(e);
                }
            default:
                try {
                    uz5 a = f51.a((IBinder) obj);
                    sz5 p = uz5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(g57.a(v87Var.c, bundle));
                    }
                    hp9 g = p.g();
                    if (!z) {
                        w97Var.t();
                        i3 = w97Var.t.l0();
                        w97Var.t();
                        j = w97Var.t.k();
                    }
                    return w97Var.o(v87Var, g, i3, j);
                } catch (RuntimeException e2) {
                    v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return l9f.b(e2);
                }
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((pv8) obj).E(((av8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void m(b7b b7bVar, float f, float f2) {
        h7b h7bVar = (h7b) this.c;
        if (!h7bVar.d && !h7bVar.e && !h7bVar.f && this.b) {
            h7bVar.c(f, f2);
        }
    }

    @Override
    public final void n(long j) {
        jo joVar = ((hf2) this.c).a.F3;
        if (joVar != null) {
            joVar.t(on6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = djf.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((c91) obj).y0(z);
                return;
            case 2:
                zw1 zw1Var = (zw1) obj;
                ot1 ot1Var = zw1Var.d0;
                if (ot1Var != null) {
                    if (z) {
                        zw1Var.finishFragment();
                        return;
                    } else {
                        ot1Var.G();
                        return;
                    }
                }
                return;
            case 7:
                rk5 rk5Var = ((sj5) obj).b;
                rk5Var.S2.C(0, null);
                UndoView X0 = rk5Var.X0();
                if (z) {
                    i2 = 101;
                }
                X0.j(i2, 0L, null);
                return;
            default:
                r7a r7aVar = (r7a) obj;
                r7aVar.c.C(0, null);
                UndoView undoView = r7aVar.M;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public t61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

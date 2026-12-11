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
public final class c61 implements gkc, ud, e03, teb, td6, wh7, v47, sv2, OnSuccessListener, vxa {
    public final byte a;
    public final boolean b;
    public final Object c;

    public c61(en8 en8Var, int i) {
        this.a = (byte) 5;
        this.c = en8Var;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        ((fo8) obj).i0((x00) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        x16 x16Var = (x16) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            x16Var.setOnDismissListener(new t16(x16Var, this.b, (byte) 0));
        }
        x16Var.dismiss();
        return false;
    }

    @Override
    public final void d(int i, ArrayList arrayList) {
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
                yi4 yi4Var = (yi4) obj;
                LongSparseIntArray longSparseIntArray = yi4Var.I;
                yi4Var.E = i;
                if (z) {
                    yi4Var.v0(yi4Var.G, arrayList, true);
                    yi4Var.G = arrayList;
                    for (int i3 = 0; i3 < yi4Var.G.size(); i3++) {
                        yi4Var.H.remove(yi4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!fi3.B(keyAt) && !yi4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    yi4Var.v0(yi4Var.H, arrayList, false);
                    yi4Var.H = arrayList;
                    for (int i6 = 0; i6 < yi4Var.H.size(); i6++) {
                        Long l = (Long) yi4Var.H.get(i6);
                        yi4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                yi4Var.n0();
                yi4Var.m0(false);
                yi4Var.D0();
                return;
        }
    }

    @Override
    public final void h(boolean z) {
        yi3 yi3Var = (yi3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (yi3Var.b != 1) {
                z2 = false;
            }
            meb mebVar = yi3Var.s;
            if (z2) {
                if (!mebVar.z) {
                    return;
                }
            } else if (!mebVar.p) {
                return;
            }
            mebVar.S(z2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((sn8) obj).D(((en8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void k(qxa qxaVar, float f, float f2) {
        xxa xxaVar = (xxa) this.c;
        if (!xxaVar.d && !xxaVar.e && !xxaVar.f && this.b) {
            xxaVar.c(f, f2);
        }
    }

    @Override
    public final void l(long j) {
        ho hoVar = ((zd2) this.c).a.B3;
        if (hoVar != null) {
            hoVar.t(jh6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final Object n(e37 e37Var, d27 d27Var, int i) {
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
                    dh9 u = bu5.u(my6.a(d27Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        e37Var.t();
                        int l0 = e37Var.t.l0();
                        e37Var.t();
                        k = e37Var.t.k();
                        i2 = l0;
                    }
                    return e37Var.o(d27Var, u, i2, k);
                } catch (RuntimeException e) {
                    hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return jwe.b(e);
                }
            default:
                try {
                    bu5 a = o41.a((IBinder) obj);
                    yt5 p = bu5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(my6.a(d27Var.c, bundle));
                    }
                    dh9 f = p.f();
                    if (!z) {
                        e37Var.t();
                        i3 = e37Var.t.l0();
                        e37Var.t();
                        j = e37Var.t.k();
                    }
                    return e37Var.o(d27Var, f, i3, j);
                } catch (RuntimeException e2) {
                    hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return jwe.b(e2);
                }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = y5f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((i81) obj).s0(z);
                return;
            case 2:
                hw1 hw1Var = (hw1) obj;
                ws1 ws1Var = hw1Var.a0;
                if (ws1Var != null) {
                    if (z) {
                        hw1Var.finishFragment();
                        return;
                    } else {
                        ws1Var.G();
                        return;
                    }
                }
                return;
            case 7:
                xe5 xe5Var = ((zd5) obj).b;
                xe5Var.P2.C(0, null);
                UndoView X0 = xe5Var.X0();
                if (z) {
                    i2 = 101;
                }
                X0.j(i2, 0L, null);
                return;
            default:
                uy9 uy9Var = (uy9) obj;
                uy9Var.c.C(0, null);
                UndoView undoView = uy9Var.J;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public c61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

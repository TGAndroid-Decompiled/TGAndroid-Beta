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
public final class u41 implements qec, ed, jy2, z8b, e96, od7, t07, xt2, OnSuccessListener, dsa {
    public final byte a;
    public final boolean b;
    public final Object c;

    public u41(ph8 ph8Var, int i) {
        this.a = (byte) 5;
        this.c = ph8Var;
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
                v41 v41Var = (v41) obj;
                ArrayList arrayList2 = v41Var.k;
                ArrayList arrayList3 = v41Var.j;
                if (z) {
                    v41Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    v41Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                v41Var.e.run();
                return;
            default:
                kg4 kg4Var = (kg4) obj;
                LongSparseIntArray longSparseIntArray = kg4Var.I;
                kg4Var.E = i;
                if (z) {
                    kg4Var.s0(kg4Var.G, arrayList, true);
                    kg4Var.G = arrayList;
                    for (int i3 = 0; i3 < kg4Var.G.size(); i3++) {
                        kg4Var.H.remove(kg4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!fg3.B(keyAt) && !kg4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    kg4Var.s0(kg4Var.H, arrayList, false);
                    kg4Var.H = arrayList;
                    for (int i6 = 0; i6 < kg4Var.H.size(); i6++) {
                        Long l = (Long) kg4Var.H.get(i6);
                        kg4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                kg4Var.k0();
                kg4Var.j0(false);
                kg4Var.B0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((qi8) obj).i0((nz) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        kx5 kx5Var = (kx5) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            kx5Var.setOnDismissListener(new gx5(kx5Var, this.b, (byte) 0));
        }
        kx5Var.dismiss();
        return false;
    }

    @Override
    public final void f(boolean z) {
        yg3 yg3Var = (yg3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (yg3Var.b != 1) {
                z2 = false;
            }
            s8b s8bVar = yg3Var.s;
            if (z2) {
                if (!s8bVar.z) {
                    return;
                }
            } else if (!s8bVar.p) {
                return;
            }
            s8bVar.S(z2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((di8) obj).D(((ph8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void k(zra zraVar, float f, float f2) {
        fsa fsaVar = (fsa) this.c;
        if (!fsaVar.d && !fsaVar.e && !fsaVar.f && this.b) {
            fsaVar.c(f, f2);
        }
    }

    @Override
    public final void l(long j) {
        gn gnVar = ((kc2) this.c).a.z3;
        if (gnVar != null) {
            gnVar.t(sc6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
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
                    rb9 u = op5.u(ju6.a(by6Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        cz6Var.t();
                        int l0 = cz6Var.t.l0();
                        cz6Var.t();
                        k = cz6Var.t.k();
                        i2 = l0;
                    }
                    return cz6Var.o(by6Var, u, i2, k);
                } catch (RuntimeException e) {
                    bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return cqe.b(e);
                }
            default:
                try {
                    op5 a = g31.a((IBinder) obj);
                    lp5 p = op5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(ju6.a(by6Var.c, bundle));
                    }
                    rb9 f = p.f();
                    if (!z) {
                        cz6Var.t();
                        i3 = cz6Var.t.l0();
                        cz6Var.t();
                        j = cz6Var.t.k();
                    }
                    return cz6Var.o(by6Var, f, i3, j);
                } catch (RuntimeException e2) {
                    bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return cqe.b(e2);
                }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = ize.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((a71) obj).p0(z);
                return;
            case 2:
                cv1 cv1Var = (cv1) obj;
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var != null) {
                    if (z) {
                        cv1Var.finishFragment();
                        return;
                    } else {
                        pr1Var.G();
                        return;
                    }
                }
                return;
            case 7:
                ha5 ha5Var = ((j95) obj).b;
                ha5Var.T2.C(0, null);
                UndoView d1 = ha5Var.d1();
                if (z) {
                    i2 = 101;
                }
                d1.j(i2, 0L, null);
                return;
            default:
                ot9 ot9Var = (ot9) obj;
                ot9Var.c.C(0, null);
                UndoView undoView = ot9Var.J;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public u41(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

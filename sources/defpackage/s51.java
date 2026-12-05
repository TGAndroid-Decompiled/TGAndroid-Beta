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
public final class s51 implements pjc, nd, xz2, tdb, kc6, wg7, x37, kv2, OnSuccessListener, wwa {
    public final byte a;
    public final boolean b;
    public final Object c;

    public s51(am8 am8Var, int i) {
        this.a = (byte) 5;
        this.c = am8Var;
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
                t51 t51Var = (t51) obj;
                ArrayList arrayList2 = t51Var.k;
                ArrayList arrayList3 = t51Var.j;
                if (z) {
                    t51Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    t51Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                t51Var.e.run();
                return;
            default:
                ri4 ri4Var = (ri4) obj;
                LongSparseIntArray longSparseIntArray = ri4Var.I;
                ri4Var.E = i;
                if (z) {
                    ri4Var.u0(ri4Var.G, arrayList, true);
                    ri4Var.G = arrayList;
                    for (int i3 = 0; i3 < ri4Var.G.size(); i3++) {
                        ri4Var.H.remove(ri4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!uh3.B(keyAt) && !ri4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    ri4Var.u0(ri4Var.H, arrayList, false);
                    ri4Var.H = arrayList;
                    for (int i6 = 0; i6 < ri4Var.H.size(); i6++) {
                        Long l = (Long) ri4Var.H.get(i6);
                        ri4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                ri4Var.m0();
                ri4Var.l0(false);
                ri4Var.C0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((bn8) obj).i0((o00) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        q06 q06Var = (q06) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            q06Var.setOnDismissListener(new m06(q06Var, this.b, (byte) 0));
        }
        q06Var.dismiss();
        return false;
    }

    @Override
    public final void d(swa swaVar, float f, float f2) {
        ywa ywaVar = (ywa) this.c;
        if (!ywaVar.d && !ywaVar.e && !ywaVar.f && this.b) {
            ywaVar.c(f, f2);
        }
    }

    @Override
    public final void i(boolean z) {
        ni3 ni3Var = (ni3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (ni3Var.b != 1) {
                z2 = false;
            }
            mdb mdbVar = ni3Var.s;
            if (z2) {
                if (!mdbVar.z) {
                    return;
                }
            } else if (!mdbVar.p) {
                return;
            }
            mdbVar.S(z2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((om8) obj).D(((am8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void k(long j) {
        un unVar = ((rd2) this.c).a.C3;
        if (unVar != null) {
            unVar.t(ag6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final Object l(g27 g27Var, f17 f17Var, int i) {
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
                    yf9 u = rs5.u(nx6.a(f17Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        g27Var.t();
                        int l0 = g27Var.t.l0();
                        g27Var.t();
                        k = g27Var.t.k();
                        i2 = l0;
                    }
                    return g27Var.o(f17Var, u, i2, k);
                } catch (RuntimeException e) {
                    qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return tve.b(e);
                }
            default:
                try {
                    rs5 a = e41.a((IBinder) obj);
                    os5 p = rs5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(nx6.a(f17Var.c, bundle));
                    }
                    yf9 f = p.f();
                    if (!z) {
                        g27Var.t();
                        i3 = g27Var.t.l0();
                        g27Var.t();
                        j = g27Var.t.k();
                    }
                    return g27Var.o(f17Var, f, i3, j);
                } catch (RuntimeException e2) {
                    qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return tve.b(e2);
                }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((y71) obj).r0(z);
                return;
            case 2:
                bw1 bw1Var = (bw1) obj;
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null) {
                    if (z) {
                        bw1Var.finishFragment();
                        return;
                    } else {
                        ns1Var.G();
                        return;
                    }
                }
                return;
            case 7:
                nd5 nd5Var = ((oc5) obj).b;
                nd5Var.P2.C(0, null);
                UndoView X0 = nd5Var.X0();
                if (z) {
                    i2 = 101;
                }
                X0.j(i2, 0L, null);
                return;
            default:
                wx9 wx9Var = (wx9) obj;
                wx9Var.c.C(0, null);
                UndoView undoView = wx9Var.J;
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
        SharedPreferences.Editor edit = i5f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public s51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

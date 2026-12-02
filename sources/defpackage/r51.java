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
public final class r51 implements aic, md, xz2, ecb, zb6, lg7, m37, kv2, OnSuccessListener, jva {
    public final byte a;
    public final boolean b;
    public final Object c;

    public r51(tk8 tk8Var, int i) {
        this.a = (byte) 5;
        this.c = tk8Var;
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
                s51 s51Var = (s51) obj;
                ArrayList arrayList2 = s51Var.k;
                ArrayList arrayList3 = s51Var.j;
                if (z) {
                    s51Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    s51Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                s51Var.e.run();
                return;
            default:
                hi4 hi4Var = (hi4) obj;
                LongSparseIntArray longSparseIntArray = hi4Var.I;
                hi4Var.E = i;
                if (z) {
                    hi4Var.u0(hi4Var.G, arrayList, true);
                    hi4Var.G = arrayList;
                    for (int i3 = 0; i3 < hi4Var.G.size(); i3++) {
                        hi4Var.H.remove(hi4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!uh3.B(keyAt) && !hi4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    hi4Var.u0(hi4Var.H, arrayList, false);
                    hi4Var.H = arrayList;
                    for (int i6 = 0; i6 < hi4Var.H.size(); i6++) {
                        Long l = (Long) hi4Var.H.get(i6);
                        hi4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                hi4Var.m0();
                hi4Var.l0(false);
                hi4Var.C0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((ul8) obj).i0((n00) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        g06 g06Var = (g06) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            g06Var.setOnDismissListener(new c06(g06Var, this.b, (byte) 0));
        }
        g06Var.dismiss();
        return false;
    }

    @Override
    public final void d(fva fvaVar, float f, float f2) {
        lva lvaVar = (lva) this.c;
        if (!lvaVar.d && !lvaVar.e && !lvaVar.f && this.b) {
            lvaVar.c(f, f2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((hl8) obj).D(((tk8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void j(boolean z) {
        ni3 ni3Var = (ni3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (ni3Var.b != 1) {
                z2 = false;
            }
            xbb xbbVar = ni3Var.s;
            if (z2) {
                if (!xbbVar.z) {
                    return;
                }
            } else if (!xbbVar.p) {
                return;
            }
            xbbVar.S(z2);
        }
    }

    @Override
    public final void k(long j) {
        tn tnVar = ((rd2) this.c).a.C3;
        if (tnVar != null) {
            tnVar.t(pf6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final Object l(v17 v17Var, u07 u07Var, int i) {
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
                    te9 u = js5.u(cx6.a(u07Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        v17Var.t();
                        int l0 = v17Var.t.l0();
                        v17Var.t();
                        k = v17Var.t.k();
                        i2 = l0;
                    }
                    return v17Var.o(u07Var, u, i2, k);
                } catch (RuntimeException e) {
                    bmd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return eue.b(e);
                }
            default:
                try {
                    js5 a = d41.a((IBinder) obj);
                    gs5 p = js5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(cx6.a(u07Var.c, bundle));
                    }
                    te9 f = p.f();
                    if (!z) {
                        v17Var.t();
                        i3 = v17Var.t.l0();
                        v17Var.t();
                        j = v17Var.t.k();
                    }
                    return v17Var.o(u07Var, f, i3, j);
                } catch (RuntimeException e2) {
                    bmd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return eue.b(e2);
                }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((x71) obj).r0(z);
                return;
            case 2:
                bw1 bw1Var = (bw1) obj;
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null) {
                    if (z) {
                        bw1Var.finishFragment();
                        return;
                    } else {
                        ns1Var.H();
                        return;
                    }
                }
                return;
            case 7:
                ed5 ed5Var = ((fc5) obj).b;
                ed5Var.P2.C(0, null);
                UndoView X0 = ed5Var.X0();
                if (z) {
                    i2 = 101;
                }
                X0.j(i2, 0L, null);
                return;
            default:
                ow9 ow9Var = (ow9) obj;
                ow9Var.c.C(0, null);
                UndoView undoView = ow9Var.J;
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
        SharedPreferences.Editor edit = p3f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public r51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

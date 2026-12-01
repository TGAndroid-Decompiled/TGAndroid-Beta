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
public final class f51 implements fhc, ed, ez2, lbb, fb6, rf7, s27, ru2, OnSuccessListener, qua {
    public final byte a;
    public final boolean b;
    public final Object c;

    public f51(dk8 dk8Var, int i) {
        this.a = (byte) 5;
        this.c = dk8Var;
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
                g51 g51Var = (g51) obj;
                ArrayList arrayList2 = g51Var.k;
                ArrayList arrayList3 = g51Var.j;
                if (z) {
                    g51Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    g51Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                g51Var.e.run();
                return;
            default:
                lh4 lh4Var = (lh4) obj;
                LongSparseIntArray longSparseIntArray = lh4Var.I;
                lh4Var.E = i;
                if (z) {
                    lh4Var.u0(lh4Var.G, arrayList, true);
                    lh4Var.G = arrayList;
                    for (int i3 = 0; i3 < lh4Var.G.size(); i3++) {
                        lh4Var.H.remove(lh4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!bh3.B(keyAt) && !lh4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    lh4Var.u0(lh4Var.H, arrayList, false);
                    lh4Var.H = arrayList;
                    for (int i6 = 0; i6 < lh4Var.H.size(); i6++) {
                        Long l = (Long) lh4Var.H.get(i6);
                        lh4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                lh4Var.m0();
                lh4Var.l0(false);
                lh4Var.C0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((el8) obj).i0((a00) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        lz5 lz5Var = (lz5) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            lz5Var.setOnDismissListener(new hz5(lz5Var, this.b, (byte) 0));
        }
        lz5Var.dismiss();
        return false;
    }

    @Override
    public final void d(mua muaVar, float f, float f2) {
        sua suaVar = (sua) this.c;
        if (!suaVar.d && !suaVar.e && !suaVar.f && this.b) {
            suaVar.c(f, f2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((rk8) obj).D(((dk8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void j(boolean z) {
        uh3 uh3Var = (uh3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (uh3Var.b != 1) {
                z2 = false;
            }
            ebb ebbVar = uh3Var.s;
            if (z2) {
                if (!ebbVar.z) {
                    return;
                }
            } else if (!ebbVar.p) {
                return;
            }
            ebbVar.S(z2);
        }
    }

    @Override
    public final void k(long j) {
        gn gnVar = ((ed2) this.c).a.z3;
        if (gnVar != null) {
            gnVar.t(ue6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final Object m(b17 b17Var, a07 a07Var, int i) {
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
                    de9 u = or5.u(iw6.a(a07Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        b17Var.t();
                        int l0 = b17Var.t.l0();
                        b17Var.t();
                        k = b17Var.t.k();
                        i2 = l0;
                    }
                    return b17Var.o(a07Var, u, i2, k);
                } catch (RuntimeException e) {
                    bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return fte.b(e);
                }
            default:
                try {
                    or5 a = r31.a((IBinder) obj);
                    lr5 p = or5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(iw6.a(a07Var.c, bundle));
                    }
                    de9 f = p.f();
                    if (!z) {
                        b17Var.t();
                        i3 = b17Var.t.l0();
                        b17Var.t();
                        j = b17Var.t.k();
                    }
                    return b17Var.o(a07Var, f, i3, j);
                } catch (RuntimeException e2) {
                    bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return fte.b(e2);
                }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = r2f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((l71) obj).r0(z);
                return;
            case 2:
                ov1 ov1Var = (ov1) obj;
                as1 as1Var = ov1Var.a0;
                if (as1Var != null) {
                    if (z) {
                        ov1Var.finishFragment();
                        return;
                    } else {
                        as1Var.H();
                        return;
                    }
                }
                return;
            case 7:
                jc5 jc5Var = ((kb5) obj).b;
                jc5Var.P2.C(0, null);
                UndoView X0 = jc5Var.X0();
                if (z) {
                    i2 = 101;
                }
                X0.j(i2, 0L, null);
                return;
            default:
                yv9 yv9Var = (yv9) obj;
                yv9Var.c.C(0, null);
                UndoView undoView = yv9Var.J;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public f51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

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
public final class t51 implements bfc, fe, gz2, h9b, z96, ke7, m17, tu2, OnSuccessListener, msa {
    public final byte a;
    public final boolean b;
    public final Object c;

    public t51(yh8 yh8Var, int i) {
        this.a = (byte) 5;
        this.c = yh8Var;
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
                u51 u51Var = (u51) obj;
                ArrayList arrayList2 = u51Var.k;
                ArrayList arrayList3 = u51Var.j;
                if (z) {
                    u51Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    u51Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                u51Var.e.run();
                return;
            default:
                rg4 rg4Var = (rg4) obj;
                LongSparseIntArray longSparseIntArray = rg4Var.I;
                rg4Var.E = i;
                if (z) {
                    rg4Var.u0(rg4Var.G, arrayList, true);
                    rg4Var.G = arrayList;
                    for (int i3 = 0; i3 < rg4Var.G.size(); i3++) {
                        rg4Var.H.remove(rg4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!fh3.B(keyAt) && !rg4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    rg4Var.u0(rg4Var.H, arrayList, false);
                    rg4Var.H = arrayList;
                    for (int i6 = 0; i6 < rg4Var.H.size(); i6++) {
                        Long l = (Long) rg4Var.H.get(i6);
                        rg4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                rg4Var.m0();
                rg4Var.l0(false);
                rg4Var.C0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((zi8) obj).i0((o00) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        fy5 fy5Var = (fy5) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            fy5Var.setOnDismissListener(new by5(fy5Var, this.b, (byte) 0));
        }
        fy5Var.dismiss();
        return false;
    }

    @Override
    public final void h(isa isaVar, float f, float f2) {
        osa osaVar = (osa) this.c;
        if (!osaVar.d && !osaVar.e && !osaVar.f && this.b) {
            osaVar.c(f, f2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((mi8) obj).D(((yh8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void j(boolean z) {
        yh3 yh3Var = (yh3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (yh3Var.b != 1) {
                z2 = false;
            }
            z8b z8bVar = yh3Var.s;
            if (z2) {
                if (!z8bVar.z) {
                    return;
                }
            } else if (!z8bVar.p) {
                return;
            }
            z8bVar.S(z2);
        }
    }

    @Override
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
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
                    bc9 u = kq5.u(dv6.a(uy6Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        vz6Var.t();
                        int l0 = vz6Var.t.l0();
                        vz6Var.t();
                        k = vz6Var.t.k();
                        i2 = l0;
                    }
                    return vz6Var.o(uy6Var, u, i2, k);
                } catch (RuntimeException e) {
                    rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return pqe.b(e);
                }
            default:
                try {
                    kq5 a = f41.a((IBinder) obj);
                    hq5 p = kq5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(dv6.a(uy6Var.c, bundle));
                    }
                    bc9 f = p.f();
                    if (!z) {
                        vz6Var.t();
                        i3 = vz6Var.t.l0();
                        vz6Var.t();
                        j = vz6Var.t.k();
                    }
                    return vz6Var.o(uy6Var, f, i3, j);
                } catch (RuntimeException e2) {
                    rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return pqe.b(e2);
                }
        }
    }

    @Override
    public final void o(long j) {
        io ioVar = ((hd2) this.c).a.z3;
        if (ioVar != null) {
            ioVar.t(nd6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = uze.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((z71) obj).r0(z);
                return;
            case 2:
                zv1 zv1Var = (zv1) obj;
                ns1 ns1Var = zv1Var.a0;
                if (ns1Var != null) {
                    if (z) {
                        zv1Var.finishFragment();
                        return;
                    } else {
                        ns1Var.G();
                        return;
                    }
                }
                return;
            case 7:
                db5 db5Var = ((ea5) obj).b;
                db5Var.T2.C(0, null);
                UndoView d1 = db5Var.d1();
                if (z) {
                    i2 = 101;
                }
                d1.j(i2, 0L, null);
                return;
            default:
                wt9 wt9Var = (wt9) obj;
                wt9Var.c.C(0, null);
                UndoView undoView = wt9Var.J;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public t51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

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
public final class r71 implements lwc, we, w23, bpb, fl6, op7, kc7, ly2, OnSuccessListener, d8b {
    public final byte a;
    public final boolean b;
    public final Object c;

    public r71(nv8 nv8Var, int i) {
        this.a = (byte) 5;
        this.c = nv8Var;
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
                s71 s71Var = (s71) obj;
                ArrayList arrayList2 = s71Var.k;
                ArrayList arrayList3 = s71Var.j;
                if (z) {
                    s71Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    s71Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                s71Var.e.run();
                return;
            default:
                eo4 eo4Var = (eo4) obj;
                LongSparseIntArray longSparseIntArray = eo4Var.L;
                eo4Var.H = i;
                if (z) {
                    eo4Var.C0(eo4Var.J, arrayList, true);
                    eo4Var.J = arrayList;
                    for (int i3 = 0; i3 < eo4Var.J.size(); i3++) {
                        eo4Var.K.remove(eo4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!im3.B(keyAt) && !eo4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    eo4Var.C0(eo4Var.K, arrayList, false);
                    eo4Var.K = arrayList;
                    for (int i6 = 0; i6 < eo4Var.K.size(); i6++) {
                        Long l = (Long) eo4Var.K.get(i6);
                        eo4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                eo4Var.t0();
                eo4Var.s0(false);
                eo4Var.K0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((pw8) obj).i0((e20) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        i96 i96Var = (i96) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            i96Var.setOnDismissListener(new e96(i96Var, this.b, (byte) 1));
        }
        i96Var.dismiss();
        return false;
    }

    @Override
    public final void g(z7b z7bVar, float f, float f2) {
        f8b f8bVar = (f8b) this.c;
        if (!f8bVar.d && !f8bVar.e && !f8bVar.f && this.b) {
            f8bVar.c(f, f2);
        }
    }

    @Override
    public final void h(boolean z) {
        cn3 cn3Var = (cn3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (cn3Var.b != 1) {
                z2 = false;
            }
            uob uobVar = cn3Var.s;
            if (z2) {
                if (!uobVar.z) {
                    return;
                }
            } else if (!uobVar.p) {
                return;
            }
            uobVar.S(z2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((cw8) obj).E(((nv8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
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
                    zp9 u = x06.u(d67.a(s97Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        ta7Var.t();
                        int l0 = ta7Var.t.l0();
                        ta7Var.t();
                        k = ta7Var.t.k();
                        i2 = l0;
                    }
                    return ta7Var.o(s97Var, u, i2, k);
                } catch (RuntimeException e) {
                    b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return vaf.b(e);
                }
            default:
                try {
                    x06 a = d61.a((IBinder) obj);
                    v06 p = x06.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(d67.a(s97Var.c, bundle));
                    }
                    zp9 g = p.g();
                    if (!z) {
                        ta7Var.t();
                        i3 = ta7Var.t.l0();
                        ta7Var.t();
                        j = ta7Var.t.k();
                    }
                    return ta7Var.o(s97Var, g, i3, j);
                } catch (RuntimeException e2) {
                    b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return vaf.b(e2);
                }
        }
    }

    @Override
    public final void l(long j) {
        jp jpVar = ((jg2) this.c).a.F3;
        if (jpVar != null) {
            jpVar.t(uo6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = ikf.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((ba1) obj).z0(z);
                return;
            case 2:
                wx1 wx1Var = (wx1) obj;
                ju1 ju1Var = wx1Var.e0;
                if (ju1Var != null) {
                    if (z) {
                        wx1Var.finishFragment();
                        return;
                    } else {
                        ju1Var.I();
                        return;
                    }
                }
                return;
            case 7:
                ul5 ul5Var = ((wk5) obj).b;
                ul5Var.S2.C(0, null);
                UndoView Y0 = ul5Var.Y0();
                if (z) {
                    i2 = 101;
                }
                Y0.j(i2, 0L, null);
                return;
            default:
                f8a f8aVar = (f8a) obj;
                f8aVar.c.C(0, null);
                UndoView undoView = f8aVar.M;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public r71(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

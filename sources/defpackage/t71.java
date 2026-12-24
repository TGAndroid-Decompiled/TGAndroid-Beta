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
public final class t71 implements txc, we, y23, bqb, hl6, bq7, zc7, ny2, OnSuccessListener, c9b {
    public final byte a;
    public final boolean b;
    public final Object c;

    public t71(nw8 nw8Var, int i) {
        this.a = (byte) 5;
        this.c = nw8Var;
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
                u71 u71Var = (u71) obj;
                ArrayList arrayList2 = u71Var.k;
                ArrayList arrayList3 = u71Var.j;
                if (z) {
                    u71Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    u71Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                u71Var.e.run();
                return;
            default:
                go4 go4Var = (go4) obj;
                LongSparseIntArray longSparseIntArray = go4Var.L;
                go4Var.H = i;
                if (z) {
                    go4Var.C0(go4Var.J, arrayList, true);
                    go4Var.J = arrayList;
                    for (int i3 = 0; i3 < go4Var.J.size(); i3++) {
                        go4Var.K.remove(go4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!km3.B(keyAt) && !go4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    go4Var.C0(go4Var.K, arrayList, false);
                    go4Var.K = arrayList;
                    for (int i6 = 0; i6 < go4Var.K.size(); i6++) {
                        Long l = (Long) go4Var.K.get(i6);
                        go4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                go4Var.t0();
                go4Var.s0(false);
                go4Var.K0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((px8) obj).i0((e20) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        l96 l96Var = (l96) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            l96Var.setOnDismissListener(new h96(l96Var, this.b, (byte) 1));
        }
        l96Var.dismiss();
        return false;
    }

    @Override
    public final void g(y8b y8bVar, float f, float f2) {
        e9b e9bVar = (e9b) this.c;
        if (!e9bVar.d && !e9bVar.e && !e9bVar.f && this.b) {
            e9bVar.c(f, f2);
        }
    }

    @Override
    public final void h(boolean z) {
        en3 en3Var = (en3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (en3Var.b != 1) {
                z2 = false;
            }
            upb upbVar = en3Var.s;
            if (z2) {
                if (!upbVar.z) {
                    return;
                }
            } else if (!upbVar.p) {
                return;
            }
            upbVar.S(z2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((cx8) obj).E(((nw8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void l(long j) {
        jp jpVar = ((kg2) this.c).a.F3;
        if (jpVar != null) {
            jpVar.t(xo6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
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
                    zq9 u = b16.u(s67.a(ha7Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        ib7Var.t();
                        int l0 = ib7Var.t.l0();
                        ib7Var.t();
                        k = ib7Var.t.k();
                        i2 = l0;
                    }
                    return ib7Var.o(ha7Var, u, i2, k);
                } catch (RuntimeException e) {
                    j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return ybf.b(e);
                }
            default:
                try {
                    b16 a = f61.a((IBinder) obj);
                    z06 p = b16.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(s67.a(ha7Var.c, bundle));
                    }
                    zq9 g = p.g();
                    if (!z) {
                        ib7Var.t();
                        i3 = ib7Var.t.l0();
                        ib7Var.t();
                        j = ib7Var.t.k();
                    }
                    return ib7Var.o(ha7Var, g, i3, j);
                } catch (RuntimeException e2) {
                    j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return ybf.b(e2);
                }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = qlf.a((Context) this.c).edit();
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
                ((da1) obj).z0(z);
                return;
            case 2:
                yx1 yx1Var = (yx1) obj;
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var != null) {
                    if (z) {
                        yx1Var.finishFragment();
                        return;
                    } else {
                        lu1Var.I();
                        return;
                    }
                }
                return;
            case 7:
                yl5 yl5Var = ((al5) obj).b;
                yl5Var.S2.C(0, null);
                UndoView Y0 = yl5Var.Y0();
                if (z) {
                    i2 = 101;
                }
                Y0.j(i2, 0L, null);
                return;
            default:
                f9a f9aVar = (f9a) obj;
                f9aVar.c.C(0, null);
                UndoView undoView = f9aVar.M;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public t71(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

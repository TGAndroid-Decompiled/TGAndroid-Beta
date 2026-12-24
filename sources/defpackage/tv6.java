package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class tv6 implements oq8 {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public tv6(i57 i57Var, br8 br8Var) {
        this.b = new WeakReference(i57Var);
        this.c = new WeakReference(br8Var);
    }

    @Override
    public final void A(int i, pq8 pq8Var, pq8 pq8Var2) {
        bfc bfcVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                uv6 uv6Var = (uv6) obj;
                if (i == 1) {
                    long j = uv6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        uv6Var.c(j, pq8Var.f);
                    }
                    if (((o94) this.b).i()) {
                        j2 = pq8Var2.f;
                    }
                    uv6Var.c = j2;
                    bm.r(uv6Var.e);
                    return;
                }
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) obj).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i2 = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        bq8 bq8Var = xq8Var.g;
                        int i3 = xq8Var.h;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j3 = xq8Var.C;
                        long j4 = xq8Var.D;
                        long j5 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar2 = xq8Var.G;
                        try {
                            if (!y4cVar.p()) {
                                bfcVar = bfcVar2;
                                if (hlaVar.a.b >= y4cVar.o()) {
                                    z = false;
                                    uaf.p(z);
                                    a.s = new xq8(a94Var, i2, hlaVar, pq8Var, pq8Var2, i, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j3, j4, j5, dfcVar, bfcVar);
                                    a.c.a(true, true);
                                    z57 z57Var = (z57) a.h.l.e;
                                    i57 i57Var = z57Var.j;
                                    i57Var.t();
                                    z57Var.q0(i57Var.t);
                                    return;
                                }
                            } else {
                                bfcVar = bfcVar2;
                            }
                            z57 z57Var2 = (z57) a.h.l.e;
                            i57 i57Var2 = z57Var2.j;
                            i57Var2.t();
                            z57Var2.q0(i57Var2.t);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        uaf.p(z);
                        a.s = new xq8(a94Var, i2, hlaVar, pq8Var, pq8Var2, i, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j3, j4, j5, dfcVar, bfcVar);
                        a.c.a(true, true);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final void B(x07 x07Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i2 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i3 = xq8Var.h;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var2 = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uaf.p(z);
                        a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var2, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(x07 x07Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    xq8 xq8Var = a.s;
                    a94 a94Var = xq8Var.a;
                    int i = xq8Var.b;
                    hla hlaVar = xq8Var.c;
                    pq8 pq8Var = xq8Var.d;
                    pq8 pq8Var2 = xq8Var.e;
                    int i2 = xq8Var.f;
                    bq8 bq8Var = xq8Var.g;
                    int i3 = xq8Var.h;
                    boolean z2 = xq8Var.i;
                    y4c y4cVar = xq8Var.j;
                    int i4 = xq8Var.k;
                    buc bucVar = xq8Var.l;
                    float f = xq8Var.n;
                    float f2 = xq8Var.o;
                    int i5 = xq8Var.p;
                    z00 z00Var = xq8Var.q;
                    d73 d73Var = xq8Var.r;
                    ph3 ph3Var = xq8Var.s;
                    int i6 = xq8Var.t;
                    boolean z3 = xq8Var.u;
                    boolean z4 = xq8Var.v;
                    int i7 = xq8Var.w;
                    boolean z5 = xq8Var.x;
                    boolean z6 = xq8Var.y;
                    int i8 = xq8Var.z;
                    int i9 = xq8Var.A;
                    x07 x07Var2 = xq8Var.B;
                    long j = xq8Var.C;
                    long j2 = xq8Var.D;
                    long j3 = xq8Var.E;
                    dfc dfcVar = xq8Var.F;
                    bfc bfcVar = xq8Var.G;
                    if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    uaf.p(z);
                    a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(x07Var);
                        return;
                    } catch (RemoteException e) {
                        rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(y4c y4cVar, int i) {
        bfc bfcVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    br8 br8Var = (br8) ((WeakReference) this.c).get();
                    if (br8Var != null) {
                        hla R0 = br8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            xq8 xq8Var = a.s;
                            a94 a94Var = xq8Var.a;
                            int i2 = xq8Var.b;
                            hla hlaVar = xq8Var.c;
                            int i3 = xq8Var.f;
                            bq8 bq8Var = xq8Var.g;
                            int i4 = xq8Var.h;
                            boolean z2 = xq8Var.i;
                            y4c y4cVar2 = xq8Var.j;
                            int i5 = xq8Var.k;
                            buc bucVar = xq8Var.l;
                            x07 x07Var = xq8Var.m;
                            float f = xq8Var.n;
                            float f2 = xq8Var.o;
                            int i6 = xq8Var.p;
                            z00 z00Var = xq8Var.q;
                            d73 d73Var = xq8Var.r;
                            ph3 ph3Var = xq8Var.s;
                            int i7 = xq8Var.t;
                            boolean z3 = xq8Var.u;
                            boolean z4 = xq8Var.v;
                            int i8 = xq8Var.w;
                            boolean z5 = xq8Var.x;
                            boolean z6 = xq8Var.y;
                            int i9 = xq8Var.z;
                            int i10 = xq8Var.A;
                            x07 x07Var2 = xq8Var.B;
                            long j = xq8Var.C;
                            long j2 = xq8Var.D;
                            long j3 = xq8Var.E;
                            dfc dfcVar = xq8Var.F;
                            bfc bfcVar2 = xq8Var.G;
                            pq8 pq8Var = xq8Var.e;
                            pq8 pq8Var2 = R0.a;
                            if (!y4cVar2.p()) {
                                bfcVar = bfcVar2;
                                if (hlaVar.a.b >= y4cVar2.o()) {
                                    z = false;
                                    uaf.p(z);
                                    a.s = new xq8(a94Var, i2, hlaVar, pq8Var, pq8Var2, i3, bq8Var, i4, z2, bucVar, y4cVar2, i5, x07Var, f, f2, z00Var, i6, d73Var, ph3Var, i7, z3, z4, i8, i9, i10, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                                }
                            } else {
                                bfcVar = bfcVar2;
                            }
                            z = true;
                            uaf.p(z);
                            a.s = new xq8(a94Var, i2, hlaVar, pq8Var, pq8Var2, i3, bq8Var, i4, z2, bucVar, y4cVar2, i5, x07Var, f, f2, z00Var, i6, d73Var, ph3Var, i7, z3, z4, i8, i9, i10, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        }
                        a.s = a.s.c(y4cVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(y4cVar);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(a94 a94Var) {
        byte b = this.a;
    }

    @Override
    public final void F(a94 a94Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        int i = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i2 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i3 = xq8Var.h;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uaf.p(z);
                        a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            z57 z57Var = (z57) a.h.l.e;
                            i57 i57Var = z57Var.j;
                            i57Var.t();
                            z57Var.q0(i57Var.t);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(gk9 gk9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(bq8 bq8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i2 = xq8Var.f;
                        int i3 = xq8Var.h;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uaf.p(z);
                        a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            z57 z57Var = (z57) a.h.l.e;
                            i57 i57Var = z57Var.j;
                            i57Var.t();
                            z57Var.q0(i57Var.t);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(mq8 mq8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        a.f(mq8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(pn7 pn7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        a.d(new tm0(i, i2, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void P(boolean z) {
        boolean z2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                o94 o94Var = (o94) this.b;
                uv6 uv6Var = (uv6) obj;
                v86 v86Var = uv6Var.e;
                if (z) {
                    uv6Var.c = o94Var.k();
                } else {
                    long k = o94Var.k();
                    long j = uv6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        uv6Var.c(j, k);
                    }
                    uv6Var.c = -9223372036854775807L;
                }
                bm.r(v86Var);
                if (!z) {
                    bm.h3(v86Var, 60000L);
                    return;
                }
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) obj).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i2 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i3 = xq8Var.h;
                        boolean z3 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z4 = xq8Var.u;
                        boolean z5 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j2 = xq8Var.C;
                        long j3 = xq8Var.D;
                        long j4 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        uaf.p(z2);
                        a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z3, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z4, z5, i7, i8, i9, z, z6, x07Var2, j2, j3, j4, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            z57 z57Var = (z57) a.h.l.e;
                            i57 i57Var = z57Var.j;
                            i57Var.t();
                            z57Var.q0(i57Var.t);
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final i57 a() {
        return (i57) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(buc bucVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    xq8 xq8Var = a.s;
                    a94 a94Var = xq8Var.a;
                    int i = xq8Var.b;
                    hla hlaVar = xq8Var.c;
                    pq8 pq8Var = xq8Var.d;
                    pq8 pq8Var2 = xq8Var.e;
                    int i2 = xq8Var.f;
                    bq8 bq8Var = xq8Var.g;
                    int i3 = xq8Var.h;
                    boolean z2 = xq8Var.i;
                    y4c y4cVar = xq8Var.j;
                    int i4 = xq8Var.k;
                    x07 x07Var = xq8Var.m;
                    float f = xq8Var.n;
                    float f2 = xq8Var.o;
                    int i5 = xq8Var.p;
                    z00 z00Var = xq8Var.q;
                    d73 d73Var = xq8Var.r;
                    ph3 ph3Var = xq8Var.s;
                    int i6 = xq8Var.t;
                    boolean z3 = xq8Var.u;
                    boolean z4 = xq8Var.v;
                    int i7 = xq8Var.w;
                    boolean z5 = xq8Var.x;
                    boolean z6 = xq8Var.y;
                    int i8 = xq8Var.z;
                    int i9 = xq8Var.A;
                    x07 x07Var2 = xq8Var.B;
                    long j = xq8Var.C;
                    long j2 = xq8Var.D;
                    long j3 = xq8Var.E;
                    dfc dfcVar = xq8Var.F;
                    bfc bfcVar = xq8Var.G;
                    if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    uaf.p(z);
                    a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a.s = xq8Var.b(xq8Var.w, i, xq8Var.v);
                        a.c.a(true, true);
                        try {
                            z57 z57Var = (z57) a.h.l.e;
                            i57 i57Var = z57Var.j;
                            i57Var.t();
                            z57Var.q0(i57Var.t);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(nq8 nq8Var) {
        byte b = this.a;
    }

    @Override
    public final void e(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void f(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i2 = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i3 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i4 = xq8Var.h;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i5 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uaf.p(z);
                        a.s = new xq8(a94Var, i2, hlaVar, pq8Var, pq8Var2, i3, bq8Var, i4, z2, bucVar, y4cVar, i5, x07Var, f, f2, z00Var, i, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i2 = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i3 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uaf.p(z);
                        a.s = new xq8(a94Var, i2, hlaVar, pq8Var, pq8Var2, i3, bq8Var, i, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void h(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void i(int i) {
        byte b = this.a;
    }

    @Override
    public final void l(z00 z00Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i2 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i3 = xq8Var.h;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uaf.p(z);
                        a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            z57 z57Var = (z57) a.h.l.e;
                            i57 i57Var = z57Var.j;
                            i57Var.t();
                            i57Var.t.H().getClass();
                            ((q47) z57Var.p.b).a.setPlaybackToLocal(z00Var.b());
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(bfc bfcVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(bfcVar);
                        a.c.a(true, true);
                        a.d(new vi6(bfcVar, (byte) 17));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i2 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i3 = xq8Var.h;
                        boolean z3 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z4 = xq8Var.u;
                        boolean z5 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z6 = xq8Var.x;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        uaf.p(z2);
                        a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z3, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z4, z5, i7, i8, i9, z6, z, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    b57 b57Var = a.g.b;
                    lv5 M = b57Var.M();
                    for (int i = 0; i < M.size(); i++) {
                        g47 g47Var = (g47) M.get(i);
                        b57Var.C0();
                        iv2 iv2Var = (iv2) ((pt) b57Var.c).get(g47Var);
                        a.c(g47Var, new vi6((byte) 16));
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(int i, boolean z) {
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a.s = xq8Var.b(i, xq8Var.z, z);
                        a.c.a(true, true);
                        try {
                            z57 z57Var = (z57) a.h.l.e;
                            i57 i57Var = z57Var.j;
                            i57Var.t();
                            z57Var.q0(i57Var.t);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(float f) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    xq8 xq8Var = a.s;
                    a94 a94Var = xq8Var.a;
                    int i = xq8Var.b;
                    hla hlaVar = xq8Var.c;
                    pq8 pq8Var = xq8Var.d;
                    pq8 pq8Var2 = xq8Var.e;
                    int i2 = xq8Var.f;
                    bq8 bq8Var = xq8Var.g;
                    int i3 = xq8Var.h;
                    boolean z2 = xq8Var.i;
                    y4c y4cVar = xq8Var.j;
                    int i4 = xq8Var.k;
                    buc bucVar = xq8Var.l;
                    x07 x07Var = xq8Var.m;
                    float f2 = xq8Var.n;
                    int i5 = xq8Var.p;
                    z00 z00Var = xq8Var.q;
                    d73 d73Var = xq8Var.r;
                    ph3 ph3Var = xq8Var.s;
                    int i6 = xq8Var.t;
                    boolean z3 = xq8Var.u;
                    boolean z4 = xq8Var.v;
                    int i7 = xq8Var.w;
                    boolean z5 = xq8Var.x;
                    boolean z6 = xq8Var.y;
                    int i8 = xq8Var.z;
                    int i9 = xq8Var.A;
                    x07 x07Var2 = xq8Var.B;
                    long j = xq8Var.C;
                    long j2 = xq8Var.D;
                    long j3 = xq8Var.E;
                    dfc dfcVar = xq8Var.F;
                    bfc bfcVar = xq8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    uaf.p(z);
                    a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, p07 p07Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i2 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i3 = xq8Var.h;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uaf.p(z);
                        a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(p07Var);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void t(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    br8 br8Var = (br8) ((WeakReference) this.c).get();
                    if (br8Var != null) {
                        xq8 xq8Var = a.s;
                        a94 U = br8Var.U();
                        int i2 = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i3 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i4 = xq8Var.h;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i5 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i6 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i7 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i8 = xq8Var.w;
                        boolean z5 = xq8Var.y;
                        int i9 = xq8Var.z;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uaf.p(z);
                        a.s = new xq8(U, i2, hlaVar, pq8Var, pq8Var2, i3, bq8Var, i4, z2, bucVar, y4cVar, i5, x07Var, f, f2, z00Var, i6, d73Var, ph3Var, i7, z3, z4, i8, i9, i, z6, z5, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            j80 j80Var = a.h.l;
                            br8Var.U();
                            z57 z57Var = (z57) j80Var.e;
                            i57 i57Var = z57Var.j;
                            i57Var.t();
                            z57Var.q0(i57Var.t);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void v(boolean z) {
        boolean z2;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i2 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i3 = xq8Var.h;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        d73 d73Var = xq8Var.r;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        uaf.p(z2);
                        a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(d73 d73Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        xq8 xq8Var = a.s;
                        a94 a94Var = xq8Var.a;
                        int i = xq8Var.b;
                        hla hlaVar = xq8Var.c;
                        pq8 pq8Var = xq8Var.d;
                        pq8 pq8Var2 = xq8Var.e;
                        int i2 = xq8Var.f;
                        bq8 bq8Var = xq8Var.g;
                        int i3 = xq8Var.h;
                        boolean z2 = xq8Var.i;
                        y4c y4cVar = xq8Var.j;
                        int i4 = xq8Var.k;
                        buc bucVar = xq8Var.l;
                        x07 x07Var = xq8Var.m;
                        float f = xq8Var.n;
                        float f2 = xq8Var.o;
                        int i5 = xq8Var.p;
                        z00 z00Var = xq8Var.q;
                        ph3 ph3Var = xq8Var.s;
                        int i6 = xq8Var.t;
                        boolean z3 = xq8Var.u;
                        boolean z4 = xq8Var.v;
                        int i7 = xq8Var.w;
                        boolean z5 = xq8Var.x;
                        boolean z6 = xq8Var.y;
                        int i8 = xq8Var.z;
                        int i9 = xq8Var.A;
                        x07 x07Var2 = xq8Var.B;
                        long j = xq8Var.C;
                        long j2 = xq8Var.D;
                        long j3 = xq8Var.E;
                        dfc dfcVar = xq8Var.F;
                        bfc bfcVar = xq8Var.G;
                        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        uaf.p(z);
                        a.s = new xq8(a94Var, i, hlaVar, pq8Var, pq8Var2, i2, bq8Var, i3, z2, bucVar, y4cVar, i4, x07Var, f, f2, z00Var, i5, d73Var, ph3Var, i6, z3, z4, i7, i8, i9, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(dfc dfcVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                i57 a = a();
                if (a != null) {
                    a.t();
                    if (((br8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(dfcVar);
                        a.c.a(true, false);
                        a.d(new vi6(dfcVar, (byte) 15));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public tv6(uv6 uv6Var, o94 o94Var) {
        this.c = uv6Var;
        this.b = o94Var;
    }

    private final void h0() {
    }

    private final void I(nq8 nq8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(x07 x07Var) {
    }

    private final void T(pn7 pn7Var) {
    }

    private final void U(pn7 pn7Var) {
    }

    private final void W(bq8 bq8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(a94 a94Var) {
    }

    private final void a0(a94 a94Var) {
    }

    private final void b0(a94 a94Var) {
    }

    private final void e0(x07 x07Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i0(int i) {
    }

    private final void j(z00 z00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(mq8 mq8Var) {
    }

    private final void o0(bfc bfcVar) {
    }

    private final void p0(dfc dfcVar) {
    }

    private final void q0(buc bucVar) {
    }

    private final void r0(float f) {
    }

    private final void s(d73 d73Var) {
    }

    private final void u(gk9 gk9Var) {
    }

    private final void w(gk9 gk9Var) {
    }

    private final void y(nq8 nq8Var) {
    }

    private final void R(int i, p07 p07Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(y4c y4cVar, int i) {
    }
}

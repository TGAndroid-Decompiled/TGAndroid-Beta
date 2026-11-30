package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class rq6 implements lj8 {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public rq6(d07 d07Var, yj8 yj8Var) {
        this.b = new WeakReference(d07Var);
        this.c = new WeakReference(yj8Var);
    }

    @Override
    public final void A(int i, mj8 mj8Var, mj8 mj8Var2) {
        a6c a6cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                sq6 sq6Var = (sq6) obj;
                if (i == 1) {
                    long j = sq6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        sq6Var.c(j, mj8Var.f);
                    }
                    if (((d74) this.b).i()) {
                        j2 = mj8Var2.f;
                    }
                    sq6Var.c = j2;
                    hl.r(sq6Var.e);
                    return;
                }
                return;
            default:
                d07 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((yj8) ((WeakReference) obj).get()) != null) {
                        uj8 uj8Var = i2.s;
                        p64 p64Var = uj8Var.a;
                        int i3 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        yi8 yi8Var = uj8Var.g;
                        int i4 = uj8Var.h;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j3 = uj8Var.C;
                        long j4 = uj8Var.D;
                        long j5 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar2 = uj8Var.G;
                        try {
                            if (!xvbVar.p()) {
                                a6cVar = a6cVar2;
                                if (wdaVar.a.b >= xvbVar.o()) {
                                    z = false;
                                    u0f.p(z);
                                    i2.s = new uj8(p64Var, i3, wdaVar, mj8Var, mj8Var2, i, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j3, j4, j5, d6cVar, a6cVar);
                                    i2.c.a(true, true);
                                    v07 v07Var = (v07) i2.h.l.e;
                                    d07 d07Var = v07Var.j;
                                    d07Var.t();
                                    v07Var.q0(d07Var.t);
                                    return;
                                }
                            } else {
                                a6cVar = a6cVar2;
                            }
                            v07 v07Var2 = (v07) i2.h.l.e;
                            d07 d07Var2 = v07Var2.j;
                            d07Var2.t();
                            v07Var2.q0(d07Var2.t);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        u0f.p(z);
                        i2.s = new uj8(p64Var, i3, wdaVar, mj8Var, mj8Var2, i, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j3, j4, j5, d6cVar, a6cVar);
                        i2.c.a(true, true);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final void B(tv6 tv6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i.s;
                        p64 p64Var = uj8Var.a;
                        int i2 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i3 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i4 = uj8Var.h;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var2 = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u0f.p(z);
                        i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var2, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var, j, j2, j3, d6cVar, a6cVar);
                        i.c.a(true, true);
                        try {
                            i.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(tv6 tv6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    uj8 uj8Var = i.s;
                    p64 p64Var = uj8Var.a;
                    int i2 = uj8Var.b;
                    wda wdaVar = uj8Var.c;
                    mj8 mj8Var = uj8Var.d;
                    mj8 mj8Var2 = uj8Var.e;
                    int i3 = uj8Var.f;
                    yi8 yi8Var = uj8Var.g;
                    int i4 = uj8Var.h;
                    boolean z2 = uj8Var.i;
                    xvb xvbVar = uj8Var.j;
                    int i5 = uj8Var.k;
                    fkc fkcVar = uj8Var.l;
                    float f = uj8Var.n;
                    float f2 = uj8Var.o;
                    int i6 = uj8Var.p;
                    nz nzVar = uj8Var.q;
                    y43 y43Var = uj8Var.r;
                    jf3 jf3Var = uj8Var.s;
                    int i7 = uj8Var.t;
                    boolean z3 = uj8Var.u;
                    boolean z4 = uj8Var.v;
                    int i8 = uj8Var.w;
                    boolean z5 = uj8Var.x;
                    boolean z6 = uj8Var.y;
                    int i9 = uj8Var.z;
                    int i10 = uj8Var.A;
                    tv6 tv6Var2 = uj8Var.B;
                    long j = uj8Var.C;
                    long j2 = uj8Var.D;
                    long j3 = uj8Var.E;
                    d6c d6cVar = uj8Var.F;
                    a6c a6cVar = uj8Var.G;
                    if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u0f.p(z);
                    i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                    i.c.a(true, true);
                    try {
                        i.h.l.q(tv6Var);
                        return;
                    } catch (RemoteException e) {
                        xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(xvb xvbVar, int i) {
        a6c a6cVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i2 = i();
                if (i2 != null) {
                    i2.t();
                    yj8 yj8Var = (yj8) ((WeakReference) this.c).get();
                    if (yj8Var != null) {
                        wda R0 = yj8Var.R0();
                        if (i == 0 && i2.s.j.p()) {
                            uj8 uj8Var = i2.s;
                            p64 p64Var = uj8Var.a;
                            int i3 = uj8Var.b;
                            wda wdaVar = uj8Var.c;
                            int i4 = uj8Var.f;
                            yi8 yi8Var = uj8Var.g;
                            int i5 = uj8Var.h;
                            boolean z2 = uj8Var.i;
                            xvb xvbVar2 = uj8Var.j;
                            int i6 = uj8Var.k;
                            fkc fkcVar = uj8Var.l;
                            tv6 tv6Var = uj8Var.m;
                            float f = uj8Var.n;
                            float f2 = uj8Var.o;
                            int i7 = uj8Var.p;
                            nz nzVar = uj8Var.q;
                            y43 y43Var = uj8Var.r;
                            jf3 jf3Var = uj8Var.s;
                            int i8 = uj8Var.t;
                            boolean z3 = uj8Var.u;
                            boolean z4 = uj8Var.v;
                            int i9 = uj8Var.w;
                            boolean z5 = uj8Var.x;
                            boolean z6 = uj8Var.y;
                            int i10 = uj8Var.z;
                            int i11 = uj8Var.A;
                            tv6 tv6Var2 = uj8Var.B;
                            long j = uj8Var.C;
                            long j2 = uj8Var.D;
                            long j3 = uj8Var.E;
                            d6c d6cVar = uj8Var.F;
                            a6c a6cVar2 = uj8Var.G;
                            mj8 mj8Var = uj8Var.e;
                            mj8 mj8Var2 = R0.a;
                            if (!xvbVar2.p()) {
                                a6cVar = a6cVar2;
                                if (wdaVar.a.b >= xvbVar2.o()) {
                                    z = false;
                                    u0f.p(z);
                                    i2.s = new uj8(p64Var, i3, wdaVar, mj8Var, mj8Var2, i4, yi8Var, i5, z2, fkcVar, xvbVar2, i6, tv6Var, f, f2, nzVar, i7, y43Var, jf3Var, i8, z3, z4, i9, i10, i11, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                                }
                            } else {
                                a6cVar = a6cVar2;
                            }
                            z = true;
                            u0f.p(z);
                            i2.s = new uj8(p64Var, i3, wdaVar, mj8Var, mj8Var2, i4, yi8Var, i5, z2, fkcVar, xvbVar2, i6, tv6Var, f, f2, nzVar, i7, y43Var, jf3Var, i8, z3, z4, i9, i10, i11, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        }
                        i2.s = i2.s.c(xvbVar, R0, i);
                        i2.c.a(false, true);
                        try {
                            i2.h.l.t(xvbVar);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(p64 p64Var) {
        byte b = this.a;
    }

    @Override
    public final void F(p64 p64Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i.s;
                        int i2 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i3 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i4 = uj8Var.h;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u0f.p(z);
                        i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i.c.a(true, true);
                        try {
                            v07 v07Var = (v07) i.h.l.e;
                            d07 d07Var = v07Var.j;
                            d07Var.t();
                            v07Var.q0(d07Var.t);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(yc9 yc9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(yi8 yi8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i.s;
                        p64 p64Var = uj8Var.a;
                        int i2 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i3 = uj8Var.f;
                        int i4 = uj8Var.h;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u0f.p(z);
                        i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i.c.a(true, true);
                        try {
                            v07 v07Var = (v07) i.h.l.e;
                            d07 d07Var = v07Var.j;
                            d07Var.t();
                            v07Var.q0(d07Var.t);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(jj8 jj8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        i.f(jj8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(fi7 fi7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i3 = i();
                if (i3 != null) {
                    i3.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        i3.d(new ml0(i, i2, (byte) 3));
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
                d74 d74Var = (d74) this.b;
                sq6 sq6Var = (sq6) obj;
                hb6 hb6Var = sq6Var.e;
                if (z) {
                    sq6Var.c = d74Var.k();
                } else {
                    long k = d74Var.k();
                    long j = sq6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        sq6Var.c(j, k);
                    }
                    sq6Var.c = -9223372036854775807L;
                }
                hl.r(hb6Var);
                if (!z) {
                    hl.e3(hb6Var, 60000L);
                    return;
                }
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) obj).get()) != null) {
                        uj8 uj8Var = i.s;
                        p64 p64Var = uj8Var.a;
                        int i2 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i3 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i4 = uj8Var.h;
                        boolean z3 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z4 = uj8Var.u;
                        boolean z5 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j2 = uj8Var.C;
                        long j3 = uj8Var.D;
                        long j4 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        u0f.p(z2);
                        i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z3, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z4, z5, i8, i9, i10, z, z6, tv6Var2, j2, j3, j4, d6cVar, a6cVar);
                        i.c.a(true, true);
                        try {
                            v07 v07Var = (v07) i.h.l.e;
                            d07 d07Var = v07Var.j;
                            d07Var.t();
                            v07Var.q0(d07Var.t);
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        i.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(fkc fkcVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    uj8 uj8Var = i.s;
                    p64 p64Var = uj8Var.a;
                    int i2 = uj8Var.b;
                    wda wdaVar = uj8Var.c;
                    mj8 mj8Var = uj8Var.d;
                    mj8 mj8Var2 = uj8Var.e;
                    int i3 = uj8Var.f;
                    yi8 yi8Var = uj8Var.g;
                    int i4 = uj8Var.h;
                    boolean z2 = uj8Var.i;
                    xvb xvbVar = uj8Var.j;
                    int i5 = uj8Var.k;
                    tv6 tv6Var = uj8Var.m;
                    float f = uj8Var.n;
                    float f2 = uj8Var.o;
                    int i6 = uj8Var.p;
                    nz nzVar = uj8Var.q;
                    y43 y43Var = uj8Var.r;
                    jf3 jf3Var = uj8Var.s;
                    int i7 = uj8Var.t;
                    boolean z3 = uj8Var.u;
                    boolean z4 = uj8Var.v;
                    int i8 = uj8Var.w;
                    boolean z5 = uj8Var.x;
                    boolean z6 = uj8Var.y;
                    int i9 = uj8Var.z;
                    int i10 = uj8Var.A;
                    tv6 tv6Var2 = uj8Var.B;
                    long j = uj8Var.C;
                    long j2 = uj8Var.D;
                    long j3 = uj8Var.E;
                    d6c d6cVar = uj8Var.F;
                    a6c a6cVar = uj8Var.G;
                    if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u0f.p(z);
                    i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                    i.c.a(true, true);
                    try {
                        i.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i2.s;
                        i2.s = uj8Var.b(uj8Var.w, i, uj8Var.v);
                        i2.c.a(true, true);
                        try {
                            v07 v07Var = (v07) i2.h.l.e;
                            d07 d07Var = v07Var.j;
                            d07Var.t();
                            v07Var.q0(d07Var.t);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(kj8 kj8Var) {
        byte b = this.a;
    }

    @Override
    public final void d(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i2.s;
                        p64 p64Var = uj8Var.a;
                        int i3 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i4 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i5 = uj8Var.h;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i6 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u0f.p(z);
                        i2.s = new uj8(p64Var, i3, wdaVar, mj8Var, mj8Var2, i4, yi8Var, i5, z2, fkcVar, xvbVar, i6, tv6Var, f, f2, nzVar, i, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i2.c.a(true, true);
                        try {
                            i2.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void f(int i) {
        byte b = this.a;
    }

    @Override
    public final void g(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i2.s;
                        p64 p64Var = uj8Var.a;
                        int i3 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i4 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u0f.p(z);
                        i2.s = new uj8(p64Var, i3, wdaVar, mj8Var, mj8Var2, i4, yi8Var, i, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i2.c.a(true, true);
                        try {
                            i2.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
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

    public final d07 i() {
        return (d07) ((WeakReference) this.b).get();
    }

    @Override
    public final void l(nz nzVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i.s;
                        p64 p64Var = uj8Var.a;
                        int i2 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i3 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i4 = uj8Var.h;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u0f.p(z);
                        i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i.c.a(true, true);
                        try {
                            v07 v07Var = (v07) i.h.l.e;
                            d07 d07Var = v07Var.j;
                            d07Var.t();
                            d07Var.t.H().getClass();
                            ((lz6) v07Var.p.b).a.setPlaybackToLocal(nzVar.b());
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(a6c a6cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        i.s = i.s.d(a6cVar);
                        i.c.a(true, true);
                        i.d(new wd6(a6cVar, (byte) 16));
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
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i.s;
                        p64 p64Var = uj8Var.a;
                        int i2 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i3 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i4 = uj8Var.h;
                        boolean z3 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z4 = uj8Var.u;
                        boolean z5 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z6 = uj8Var.x;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        u0f.p(z2);
                        i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z3, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z4, z5, i8, i9, i10, z6, z, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i.c.a(true, true);
                        try {
                            i.h.l.getClass();
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        i.r();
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
                d07 i = i();
                if (i != null) {
                    i.t();
                    wz6 wz6Var = i.g.b;
                    sq5 L = wz6Var.L();
                    for (int i2 = 0; i2 < L.size(); i2++) {
                        cz6 cz6Var = (cz6) L.get(i2);
                        wz6Var.B0();
                        et2 et2Var = (et2) ((ps) wz6Var.c).get(cz6Var);
                        i.c(cz6Var, new wd6((byte) 15));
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
                d07 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i2.s;
                        i2.s = uj8Var.b(i, uj8Var.z, z);
                        i2.c.a(true, true);
                        try {
                            v07 v07Var = (v07) i2.h.l.e;
                            d07 d07Var = v07Var.j;
                            d07Var.t();
                            v07Var.q0(d07Var.t);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                d07 i = i();
                if (i != null) {
                    i.t();
                    uj8 uj8Var = i.s;
                    p64 p64Var = uj8Var.a;
                    int i2 = uj8Var.b;
                    wda wdaVar = uj8Var.c;
                    mj8 mj8Var = uj8Var.d;
                    mj8 mj8Var2 = uj8Var.e;
                    int i3 = uj8Var.f;
                    yi8 yi8Var = uj8Var.g;
                    int i4 = uj8Var.h;
                    boolean z2 = uj8Var.i;
                    xvb xvbVar = uj8Var.j;
                    int i5 = uj8Var.k;
                    fkc fkcVar = uj8Var.l;
                    tv6 tv6Var = uj8Var.m;
                    float f2 = uj8Var.n;
                    int i6 = uj8Var.p;
                    nz nzVar = uj8Var.q;
                    y43 y43Var = uj8Var.r;
                    jf3 jf3Var = uj8Var.s;
                    int i7 = uj8Var.t;
                    boolean z3 = uj8Var.u;
                    boolean z4 = uj8Var.v;
                    int i8 = uj8Var.w;
                    boolean z5 = uj8Var.x;
                    boolean z6 = uj8Var.y;
                    int i9 = uj8Var.z;
                    int i10 = uj8Var.A;
                    tv6 tv6Var2 = uj8Var.B;
                    long j = uj8Var.C;
                    long j2 = uj8Var.D;
                    long j3 = uj8Var.E;
                    d6c d6cVar = uj8Var.F;
                    a6c a6cVar = uj8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u0f.p(z);
                    i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                    i.c.a(true, true);
                    try {
                        i.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, lv6 lv6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i2.s;
                        p64 p64Var = uj8Var.a;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i3 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i4 = uj8Var.h;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u0f.p(z);
                        i2.s = new uj8(p64Var, i, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i2.c.a(true, true);
                        try {
                            i2.h.l.o(lv6Var);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                d07 i2 = i();
                if (i2 != null) {
                    i2.t();
                    yj8 yj8Var = (yj8) ((WeakReference) this.c).get();
                    if (yj8Var != null) {
                        uj8 uj8Var = i2.s;
                        p64 U = yj8Var.U();
                        int i3 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i4 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i5 = uj8Var.h;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i6 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i7 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i8 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i9 = uj8Var.w;
                        boolean z5 = uj8Var.y;
                        int i10 = uj8Var.z;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i10 == 0) {
                            z6 = true;
                        }
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u0f.p(z);
                        i2.s = new uj8(U, i3, wdaVar, mj8Var, mj8Var2, i4, yi8Var, i5, z2, fkcVar, xvbVar, i6, tv6Var, f, f2, nzVar, i7, y43Var, jf3Var, i8, z3, z4, i9, i10, i, z6, z5, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i2.c.a(true, true);
                        try {
                            a70 a70Var = i2.h.l;
                            yj8Var.U();
                            v07 v07Var = (v07) a70Var.e;
                            d07 d07Var = v07Var.j;
                            d07Var.t();
                            v07Var.q0(d07Var.t);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i.s;
                        p64 p64Var = uj8Var.a;
                        int i2 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i3 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i4 = uj8Var.h;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        y43 y43Var = uj8Var.r;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        u0f.p(z2);
                        i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i.c.a(true, true);
                        try {
                            i.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(y43 y43Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        uj8 uj8Var = i.s;
                        p64 p64Var = uj8Var.a;
                        int i2 = uj8Var.b;
                        wda wdaVar = uj8Var.c;
                        mj8 mj8Var = uj8Var.d;
                        mj8 mj8Var2 = uj8Var.e;
                        int i3 = uj8Var.f;
                        yi8 yi8Var = uj8Var.g;
                        int i4 = uj8Var.h;
                        boolean z2 = uj8Var.i;
                        xvb xvbVar = uj8Var.j;
                        int i5 = uj8Var.k;
                        fkc fkcVar = uj8Var.l;
                        tv6 tv6Var = uj8Var.m;
                        float f = uj8Var.n;
                        float f2 = uj8Var.o;
                        int i6 = uj8Var.p;
                        nz nzVar = uj8Var.q;
                        jf3 jf3Var = uj8Var.s;
                        int i7 = uj8Var.t;
                        boolean z3 = uj8Var.u;
                        boolean z4 = uj8Var.v;
                        int i8 = uj8Var.w;
                        boolean z5 = uj8Var.x;
                        boolean z6 = uj8Var.y;
                        int i9 = uj8Var.z;
                        int i10 = uj8Var.A;
                        tv6 tv6Var2 = uj8Var.B;
                        long j = uj8Var.C;
                        long j2 = uj8Var.D;
                        long j3 = uj8Var.E;
                        d6c d6cVar = uj8Var.F;
                        a6c a6cVar = uj8Var.G;
                        if (!xvbVar.p() && wdaVar.a.b >= xvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u0f.p(z);
                        i.s = new uj8(p64Var, i2, wdaVar, mj8Var, mj8Var2, i3, yi8Var, i4, z2, fkcVar, xvbVar, i5, tv6Var, f, f2, nzVar, i6, y43Var, jf3Var, i7, z3, z4, i8, i9, i10, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
                        i.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(d6c d6cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                d07 i = i();
                if (i != null) {
                    i.t();
                    if (((yj8) ((WeakReference) this.c).get()) != null) {
                        i.s = i.s.a(d6cVar);
                        i.c.a(true, false);
                        i.d(new wd6(d6cVar, (byte) 14));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public rq6(sq6 sq6Var, d74 d74Var) {
        this.c = sq6Var;
        this.b = d74Var;
    }

    private final void I(kj8 kj8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(tv6 tv6Var) {
    }

    private final void T(fi7 fi7Var) {
    }

    private final void U(fi7 fi7Var) {
    }

    private final void W(yi8 yi8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(p64 p64Var) {
    }

    private final void a0(p64 p64Var) {
    }

    private final void b0(p64 p64Var) {
    }

    private final void e0(tv6 tv6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i0(int i) {
    }

    private final void j(nz nzVar) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(jj8 jj8Var) {
    }

    private final void o0(a6c a6cVar) {
    }

    private final void p0(d6c d6cVar) {
    }

    private final void q0(fkc fkcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(y43 y43Var) {
    }

    private final void u(yc9 yc9Var) {
    }

    private final void w(yc9 yc9Var) {
    }

    private final void y(kj8 kj8Var) {
    }

    private final void R(int i, lv6 lv6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(xvb xvbVar, int i) {
    }
}

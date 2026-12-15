package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class qu6 implements wo8 {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public qu6(e47 e47Var, jp8 jp8Var) {
        this.b = new WeakReference(e47Var);
        this.c = new WeakReference(jp8Var);
    }

    @Override
    public final void A(int i, xo8 xo8Var, xo8 xo8Var2) {
        kcc kccVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ru6 ru6Var = (ru6) obj;
                if (i == 1) {
                    long j = ru6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        ru6Var.c(j, xo8Var.f);
                    }
                    if (((r94) this.b).k()) {
                        j2 = xo8Var2.f;
                    }
                    ru6Var.c = j2;
                    bm.r(ru6Var.e);
                    return;
                }
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) obj).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i2 = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        jo8 jo8Var = fp8Var.g;
                        int i3 = fp8Var.h;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j3 = fp8Var.C;
                        long j4 = fp8Var.D;
                        long j5 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar2 = fp8Var.G;
                        try {
                            if (!j2cVar.p()) {
                                kccVar = kccVar2;
                                if (jjaVar.a.b >= j2cVar.o()) {
                                    z = false;
                                    m7f.p(z);
                                    a.s = new fp8(d94Var, i2, jjaVar, xo8Var, xo8Var2, i, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j3, j4, j5, nccVar, kccVar);
                                    a.c.a(true, true);
                                    v47 v47Var = (v47) a.h.l.e;
                                    e47 e47Var = v47Var.j;
                                    e47Var.t();
                                    v47Var.q0(e47Var.t);
                                    return;
                                }
                            } else {
                                kccVar = kccVar2;
                            }
                            v47 v47Var2 = (v47) a.h.l.e;
                            e47 e47Var2 = v47Var2.j;
                            e47Var2.t();
                            v47Var2.q0(e47Var2.t);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        m7f.p(z);
                        a.s = new fp8(d94Var, i2, jjaVar, xo8Var, xo8Var2, i, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j3, j4, j5, nccVar, kccVar);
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
    public final void B(tz6 tz6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i2 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i3 = fp8Var.h;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var2 = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7f.p(z);
                        a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var2, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(tz6 tz6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    fp8 fp8Var = a.s;
                    d94 d94Var = fp8Var.a;
                    int i = fp8Var.b;
                    jja jjaVar = fp8Var.c;
                    xo8 xo8Var = fp8Var.d;
                    xo8 xo8Var2 = fp8Var.e;
                    int i2 = fp8Var.f;
                    jo8 jo8Var = fp8Var.g;
                    int i3 = fp8Var.h;
                    boolean z2 = fp8Var.i;
                    j2c j2cVar = fp8Var.j;
                    int i4 = fp8Var.k;
                    sqc sqcVar = fp8Var.l;
                    float f = fp8Var.n;
                    float f2 = fp8Var.o;
                    int i5 = fp8Var.p;
                    y00 y00Var = fp8Var.q;
                    i73 i73Var = fp8Var.r;
                    rh3 rh3Var = fp8Var.s;
                    int i6 = fp8Var.t;
                    boolean z3 = fp8Var.u;
                    boolean z4 = fp8Var.v;
                    int i7 = fp8Var.w;
                    boolean z5 = fp8Var.x;
                    boolean z6 = fp8Var.y;
                    int i8 = fp8Var.z;
                    int i9 = fp8Var.A;
                    tz6 tz6Var2 = fp8Var.B;
                    long j = fp8Var.C;
                    long j2 = fp8Var.D;
                    long j3 = fp8Var.E;
                    ncc nccVar = fp8Var.F;
                    kcc kccVar = fp8Var.G;
                    if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    m7f.p(z);
                    a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(tz6Var);
                        return;
                    } catch (RemoteException e) {
                        lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(j2c j2cVar, int i) {
        kcc kccVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    jp8 jp8Var = (jp8) ((WeakReference) this.c).get();
                    if (jp8Var != null) {
                        jja R0 = jp8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            fp8 fp8Var = a.s;
                            d94 d94Var = fp8Var.a;
                            int i2 = fp8Var.b;
                            jja jjaVar = fp8Var.c;
                            int i3 = fp8Var.f;
                            jo8 jo8Var = fp8Var.g;
                            int i4 = fp8Var.h;
                            boolean z2 = fp8Var.i;
                            j2c j2cVar2 = fp8Var.j;
                            int i5 = fp8Var.k;
                            sqc sqcVar = fp8Var.l;
                            tz6 tz6Var = fp8Var.m;
                            float f = fp8Var.n;
                            float f2 = fp8Var.o;
                            int i6 = fp8Var.p;
                            y00 y00Var = fp8Var.q;
                            i73 i73Var = fp8Var.r;
                            rh3 rh3Var = fp8Var.s;
                            int i7 = fp8Var.t;
                            boolean z3 = fp8Var.u;
                            boolean z4 = fp8Var.v;
                            int i8 = fp8Var.w;
                            boolean z5 = fp8Var.x;
                            boolean z6 = fp8Var.y;
                            int i9 = fp8Var.z;
                            int i10 = fp8Var.A;
                            tz6 tz6Var2 = fp8Var.B;
                            long j = fp8Var.C;
                            long j2 = fp8Var.D;
                            long j3 = fp8Var.E;
                            ncc nccVar = fp8Var.F;
                            kcc kccVar2 = fp8Var.G;
                            xo8 xo8Var = fp8Var.e;
                            xo8 xo8Var2 = R0.a;
                            if (!j2cVar2.p()) {
                                kccVar = kccVar2;
                                if (jjaVar.a.b >= j2cVar2.o()) {
                                    z = false;
                                    m7f.p(z);
                                    a.s = new fp8(d94Var, i2, jjaVar, xo8Var, xo8Var2, i3, jo8Var, i4, z2, sqcVar, j2cVar2, i5, tz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                                }
                            } else {
                                kccVar = kccVar2;
                            }
                            z = true;
                            m7f.p(z);
                            a.s = new fp8(d94Var, i2, jjaVar, xo8Var, xo8Var2, i3, jo8Var, i4, z2, sqcVar, j2cVar2, i5, tz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                        }
                        a.s = a.s.c(j2cVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(j2cVar);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(d94 d94Var) {
        byte b = this.a;
    }

    @Override
    public final void F(d94 d94Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        int i = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i2 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i3 = fp8Var.h;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7f.p(z);
                        a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            e47 e47Var = v47Var.j;
                            e47Var.t();
                            v47Var.q0(e47Var.t);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(ji9 ji9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(jo8 jo8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i2 = fp8Var.f;
                        int i3 = fp8Var.h;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7f.p(z);
                        a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            e47 e47Var = v47Var.j;
                            e47Var.t();
                            v47Var.q0(e47Var.t);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(uo8 uo8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        a.f(uo8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(lm7 lm7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        a.d(new vm0(i, i2, (byte) 3));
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
                r94 r94Var = (r94) this.b;
                ru6 ru6Var = (ru6) obj;
                g86 g86Var = ru6Var.e;
                if (z) {
                    ru6Var.c = r94Var.n();
                } else {
                    long n = r94Var.n();
                    long j = ru6Var.c;
                    if (j != -9223372036854775807L && n > j) {
                        ru6Var.c(j, n);
                    }
                    ru6Var.c = -9223372036854775807L;
                }
                bm.r(g86Var);
                if (!z) {
                    bm.g3(g86Var, 60000L);
                    return;
                }
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) obj).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i2 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i3 = fp8Var.h;
                        boolean z3 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z4 = fp8Var.u;
                        boolean z5 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j2 = fp8Var.C;
                        long j3 = fp8Var.D;
                        long j4 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        m7f.p(z2);
                        a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z3, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z4, z5, i7, i8, i9, z, z6, tz6Var2, j2, j3, j4, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            e47 e47Var = v47Var.j;
                            e47Var.t();
                            v47Var.q0(e47Var.t);
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final e47 a() {
        return (e47) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(sqc sqcVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    fp8 fp8Var = a.s;
                    d94 d94Var = fp8Var.a;
                    int i = fp8Var.b;
                    jja jjaVar = fp8Var.c;
                    xo8 xo8Var = fp8Var.d;
                    xo8 xo8Var2 = fp8Var.e;
                    int i2 = fp8Var.f;
                    jo8 jo8Var = fp8Var.g;
                    int i3 = fp8Var.h;
                    boolean z2 = fp8Var.i;
                    j2c j2cVar = fp8Var.j;
                    int i4 = fp8Var.k;
                    tz6 tz6Var = fp8Var.m;
                    float f = fp8Var.n;
                    float f2 = fp8Var.o;
                    int i5 = fp8Var.p;
                    y00 y00Var = fp8Var.q;
                    i73 i73Var = fp8Var.r;
                    rh3 rh3Var = fp8Var.s;
                    int i6 = fp8Var.t;
                    boolean z3 = fp8Var.u;
                    boolean z4 = fp8Var.v;
                    int i7 = fp8Var.w;
                    boolean z5 = fp8Var.x;
                    boolean z6 = fp8Var.y;
                    int i8 = fp8Var.z;
                    int i9 = fp8Var.A;
                    tz6 tz6Var2 = fp8Var.B;
                    long j = fp8Var.C;
                    long j2 = fp8Var.D;
                    long j3 = fp8Var.E;
                    ncc nccVar = fp8Var.F;
                    kcc kccVar = fp8Var.G;
                    if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    m7f.p(z);
                    a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        a.s = fp8Var.b(fp8Var.w, i, fp8Var.v);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            e47 e47Var = v47Var.j;
                            e47Var.t();
                            v47Var.q0(e47Var.t);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(vo8 vo8Var) {
        byte b = this.a;
    }

    @Override
    public final void e(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i2 = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i3 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i4 = fp8Var.h;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i5 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7f.p(z);
                        a.s = new fp8(d94Var, i2, jjaVar, xo8Var, xo8Var2, i3, jo8Var, i4, z2, sqcVar, j2cVar, i5, tz6Var, f, f2, y00Var, i, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void g(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i2 = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i3 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7f.p(z);
                        a.s = new fp8(d94Var, i2, jjaVar, xo8Var, xo8Var2, i3, jo8Var, i, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void h(int i) {
        byte b = this.a;
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(y00 y00Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i2 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i3 = fp8Var.h;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7f.p(z);
                        a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            e47 e47Var = v47Var.j;
                            e47Var.t();
                            e47Var.t.H().getClass();
                            ((l37) v47Var.p.b).a.setPlaybackToLocal(y00Var.b());
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(kcc kccVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(kccVar);
                        a.c.a(true, true);
                        a.d(new hi6(kccVar, (byte) 17));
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
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i2 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i3 = fp8Var.h;
                        boolean z3 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z4 = fp8Var.u;
                        boolean z5 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z6 = fp8Var.x;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        m7f.p(z2);
                        a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z3, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z4, z5, i7, i8, i9, z6, z, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e47 a = a();
                if (a != null) {
                    a.t();
                    w37 w37Var = a.g.b;
                    zu5 L = w37Var.L();
                    for (int i = 0; i < L.size(); i++) {
                        b37 b37Var = (b37) L.get(i);
                        w37Var.y0();
                        kv2 kv2Var = (kv2) ((pt) w37Var.c).get(b37Var);
                        a.c(b37Var, new hi6((byte) 16));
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
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        a.s = fp8Var.b(i, fp8Var.z, z);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            e47 e47Var = v47Var.j;
                            e47Var.t();
                            v47Var.q0(e47Var.t);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e47 a = a();
                if (a != null) {
                    a.t();
                    fp8 fp8Var = a.s;
                    d94 d94Var = fp8Var.a;
                    int i = fp8Var.b;
                    jja jjaVar = fp8Var.c;
                    xo8 xo8Var = fp8Var.d;
                    xo8 xo8Var2 = fp8Var.e;
                    int i2 = fp8Var.f;
                    jo8 jo8Var = fp8Var.g;
                    int i3 = fp8Var.h;
                    boolean z2 = fp8Var.i;
                    j2c j2cVar = fp8Var.j;
                    int i4 = fp8Var.k;
                    sqc sqcVar = fp8Var.l;
                    tz6 tz6Var = fp8Var.m;
                    float f2 = fp8Var.n;
                    int i5 = fp8Var.p;
                    y00 y00Var = fp8Var.q;
                    i73 i73Var = fp8Var.r;
                    rh3 rh3Var = fp8Var.s;
                    int i6 = fp8Var.t;
                    boolean z3 = fp8Var.u;
                    boolean z4 = fp8Var.v;
                    int i7 = fp8Var.w;
                    boolean z5 = fp8Var.x;
                    boolean z6 = fp8Var.y;
                    int i8 = fp8Var.z;
                    int i9 = fp8Var.A;
                    tz6 tz6Var2 = fp8Var.B;
                    long j = fp8Var.C;
                    long j2 = fp8Var.D;
                    long j3 = fp8Var.E;
                    ncc nccVar = fp8Var.F;
                    kcc kccVar = fp8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    m7f.p(z);
                    a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, lz6 lz6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i2 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i3 = fp8Var.h;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7f.p(z);
                        a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(lz6Var);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e47 a = a();
                if (a != null) {
                    a.t();
                    jp8 jp8Var = (jp8) ((WeakReference) this.c).get();
                    if (jp8Var != null) {
                        fp8 fp8Var = a.s;
                        d94 U = jp8Var.U();
                        int i2 = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i3 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i4 = fp8Var.h;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i5 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i6 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i7 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i8 = fp8Var.w;
                        boolean z5 = fp8Var.y;
                        int i9 = fp8Var.z;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7f.p(z);
                        a.s = new fp8(U, i2, jjaVar, xo8Var, xo8Var2, i3, jo8Var, i4, z2, sqcVar, j2cVar, i5, tz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i, z6, z5, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            j80 j80Var = a.h.l;
                            jp8Var.U();
                            v47 v47Var = (v47) j80Var.e;
                            e47 e47Var = v47Var.j;
                            e47Var.t();
                            v47Var.q0(e47Var.t);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i2 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i3 = fp8Var.h;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        i73 i73Var = fp8Var.r;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        m7f.p(z2);
                        a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(i73 i73Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        fp8 fp8Var = a.s;
                        d94 d94Var = fp8Var.a;
                        int i = fp8Var.b;
                        jja jjaVar = fp8Var.c;
                        xo8 xo8Var = fp8Var.d;
                        xo8 xo8Var2 = fp8Var.e;
                        int i2 = fp8Var.f;
                        jo8 jo8Var = fp8Var.g;
                        int i3 = fp8Var.h;
                        boolean z2 = fp8Var.i;
                        j2c j2cVar = fp8Var.j;
                        int i4 = fp8Var.k;
                        sqc sqcVar = fp8Var.l;
                        tz6 tz6Var = fp8Var.m;
                        float f = fp8Var.n;
                        float f2 = fp8Var.o;
                        int i5 = fp8Var.p;
                        y00 y00Var = fp8Var.q;
                        rh3 rh3Var = fp8Var.s;
                        int i6 = fp8Var.t;
                        boolean z3 = fp8Var.u;
                        boolean z4 = fp8Var.v;
                        int i7 = fp8Var.w;
                        boolean z5 = fp8Var.x;
                        boolean z6 = fp8Var.y;
                        int i8 = fp8Var.z;
                        int i9 = fp8Var.A;
                        tz6 tz6Var2 = fp8Var.B;
                        long j = fp8Var.C;
                        long j2 = fp8Var.D;
                        long j3 = fp8Var.E;
                        ncc nccVar = fp8Var.F;
                        kcc kccVar = fp8Var.G;
                        if (!j2cVar.p() && jjaVar.a.b >= j2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        m7f.p(z);
                        a.s = new fp8(d94Var, i, jjaVar, xo8Var, xo8Var2, i2, jo8Var, i3, z2, sqcVar, j2cVar, i4, tz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(ncc nccVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                e47 a = a();
                if (a != null) {
                    a.t();
                    if (((jp8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(nccVar);
                        a.c.a(true, false);
                        a.d(new hi6(nccVar, (byte) 15));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public qu6(ru6 ru6Var, r94 r94Var) {
        this.c = ru6Var;
        this.b = r94Var;
    }

    private final void I(vo8 vo8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(tz6 tz6Var) {
    }

    private final void T(lm7 lm7Var) {
    }

    private final void U(lm7 lm7Var) {
    }

    private final void W(jo8 jo8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(d94 d94Var) {
    }

    private final void a0(d94 d94Var) {
    }

    private final void b0(d94 d94Var) {
    }

    private final void e0(tz6 tz6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i(y00 y00Var) {
    }

    private final void i0(int i) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(uo8 uo8Var) {
    }

    private final void o0(kcc kccVar) {
    }

    private final void p0(ncc nccVar) {
    }

    private final void q0(sqc sqcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(i73 i73Var) {
    }

    private final void u(ji9 ji9Var) {
    }

    private final void w(ji9 ji9Var) {
    }

    private final void y(vo8 vo8Var) {
    }

    private final void R(int i, lz6 lz6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(j2c j2cVar, int i) {
    }
}

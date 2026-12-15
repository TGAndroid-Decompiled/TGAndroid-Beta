package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class su6 implements yo8 {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public su6(g47 g47Var, lp8 lp8Var) {
        this.b = new WeakReference(g47Var);
        this.c = new WeakReference(lp8Var);
    }

    @Override
    public final void A(int i, zo8 zo8Var, zo8 zo8Var2) {
        mcc mccVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                tu6 tu6Var = (tu6) obj;
                if (i == 1) {
                    long j = tu6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        tu6Var.c(j, zo8Var.f);
                    }
                    if (((r94) this.b).k()) {
                        j2 = zo8Var2.f;
                    }
                    tu6Var.c = j2;
                    bm.r(tu6Var.e);
                    return;
                }
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) obj).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i2 = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j3 = hp8Var.C;
                        long j4 = hp8Var.D;
                        long j5 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar2 = hp8Var.G;
                        try {
                            if (!l2cVar.p()) {
                                mccVar = mccVar2;
                                if (ljaVar.a.b >= l2cVar.o()) {
                                    z = false;
                                    o7f.p(z);
                                    a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j3, j4, j5, pccVar, mccVar);
                                    a.c.a(true, true);
                                    x47 x47Var = (x47) a.h.l.e;
                                    g47 g47Var = x47Var.j;
                                    g47Var.t();
                                    x47Var.q0(g47Var.t);
                                    return;
                                }
                            } else {
                                mccVar = mccVar2;
                            }
                            x47 x47Var2 = (x47) a.h.l.e;
                            g47 g47Var2 = x47Var2.j;
                            g47Var2.t();
                            x47Var2.q0(g47Var2.t);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        o7f.p(z);
                        a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j3, j4, j5, pccVar, mccVar);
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
    public final void B(vz6 vz6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var2 = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        o7f.p(z);
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var2, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(vz6 vz6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    hp8 hp8Var = a.s;
                    d94 d94Var = hp8Var.a;
                    int i = hp8Var.b;
                    lja ljaVar = hp8Var.c;
                    zo8 zo8Var = hp8Var.d;
                    zo8 zo8Var2 = hp8Var.e;
                    int i2 = hp8Var.f;
                    lo8 lo8Var = hp8Var.g;
                    int i3 = hp8Var.h;
                    boolean z2 = hp8Var.i;
                    l2c l2cVar = hp8Var.j;
                    int i4 = hp8Var.k;
                    uqc uqcVar = hp8Var.l;
                    float f = hp8Var.n;
                    float f2 = hp8Var.o;
                    int i5 = hp8Var.p;
                    y00 y00Var = hp8Var.q;
                    i73 i73Var = hp8Var.r;
                    rh3 rh3Var = hp8Var.s;
                    int i6 = hp8Var.t;
                    boolean z3 = hp8Var.u;
                    boolean z4 = hp8Var.v;
                    int i7 = hp8Var.w;
                    boolean z5 = hp8Var.x;
                    boolean z6 = hp8Var.y;
                    int i8 = hp8Var.z;
                    int i9 = hp8Var.A;
                    vz6 vz6Var2 = hp8Var.B;
                    long j = hp8Var.C;
                    long j2 = hp8Var.D;
                    long j3 = hp8Var.E;
                    pcc pccVar = hp8Var.F;
                    mcc mccVar = hp8Var.G;
                    if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    o7f.p(z);
                    a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(vz6Var);
                        return;
                    } catch (RemoteException e) {
                        nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(l2c l2cVar, int i) {
        mcc mccVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    lp8 lp8Var = (lp8) ((WeakReference) this.c).get();
                    if (lp8Var != null) {
                        lja R0 = lp8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            hp8 hp8Var = a.s;
                            d94 d94Var = hp8Var.a;
                            int i2 = hp8Var.b;
                            lja ljaVar = hp8Var.c;
                            int i3 = hp8Var.f;
                            lo8 lo8Var = hp8Var.g;
                            int i4 = hp8Var.h;
                            boolean z2 = hp8Var.i;
                            l2c l2cVar2 = hp8Var.j;
                            int i5 = hp8Var.k;
                            uqc uqcVar = hp8Var.l;
                            vz6 vz6Var = hp8Var.m;
                            float f = hp8Var.n;
                            float f2 = hp8Var.o;
                            int i6 = hp8Var.p;
                            y00 y00Var = hp8Var.q;
                            i73 i73Var = hp8Var.r;
                            rh3 rh3Var = hp8Var.s;
                            int i7 = hp8Var.t;
                            boolean z3 = hp8Var.u;
                            boolean z4 = hp8Var.v;
                            int i8 = hp8Var.w;
                            boolean z5 = hp8Var.x;
                            boolean z6 = hp8Var.y;
                            int i9 = hp8Var.z;
                            int i10 = hp8Var.A;
                            vz6 vz6Var2 = hp8Var.B;
                            long j = hp8Var.C;
                            long j2 = hp8Var.D;
                            long j3 = hp8Var.E;
                            pcc pccVar = hp8Var.F;
                            mcc mccVar2 = hp8Var.G;
                            zo8 zo8Var = hp8Var.e;
                            zo8 zo8Var2 = R0.a;
                            if (!l2cVar2.p()) {
                                mccVar = mccVar2;
                                if (ljaVar.a.b >= l2cVar2.o()) {
                                    z = false;
                                    o7f.p(z);
                                    a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i4, z2, uqcVar, l2cVar2, i5, vz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                                }
                            } else {
                                mccVar = mccVar2;
                            }
                            z = true;
                            o7f.p(z);
                            a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i4, z2, uqcVar, l2cVar2, i5, vz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        }
                        a.s = a.s.c(l2cVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(l2cVar);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        o7f.p(z);
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(li9 li9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(lo8 lo8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        o7f.p(z);
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(wo8 wo8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        a.f(wo8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(nm7 nm7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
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
                tu6 tu6Var = (tu6) obj;
                g76 g76Var = tu6Var.e;
                if (z) {
                    tu6Var.c = r94Var.n();
                } else {
                    long n = r94Var.n();
                    long j = tu6Var.c;
                    if (j != -9223372036854775807L && n > j) {
                        tu6Var.c(j, n);
                    }
                    tu6Var.c = -9223372036854775807L;
                }
                bm.r(g76Var);
                if (!z) {
                    bm.g3(g76Var, 60000L);
                    return;
                }
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) obj).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z3 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z4 = hp8Var.u;
                        boolean z5 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j2 = hp8Var.C;
                        long j3 = hp8Var.D;
                        long j4 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        o7f.p(z2);
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z3, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z4, z5, i7, i8, i9, z, z6, vz6Var2, j2, j3, j4, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final g47 a() {
        return (g47) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(uqc uqcVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    hp8 hp8Var = a.s;
                    d94 d94Var = hp8Var.a;
                    int i = hp8Var.b;
                    lja ljaVar = hp8Var.c;
                    zo8 zo8Var = hp8Var.d;
                    zo8 zo8Var2 = hp8Var.e;
                    int i2 = hp8Var.f;
                    lo8 lo8Var = hp8Var.g;
                    int i3 = hp8Var.h;
                    boolean z2 = hp8Var.i;
                    l2c l2cVar = hp8Var.j;
                    int i4 = hp8Var.k;
                    vz6 vz6Var = hp8Var.m;
                    float f = hp8Var.n;
                    float f2 = hp8Var.o;
                    int i5 = hp8Var.p;
                    y00 y00Var = hp8Var.q;
                    i73 i73Var = hp8Var.r;
                    rh3 rh3Var = hp8Var.s;
                    int i6 = hp8Var.t;
                    boolean z3 = hp8Var.u;
                    boolean z4 = hp8Var.v;
                    int i7 = hp8Var.w;
                    boolean z5 = hp8Var.x;
                    boolean z6 = hp8Var.y;
                    int i8 = hp8Var.z;
                    int i9 = hp8Var.A;
                    vz6 vz6Var2 = hp8Var.B;
                    long j = hp8Var.C;
                    long j2 = hp8Var.D;
                    long j3 = hp8Var.E;
                    pcc pccVar = hp8Var.F;
                    mcc mccVar = hp8Var.G;
                    if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    o7f.p(z);
                    a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        a.s = hp8Var.b(hp8Var.w, i, hp8Var.v);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(xo8 xo8Var) {
        byte b = this.a;
    }

    @Override
    public final void e(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i2 = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i3 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i4 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i5 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        o7f.p(z);
                        a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i4, z2, uqcVar, l2cVar, i5, vz6Var, f, f2, y00Var, i, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i2 = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i3 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        o7f.p(z);
                        a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        o7f.p(z);
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            g47Var.t.H().getClass();
                            ((n37) x47Var.p.b).a.setPlaybackToLocal(y00Var.b());
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(mcc mccVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(mccVar);
                        a.c.a(true, true);
                        a.d(new ji6(mccVar, (byte) 17));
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z3 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z4 = hp8Var.u;
                        boolean z5 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z6 = hp8Var.x;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        o7f.p(z2);
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z3, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z4, z5, i7, i8, i9, z6, z, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    y37 y37Var = a.g.b;
                    bv5 L = y37Var.L();
                    for (int i = 0; i < L.size(); i++) {
                        d37 d37Var = (d37) L.get(i);
                        y37Var.y0();
                        kv2 kv2Var = (kv2) ((pt) y37Var.c).get(d37Var);
                        a.c(d37Var, new ji6((byte) 16));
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        a.s = hp8Var.b(i, hp8Var.z, z);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    hp8 hp8Var = a.s;
                    d94 d94Var = hp8Var.a;
                    int i = hp8Var.b;
                    lja ljaVar = hp8Var.c;
                    zo8 zo8Var = hp8Var.d;
                    zo8 zo8Var2 = hp8Var.e;
                    int i2 = hp8Var.f;
                    lo8 lo8Var = hp8Var.g;
                    int i3 = hp8Var.h;
                    boolean z2 = hp8Var.i;
                    l2c l2cVar = hp8Var.j;
                    int i4 = hp8Var.k;
                    uqc uqcVar = hp8Var.l;
                    vz6 vz6Var = hp8Var.m;
                    float f2 = hp8Var.n;
                    int i5 = hp8Var.p;
                    y00 y00Var = hp8Var.q;
                    i73 i73Var = hp8Var.r;
                    rh3 rh3Var = hp8Var.s;
                    int i6 = hp8Var.t;
                    boolean z3 = hp8Var.u;
                    boolean z4 = hp8Var.v;
                    int i7 = hp8Var.w;
                    boolean z5 = hp8Var.x;
                    boolean z6 = hp8Var.y;
                    int i8 = hp8Var.z;
                    int i9 = hp8Var.A;
                    vz6 vz6Var2 = hp8Var.B;
                    long j = hp8Var.C;
                    long j2 = hp8Var.D;
                    long j3 = hp8Var.E;
                    pcc pccVar = hp8Var.F;
                    mcc mccVar = hp8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    o7f.p(z);
                    a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, nz6 nz6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        o7f.p(z);
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(nz6Var);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    lp8 lp8Var = (lp8) ((WeakReference) this.c).get();
                    if (lp8Var != null) {
                        hp8 hp8Var = a.s;
                        d94 U = lp8Var.U();
                        int i2 = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i3 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i4 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i5 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i6 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i7 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i8 = hp8Var.w;
                        boolean z5 = hp8Var.y;
                        int i9 = hp8Var.z;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        o7f.p(z);
                        a.s = new hp8(U, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i4, z2, uqcVar, l2cVar, i5, vz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i, z6, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            j80 j80Var = a.h.l;
                            lp8Var.U();
                            x47 x47Var = (x47) j80Var.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        o7f.p(z2);
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        if (!l2cVar.p() && ljaVar.a.b >= l2cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        o7f.p(z);
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(pcc pccVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(pccVar);
                        a.c.a(true, false);
                        a.d(new ji6(pccVar, (byte) 15));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public su6(tu6 tu6Var, r94 r94Var) {
        this.c = tu6Var;
        this.b = r94Var;
    }

    private final void I(xo8 xo8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(vz6 vz6Var) {
    }

    private final void T(nm7 nm7Var) {
    }

    private final void U(nm7 nm7Var) {
    }

    private final void W(lo8 lo8Var) {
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

    private final void e0(vz6 vz6Var) {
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

    private final void n(wo8 wo8Var) {
    }

    private final void o0(mcc mccVar) {
    }

    private final void p0(pcc pccVar) {
    }

    private final void q0(uqc uqcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(i73 i73Var) {
    }

    private final void u(li9 li9Var) {
    }

    private final void w(li9 li9Var) {
    }

    private final void y(xo8 xo8Var) {
    }

    private final void R(int i, nz6 nz6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(l2c l2cVar, int i) {
    }
}

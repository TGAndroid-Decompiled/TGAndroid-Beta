package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class or6 implements nk8 {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public or6(b17 b17Var, al8 al8Var) {
        this.b = new WeakReference(b17Var);
        this.c = new WeakReference(al8Var);
    }

    @Override
    public final void A(int i, ok8 ok8Var, ok8 ok8Var2) {
        c7c c7cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                pr6 pr6Var = (pr6) obj;
                if (i == 1) {
                    long j = pr6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        pr6Var.c(j, ok8Var.f);
                    }
                    if (((y74) this.b).g()) {
                        j2 = ok8Var2.f;
                    }
                    pr6Var.c = j2;
                    gl.r(pr6Var.e);
                    return;
                }
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) obj).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i2 = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ak8 ak8Var = wk8Var.g;
                        int i3 = wk8Var.h;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j3 = wk8Var.C;
                        long j4 = wk8Var.D;
                        long j5 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar2 = wk8Var.G;
                        try {
                            if (!zwbVar.p()) {
                                c7cVar = c7cVar2;
                                if (xeaVar.a.b >= zwbVar.o()) {
                                    z = false;
                                    u1f.p(z);
                                    h.s = new wk8(k74Var, i2, xeaVar, ok8Var, ok8Var2, i, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j3, j4, j5, f7cVar, c7cVar);
                                    h.c.a(true, true);
                                    t17 t17Var = (t17) h.h.l.e;
                                    b17 b17Var = t17Var.j;
                                    b17Var.t();
                                    t17Var.q0(b17Var.t);
                                    return;
                                }
                            } else {
                                c7cVar = c7cVar2;
                            }
                            t17 t17Var2 = (t17) h.h.l.e;
                            b17 b17Var2 = t17Var2.j;
                            b17Var2.t();
                            t17Var2.q0(b17Var2.t);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        u1f.p(z);
                        h.s = new wk8(k74Var, i2, xeaVar, ok8Var, ok8Var2, i, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j3, j4, j5, f7cVar, c7cVar);
                        h.c.a(true, true);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final void B(qw6 qw6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i2 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i3 = wk8Var.h;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var2 = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u1f.p(z);
                        h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var2, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(qw6 qw6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    wk8 wk8Var = h.s;
                    k74 k74Var = wk8Var.a;
                    int i = wk8Var.b;
                    xea xeaVar = wk8Var.c;
                    ok8 ok8Var = wk8Var.d;
                    ok8 ok8Var2 = wk8Var.e;
                    int i2 = wk8Var.f;
                    ak8 ak8Var = wk8Var.g;
                    int i3 = wk8Var.h;
                    boolean z2 = wk8Var.i;
                    zwb zwbVar = wk8Var.j;
                    int i4 = wk8Var.k;
                    hlc hlcVar = wk8Var.l;
                    float f = wk8Var.n;
                    float f2 = wk8Var.o;
                    int i5 = wk8Var.p;
                    a00 a00Var = wk8Var.q;
                    t53 t53Var = wk8Var.r;
                    cg3 cg3Var = wk8Var.s;
                    int i6 = wk8Var.t;
                    boolean z3 = wk8Var.u;
                    boolean z4 = wk8Var.v;
                    int i7 = wk8Var.w;
                    boolean z5 = wk8Var.x;
                    boolean z6 = wk8Var.y;
                    int i8 = wk8Var.z;
                    int i9 = wk8Var.A;
                    qw6 qw6Var2 = wk8Var.B;
                    long j = wk8Var.C;
                    long j2 = wk8Var.D;
                    long j3 = wk8Var.E;
                    f7c f7cVar = wk8Var.F;
                    c7c c7cVar = wk8Var.G;
                    if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u1f.p(z);
                    h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.q(qw6Var);
                        return;
                    } catch (RemoteException e) {
                        xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(zwb zwbVar, int i) {
        c7c c7cVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    al8 al8Var = (al8) ((WeakReference) this.c).get();
                    if (al8Var != null) {
                        xea R0 = al8Var.R0();
                        if (i == 0 && h.s.j.p()) {
                            wk8 wk8Var = h.s;
                            k74 k74Var = wk8Var.a;
                            int i2 = wk8Var.b;
                            xea xeaVar = wk8Var.c;
                            int i3 = wk8Var.f;
                            ak8 ak8Var = wk8Var.g;
                            int i4 = wk8Var.h;
                            boolean z2 = wk8Var.i;
                            zwb zwbVar2 = wk8Var.j;
                            int i5 = wk8Var.k;
                            hlc hlcVar = wk8Var.l;
                            qw6 qw6Var = wk8Var.m;
                            float f = wk8Var.n;
                            float f2 = wk8Var.o;
                            int i6 = wk8Var.p;
                            a00 a00Var = wk8Var.q;
                            t53 t53Var = wk8Var.r;
                            cg3 cg3Var = wk8Var.s;
                            int i7 = wk8Var.t;
                            boolean z3 = wk8Var.u;
                            boolean z4 = wk8Var.v;
                            int i8 = wk8Var.w;
                            boolean z5 = wk8Var.x;
                            boolean z6 = wk8Var.y;
                            int i9 = wk8Var.z;
                            int i10 = wk8Var.A;
                            qw6 qw6Var2 = wk8Var.B;
                            long j = wk8Var.C;
                            long j2 = wk8Var.D;
                            long j3 = wk8Var.E;
                            f7c f7cVar = wk8Var.F;
                            c7c c7cVar2 = wk8Var.G;
                            ok8 ok8Var = wk8Var.e;
                            ok8 ok8Var2 = R0.a;
                            if (!zwbVar2.p()) {
                                c7cVar = c7cVar2;
                                if (xeaVar.a.b >= zwbVar2.o()) {
                                    z = false;
                                    u1f.p(z);
                                    h.s = new wk8(k74Var, i2, xeaVar, ok8Var, ok8Var2, i3, ak8Var, i4, z2, hlcVar, zwbVar2, i5, qw6Var, f, f2, a00Var, i6, t53Var, cg3Var, i7, z3, z4, i8, i9, i10, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                                }
                            } else {
                                c7cVar = c7cVar2;
                            }
                            z = true;
                            u1f.p(z);
                            h.s = new wk8(k74Var, i2, xeaVar, ok8Var, ok8Var2, i3, ak8Var, i4, z2, hlcVar, zwbVar2, i5, qw6Var, f, f2, a00Var, i6, t53Var, cg3Var, i7, z3, z4, i8, i9, i10, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        }
                        h.s = h.s.c(zwbVar, R0, i);
                        h.c.a(false, true);
                        try {
                            h.h.l.t(zwbVar);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(k74 k74Var) {
        byte b = this.a;
    }

    @Override
    public final void F(k74 k74Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        int i = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i2 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i3 = wk8Var.h;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u1f.p(z);
                        h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(zd9 zd9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(ak8 ak8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i2 = wk8Var.f;
                        int i3 = wk8Var.h;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u1f.p(z);
                        h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(lk8 lk8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        h.f(lk8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(fj7 fj7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        h.d(new xl0(i, i2, (byte) 3));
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
                y74 y74Var = (y74) this.b;
                pr6 pr6Var = (pr6) obj;
                f96 f96Var = pr6Var.e;
                if (z) {
                    pr6Var.c = y74Var.k();
                } else {
                    long k = y74Var.k();
                    long j = pr6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        pr6Var.c(j, k);
                    }
                    pr6Var.c = -9223372036854775807L;
                }
                gl.r(f96Var);
                if (!z) {
                    gl.e3(f96Var, 60000L);
                    return;
                }
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) obj).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i2 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i3 = wk8Var.h;
                        boolean z3 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z4 = wk8Var.u;
                        boolean z5 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j2 = wk8Var.C;
                        long j3 = wk8Var.D;
                        long j4 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        u1f.p(z2);
                        h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z3, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z4, z5, i7, i8, i9, z, z6, qw6Var2, j2, j3, j4, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        h.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(hlc hlcVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    wk8 wk8Var = h.s;
                    k74 k74Var = wk8Var.a;
                    int i = wk8Var.b;
                    xea xeaVar = wk8Var.c;
                    ok8 ok8Var = wk8Var.d;
                    ok8 ok8Var2 = wk8Var.e;
                    int i2 = wk8Var.f;
                    ak8 ak8Var = wk8Var.g;
                    int i3 = wk8Var.h;
                    boolean z2 = wk8Var.i;
                    zwb zwbVar = wk8Var.j;
                    int i4 = wk8Var.k;
                    qw6 qw6Var = wk8Var.m;
                    float f = wk8Var.n;
                    float f2 = wk8Var.o;
                    int i5 = wk8Var.p;
                    a00 a00Var = wk8Var.q;
                    t53 t53Var = wk8Var.r;
                    cg3 cg3Var = wk8Var.s;
                    int i6 = wk8Var.t;
                    boolean z3 = wk8Var.u;
                    boolean z4 = wk8Var.v;
                    int i7 = wk8Var.w;
                    boolean z5 = wk8Var.x;
                    boolean z6 = wk8Var.y;
                    int i8 = wk8Var.z;
                    int i9 = wk8Var.A;
                    qw6 qw6Var2 = wk8Var.B;
                    long j = wk8Var.C;
                    long j2 = wk8Var.D;
                    long j3 = wk8Var.E;
                    f7c f7cVar = wk8Var.F;
                    c7c c7cVar = wk8Var.G;
                    if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u1f.p(z);
                    h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        h.s = wk8Var.b(wk8Var.w, i, wk8Var.v);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(mk8 mk8Var) {
        byte b = this.a;
    }

    @Override
    public final void d(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void e(int i) {
        byte b = this.a;
    }

    @Override
    public final void f(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i2 = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i3 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i4 = wk8Var.h;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i5 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u1f.p(z);
                        h.s = new wk8(k74Var, i2, xeaVar, ok8Var, ok8Var2, i3, ak8Var, i4, z2, hlcVar, zwbVar, i5, qw6Var, f, f2, a00Var, i, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i2 = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i3 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u1f.p(z);
                        h.s = new wk8(k74Var, i2, xeaVar, ok8Var, ok8Var2, i3, ak8Var, i, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public final b17 h() {
        return (b17) ((WeakReference) this.b).get();
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(a00 a00Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i2 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i3 = wk8Var.h;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u1f.p(z);
                        h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            b17Var.t.H().getClass();
                            ((j07) t17Var.p.b).a.setPlaybackToLocal(a00Var.b());
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(c7c c7cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.d(c7cVar);
                        h.c.a(true, true);
                        h.d(new te6(c7cVar, (byte) 16));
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
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i2 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i3 = wk8Var.h;
                        boolean z3 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z4 = wk8Var.u;
                        boolean z5 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z6 = wk8Var.x;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        u1f.p(z2);
                        h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z3, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z4, z5, i7, i8, i9, z6, z, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        h.r();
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
                b17 h = h();
                if (h != null) {
                    h.t();
                    u07 u07Var = h.g.b;
                    or5 N = u07Var.N();
                    for (int i = 0; i < N.size(); i++) {
                        a07 a07Var = (a07) N.get(i);
                        u07Var.F0();
                        xt2 xt2Var = (xt2) ((os) u07Var.c).get(a07Var);
                        h.c(a07Var, new te6((byte) 15));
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
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        h.s = wk8Var.b(i, wk8Var.z, z);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                b17 h = h();
                if (h != null) {
                    h.t();
                    wk8 wk8Var = h.s;
                    k74 k74Var = wk8Var.a;
                    int i = wk8Var.b;
                    xea xeaVar = wk8Var.c;
                    ok8 ok8Var = wk8Var.d;
                    ok8 ok8Var2 = wk8Var.e;
                    int i2 = wk8Var.f;
                    ak8 ak8Var = wk8Var.g;
                    int i3 = wk8Var.h;
                    boolean z2 = wk8Var.i;
                    zwb zwbVar = wk8Var.j;
                    int i4 = wk8Var.k;
                    hlc hlcVar = wk8Var.l;
                    qw6 qw6Var = wk8Var.m;
                    float f2 = wk8Var.n;
                    int i5 = wk8Var.p;
                    a00 a00Var = wk8Var.q;
                    t53 t53Var = wk8Var.r;
                    cg3 cg3Var = wk8Var.s;
                    int i6 = wk8Var.t;
                    boolean z3 = wk8Var.u;
                    boolean z4 = wk8Var.v;
                    int i7 = wk8Var.w;
                    boolean z5 = wk8Var.x;
                    boolean z6 = wk8Var.y;
                    int i8 = wk8Var.z;
                    int i9 = wk8Var.A;
                    qw6 qw6Var2 = wk8Var.B;
                    long j = wk8Var.C;
                    long j2 = wk8Var.D;
                    long j3 = wk8Var.E;
                    f7c f7cVar = wk8Var.F;
                    c7c c7cVar = wk8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u1f.p(z);
                    h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, iw6 iw6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i2 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i3 = wk8Var.h;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u1f.p(z);
                        h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.o(iw6Var);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                b17 h = h();
                if (h != null) {
                    h.t();
                    al8 al8Var = (al8) ((WeakReference) this.c).get();
                    if (al8Var != null) {
                        wk8 wk8Var = h.s;
                        k74 U = al8Var.U();
                        int i2 = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i3 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i4 = wk8Var.h;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i5 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i6 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i7 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i8 = wk8Var.w;
                        boolean z5 = wk8Var.y;
                        int i9 = wk8Var.z;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u1f.p(z);
                        h.s = new wk8(U, i2, xeaVar, ok8Var, ok8Var2, i3, ak8Var, i4, z2, hlcVar, zwbVar, i5, qw6Var, f, f2, a00Var, i6, t53Var, cg3Var, i7, z3, z4, i8, i9, i, z6, z5, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            k70 k70Var = h.h.l;
                            al8Var.U();
                            t17 t17Var = (t17) k70Var.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i2 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i3 = wk8Var.h;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        t53 t53Var = wk8Var.r;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        u1f.p(z2);
                        h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(t53 t53Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        wk8 wk8Var = h.s;
                        k74 k74Var = wk8Var.a;
                        int i = wk8Var.b;
                        xea xeaVar = wk8Var.c;
                        ok8 ok8Var = wk8Var.d;
                        ok8 ok8Var2 = wk8Var.e;
                        int i2 = wk8Var.f;
                        ak8 ak8Var = wk8Var.g;
                        int i3 = wk8Var.h;
                        boolean z2 = wk8Var.i;
                        zwb zwbVar = wk8Var.j;
                        int i4 = wk8Var.k;
                        hlc hlcVar = wk8Var.l;
                        qw6 qw6Var = wk8Var.m;
                        float f = wk8Var.n;
                        float f2 = wk8Var.o;
                        int i5 = wk8Var.p;
                        a00 a00Var = wk8Var.q;
                        cg3 cg3Var = wk8Var.s;
                        int i6 = wk8Var.t;
                        boolean z3 = wk8Var.u;
                        boolean z4 = wk8Var.v;
                        int i7 = wk8Var.w;
                        boolean z5 = wk8Var.x;
                        boolean z6 = wk8Var.y;
                        int i8 = wk8Var.z;
                        int i9 = wk8Var.A;
                        qw6 qw6Var2 = wk8Var.B;
                        long j = wk8Var.C;
                        long j2 = wk8Var.D;
                        long j3 = wk8Var.E;
                        f7c f7cVar = wk8Var.F;
                        c7c c7cVar = wk8Var.G;
                        if (!zwbVar.p() && xeaVar.a.b >= zwbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u1f.p(z);
                        h.s = new wk8(k74Var, i, xeaVar, ok8Var, ok8Var2, i2, ak8Var, i3, z2, hlcVar, zwbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j, j2, j3, f7cVar, c7cVar);
                        h.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(f7c f7cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((al8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.a(f7cVar);
                        h.c.a(true, false);
                        h.d(new te6(f7cVar, (byte) 14));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public or6(pr6 pr6Var, y74 y74Var) {
        this.c = pr6Var;
        this.b = y74Var;
    }

    private final void I(mk8 mk8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(qw6 qw6Var) {
    }

    private final void T(fj7 fj7Var) {
    }

    private final void U(fj7 fj7Var) {
    }

    private final void W(ak8 ak8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(k74 k74Var) {
    }

    private final void a0(k74 k74Var) {
    }

    private final void b0(k74 k74Var) {
    }

    private final void e0(qw6 qw6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i0(int i) {
    }

    private final void j(a00 a00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(lk8 lk8Var) {
    }

    private final void o0(c7c c7cVar) {
    }

    private final void p0(f7c f7cVar) {
    }

    private final void q0(hlc hlcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(t53 t53Var) {
    }

    private final void u(zd9 zd9Var) {
    }

    private final void w(zd9 zd9Var) {
    }

    private final void y(mk8 mk8Var) {
    }

    private final void R(int i, iw6 iw6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(zwb zwbVar, int i) {
    }
}

package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class pr6 implements pk8 {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public pr6(c17 c17Var, cl8 cl8Var) {
        this.b = new WeakReference(c17Var);
        this.c = new WeakReference(cl8Var);
    }

    @Override
    public final void A(int i, qk8 qk8Var, qk8 qk8Var2) {
        f7c f7cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                qr6 qr6Var = (qr6) obj;
                if (i == 1) {
                    long j = qr6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        qr6Var.c(j, qk8Var.f);
                    }
                    if (((z74) this.b).g()) {
                        j2 = qk8Var2.f;
                    }
                    qr6Var.c = j2;
                    gl.r(qr6Var.e);
                    return;
                }
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) obj).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i2 = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        ck8 ck8Var = yk8Var.g;
                        int i3 = yk8Var.h;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j3 = yk8Var.C;
                        long j4 = yk8Var.D;
                        long j5 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar2 = yk8Var.G;
                        try {
                            if (!cxbVar.p()) {
                                f7cVar = f7cVar2;
                                if (afaVar.a.b >= cxbVar.o()) {
                                    z = false;
                                    x1f.p(z);
                                    h.s = new yk8(l74Var, i2, afaVar, qk8Var, qk8Var2, i, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j3, j4, j5, i7cVar, f7cVar);
                                    h.c.a(true, true);
                                    u17 u17Var = (u17) h.h.l.e;
                                    c17 c17Var = u17Var.j;
                                    c17Var.t();
                                    u17Var.q0(c17Var.t);
                                    return;
                                }
                            } else {
                                f7cVar = f7cVar2;
                            }
                            u17 u17Var2 = (u17) h.h.l.e;
                            c17 c17Var2 = u17Var2.j;
                            c17Var2.t();
                            u17Var2.q0(c17Var2.t);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        x1f.p(z);
                        h.s = new yk8(l74Var, i2, afaVar, qk8Var, qk8Var2, i, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j3, j4, j5, i7cVar, f7cVar);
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
    public final void B(rw6 rw6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i2 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i3 = yk8Var.h;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var2 = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        x1f.p(z);
                        h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var2, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(rw6 rw6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    yk8 yk8Var = h.s;
                    l74 l74Var = yk8Var.a;
                    int i = yk8Var.b;
                    afa afaVar = yk8Var.c;
                    qk8 qk8Var = yk8Var.d;
                    qk8 qk8Var2 = yk8Var.e;
                    int i2 = yk8Var.f;
                    ck8 ck8Var = yk8Var.g;
                    int i3 = yk8Var.h;
                    boolean z2 = yk8Var.i;
                    cxb cxbVar = yk8Var.j;
                    int i4 = yk8Var.k;
                    klc klcVar = yk8Var.l;
                    float f = yk8Var.n;
                    float f2 = yk8Var.o;
                    int i5 = yk8Var.p;
                    a00 a00Var = yk8Var.q;
                    t53 t53Var = yk8Var.r;
                    cg3 cg3Var = yk8Var.s;
                    int i6 = yk8Var.t;
                    boolean z3 = yk8Var.u;
                    boolean z4 = yk8Var.v;
                    int i7 = yk8Var.w;
                    boolean z5 = yk8Var.x;
                    boolean z6 = yk8Var.y;
                    int i8 = yk8Var.z;
                    int i9 = yk8Var.A;
                    rw6 rw6Var2 = yk8Var.B;
                    long j = yk8Var.C;
                    long j2 = yk8Var.D;
                    long j3 = yk8Var.E;
                    i7c i7cVar = yk8Var.F;
                    f7c f7cVar = yk8Var.G;
                    if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    x1f.p(z);
                    h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.q(rw6Var);
                        return;
                    } catch (RemoteException e) {
                        ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(cxb cxbVar, int i) {
        f7c f7cVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    cl8 cl8Var = (cl8) ((WeakReference) this.c).get();
                    if (cl8Var != null) {
                        afa R0 = cl8Var.R0();
                        if (i == 0 && h.s.j.p()) {
                            yk8 yk8Var = h.s;
                            l74 l74Var = yk8Var.a;
                            int i2 = yk8Var.b;
                            afa afaVar = yk8Var.c;
                            int i3 = yk8Var.f;
                            ck8 ck8Var = yk8Var.g;
                            int i4 = yk8Var.h;
                            boolean z2 = yk8Var.i;
                            cxb cxbVar2 = yk8Var.j;
                            int i5 = yk8Var.k;
                            klc klcVar = yk8Var.l;
                            rw6 rw6Var = yk8Var.m;
                            float f = yk8Var.n;
                            float f2 = yk8Var.o;
                            int i6 = yk8Var.p;
                            a00 a00Var = yk8Var.q;
                            t53 t53Var = yk8Var.r;
                            cg3 cg3Var = yk8Var.s;
                            int i7 = yk8Var.t;
                            boolean z3 = yk8Var.u;
                            boolean z4 = yk8Var.v;
                            int i8 = yk8Var.w;
                            boolean z5 = yk8Var.x;
                            boolean z6 = yk8Var.y;
                            int i9 = yk8Var.z;
                            int i10 = yk8Var.A;
                            rw6 rw6Var2 = yk8Var.B;
                            long j = yk8Var.C;
                            long j2 = yk8Var.D;
                            long j3 = yk8Var.E;
                            i7c i7cVar = yk8Var.F;
                            f7c f7cVar2 = yk8Var.G;
                            qk8 qk8Var = yk8Var.e;
                            qk8 qk8Var2 = R0.a;
                            if (!cxbVar2.p()) {
                                f7cVar = f7cVar2;
                                if (afaVar.a.b >= cxbVar2.o()) {
                                    z = false;
                                    x1f.p(z);
                                    h.s = new yk8(l74Var, i2, afaVar, qk8Var, qk8Var2, i3, ck8Var, i4, z2, klcVar, cxbVar2, i5, rw6Var, f, f2, a00Var, i6, t53Var, cg3Var, i7, z3, z4, i8, i9, i10, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                                }
                            } else {
                                f7cVar = f7cVar2;
                            }
                            z = true;
                            x1f.p(z);
                            h.s = new yk8(l74Var, i2, afaVar, qk8Var, qk8Var2, i3, ck8Var, i4, z2, klcVar, cxbVar2, i5, rw6Var, f, f2, a00Var, i6, t53Var, cg3Var, i7, z3, z4, i8, i9, i10, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        }
                        h.s = h.s.c(cxbVar, R0, i);
                        h.c.a(false, true);
                        try {
                            h.h.l.t(cxbVar);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(l74 l74Var) {
        byte b = this.a;
    }

    @Override
    public final void F(l74 l74Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        int i = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i2 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i3 = yk8Var.h;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        x1f.p(z);
                        h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            u17 u17Var = (u17) h.h.l.e;
                            c17 c17Var = u17Var.j;
                            c17Var.t();
                            u17Var.q0(c17Var.t);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(ce9 ce9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(ck8 ck8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i2 = yk8Var.f;
                        int i3 = yk8Var.h;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        x1f.p(z);
                        h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            u17 u17Var = (u17) h.h.l.e;
                            c17 c17Var = u17Var.j;
                            c17Var.t();
                            u17Var.q0(c17Var.t);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(nk8 nk8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        h.f(nk8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(gj7 gj7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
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
                z74 z74Var = (z74) this.b;
                qr6 qr6Var = (qr6) obj;
                ac6 ac6Var = qr6Var.e;
                if (z) {
                    qr6Var.c = z74Var.k();
                } else {
                    long k = z74Var.k();
                    long j = qr6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        qr6Var.c(j, k);
                    }
                    qr6Var.c = -9223372036854775807L;
                }
                gl.r(ac6Var);
                if (!z) {
                    gl.e3(ac6Var, 60000L);
                    return;
                }
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) obj).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i2 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i3 = yk8Var.h;
                        boolean z3 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z4 = yk8Var.u;
                        boolean z5 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j2 = yk8Var.C;
                        long j3 = yk8Var.D;
                        long j4 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        x1f.p(z2);
                        h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z3, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z4, z5, i7, i8, i9, z, z6, rw6Var2, j2, j3, j4, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            u17 u17Var = (u17) h.h.l.e;
                            c17 c17Var = u17Var.j;
                            c17Var.t();
                            u17Var.q0(c17Var.t);
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void a(klc klcVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    yk8 yk8Var = h.s;
                    l74 l74Var = yk8Var.a;
                    int i = yk8Var.b;
                    afa afaVar = yk8Var.c;
                    qk8 qk8Var = yk8Var.d;
                    qk8 qk8Var2 = yk8Var.e;
                    int i2 = yk8Var.f;
                    ck8 ck8Var = yk8Var.g;
                    int i3 = yk8Var.h;
                    boolean z2 = yk8Var.i;
                    cxb cxbVar = yk8Var.j;
                    int i4 = yk8Var.k;
                    rw6 rw6Var = yk8Var.m;
                    float f = yk8Var.n;
                    float f2 = yk8Var.o;
                    int i5 = yk8Var.p;
                    a00 a00Var = yk8Var.q;
                    t53 t53Var = yk8Var.r;
                    cg3 cg3Var = yk8Var.s;
                    int i6 = yk8Var.t;
                    boolean z3 = yk8Var.u;
                    boolean z4 = yk8Var.v;
                    int i7 = yk8Var.w;
                    boolean z5 = yk8Var.x;
                    boolean z6 = yk8Var.y;
                    int i8 = yk8Var.z;
                    int i9 = yk8Var.A;
                    rw6 rw6Var2 = yk8Var.B;
                    long j = yk8Var.C;
                    long j2 = yk8Var.D;
                    long j3 = yk8Var.E;
                    i7c i7cVar = yk8Var.F;
                    f7c f7cVar = yk8Var.G;
                    if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    x1f.p(z);
                    h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        ald.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        h.s = yk8Var.b(yk8Var.w, i, yk8Var.v);
                        h.c.a(true, true);
                        try {
                            u17 u17Var = (u17) h.h.l.e;
                            c17 c17Var = u17Var.j;
                            c17Var.t();
                            u17Var.q0(c17Var.t);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(ok8 ok8Var) {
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i2 = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i3 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i4 = yk8Var.h;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i5 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        x1f.p(z);
                        h.s = new yk8(l74Var, i2, afaVar, qk8Var, qk8Var2, i3, ck8Var, i4, z2, klcVar, cxbVar, i5, rw6Var, f, f2, a00Var, i, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i2 = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i3 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        x1f.p(z);
                        h.s = new yk8(l74Var, i2, afaVar, qk8Var, qk8Var2, i3, ck8Var, i, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public final c17 h() {
        return (c17) ((WeakReference) this.b).get();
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i2 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i3 = yk8Var.h;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        x1f.p(z);
                        h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            u17 u17Var = (u17) h.h.l.e;
                            c17 c17Var = u17Var.j;
                            c17Var.t();
                            c17Var.t.H().getClass();
                            ((k07) u17Var.p.b).a.setPlaybackToLocal(a00Var.b());
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(f7c f7cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.d(f7cVar);
                        h.c.a(true, true);
                        h.d(new ue6(f7cVar, (byte) 16));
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i2 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i3 = yk8Var.h;
                        boolean z3 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z4 = yk8Var.u;
                        boolean z5 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z6 = yk8Var.x;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        x1f.p(z2);
                        h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z3, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z4, z5, i7, i8, i9, z6, z, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    v07 v07Var = h.g.b;
                    pr5 N = v07Var.N();
                    for (int i = 0; i < N.size(); i++) {
                        b07 b07Var = (b07) N.get(i);
                        v07Var.F0();
                        xt2 xt2Var = (xt2) ((os) v07Var.c).get(b07Var);
                        h.c(b07Var, new ue6((byte) 15));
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        h.s = yk8Var.b(i, yk8Var.z, z);
                        h.c.a(true, true);
                        try {
                            u17 u17Var = (u17) h.h.l.e;
                            c17 c17Var = u17Var.j;
                            c17Var.t();
                            u17Var.q0(c17Var.t);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    yk8 yk8Var = h.s;
                    l74 l74Var = yk8Var.a;
                    int i = yk8Var.b;
                    afa afaVar = yk8Var.c;
                    qk8 qk8Var = yk8Var.d;
                    qk8 qk8Var2 = yk8Var.e;
                    int i2 = yk8Var.f;
                    ck8 ck8Var = yk8Var.g;
                    int i3 = yk8Var.h;
                    boolean z2 = yk8Var.i;
                    cxb cxbVar = yk8Var.j;
                    int i4 = yk8Var.k;
                    klc klcVar = yk8Var.l;
                    rw6 rw6Var = yk8Var.m;
                    float f2 = yk8Var.n;
                    int i5 = yk8Var.p;
                    a00 a00Var = yk8Var.q;
                    t53 t53Var = yk8Var.r;
                    cg3 cg3Var = yk8Var.s;
                    int i6 = yk8Var.t;
                    boolean z3 = yk8Var.u;
                    boolean z4 = yk8Var.v;
                    int i7 = yk8Var.w;
                    boolean z5 = yk8Var.x;
                    boolean z6 = yk8Var.y;
                    int i8 = yk8Var.z;
                    int i9 = yk8Var.A;
                    rw6 rw6Var2 = yk8Var.B;
                    long j = yk8Var.C;
                    long j2 = yk8Var.D;
                    long j3 = yk8Var.E;
                    i7c i7cVar = yk8Var.F;
                    f7c f7cVar = yk8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    x1f.p(z);
                    h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, jw6 jw6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i2 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i3 = yk8Var.h;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        x1f.p(z);
                        h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.o(jw6Var);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    cl8 cl8Var = (cl8) ((WeakReference) this.c).get();
                    if (cl8Var != null) {
                        yk8 yk8Var = h.s;
                        l74 U = cl8Var.U();
                        int i2 = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i3 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i4 = yk8Var.h;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i5 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i6 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i7 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i8 = yk8Var.w;
                        boolean z5 = yk8Var.y;
                        int i9 = yk8Var.z;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        x1f.p(z);
                        h.s = new yk8(U, i2, afaVar, qk8Var, qk8Var2, i3, ck8Var, i4, z2, klcVar, cxbVar, i5, rw6Var, f, f2, a00Var, i6, t53Var, cg3Var, i7, z3, z4, i8, i9, i, z6, z5, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            k70 k70Var = h.h.l;
                            cl8Var.U();
                            u17 u17Var = (u17) k70Var.e;
                            c17 c17Var = u17Var.j;
                            c17Var.t();
                            u17Var.q0(c17Var.t);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i2 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i3 = yk8Var.h;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        t53 t53Var = yk8Var.r;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        x1f.p(z2);
                        h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            ald.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        yk8 yk8Var = h.s;
                        l74 l74Var = yk8Var.a;
                        int i = yk8Var.b;
                        afa afaVar = yk8Var.c;
                        qk8 qk8Var = yk8Var.d;
                        qk8 qk8Var2 = yk8Var.e;
                        int i2 = yk8Var.f;
                        ck8 ck8Var = yk8Var.g;
                        int i3 = yk8Var.h;
                        boolean z2 = yk8Var.i;
                        cxb cxbVar = yk8Var.j;
                        int i4 = yk8Var.k;
                        klc klcVar = yk8Var.l;
                        rw6 rw6Var = yk8Var.m;
                        float f = yk8Var.n;
                        float f2 = yk8Var.o;
                        int i5 = yk8Var.p;
                        a00 a00Var = yk8Var.q;
                        cg3 cg3Var = yk8Var.s;
                        int i6 = yk8Var.t;
                        boolean z3 = yk8Var.u;
                        boolean z4 = yk8Var.v;
                        int i7 = yk8Var.w;
                        boolean z5 = yk8Var.x;
                        boolean z6 = yk8Var.y;
                        int i8 = yk8Var.z;
                        int i9 = yk8Var.A;
                        rw6 rw6Var2 = yk8Var.B;
                        long j = yk8Var.C;
                        long j2 = yk8Var.D;
                        long j3 = yk8Var.E;
                        i7c i7cVar = yk8Var.F;
                        f7c f7cVar = yk8Var.G;
                        if (!cxbVar.p() && afaVar.a.b >= cxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        x1f.p(z);
                        h.s = new yk8(l74Var, i, afaVar, qk8Var, qk8Var2, i2, ck8Var, i3, z2, klcVar, cxbVar, i4, rw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
                        h.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(i7c i7cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                c17 h = h();
                if (h != null) {
                    h.t();
                    if (((cl8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.a(i7cVar);
                        h.c.a(true, false);
                        h.d(new ue6(i7cVar, (byte) 14));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public pr6(qr6 qr6Var, z74 z74Var) {
        this.c = qr6Var;
        this.b = z74Var;
    }

    private final void I(ok8 ok8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(rw6 rw6Var) {
    }

    private final void T(gj7 gj7Var) {
    }

    private final void U(gj7 gj7Var) {
    }

    private final void W(ck8 ck8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(l74 l74Var) {
    }

    private final void a0(l74 l74Var) {
    }

    private final void b0(l74 l74Var) {
    }

    private final void e0(rw6 rw6Var) {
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

    private final void n(nk8 nk8Var) {
    }

    private final void o0(f7c f7cVar) {
    }

    private final void p0(i7c i7cVar) {
    }

    private final void q0(klc klcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(t53 t53Var) {
    }

    private final void u(ce9 ce9Var) {
    }

    private final void w(ce9 ce9Var) {
    }

    private final void y(ok8 ok8Var) {
    }

    private final void R(int i, jw6 jw6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(cxb cxbVar, int i) {
    }
}

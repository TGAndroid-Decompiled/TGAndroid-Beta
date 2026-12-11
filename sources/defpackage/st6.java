package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class st6 implements sn8 {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public st6(e37 e37Var, fo8 fo8Var) {
        this.b = new WeakReference(e37Var);
        this.c = new WeakReference(fo8Var);
    }

    @Override
    public final void A(int i, tn8 tn8Var, tn8 tn8Var2) {
        iac iacVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                tt6 tt6Var = (tt6) obj;
                if (i == 1) {
                    long j = tt6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        tt6Var.c(j, tn8Var.f);
                    }
                    if (((a94) this.b).f()) {
                        j2 = tn8Var2.f;
                    }
                    tt6Var.c = j2;
                    am.r(tt6Var.e);
                    return;
                }
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) obj).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i2 = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        fn8 fn8Var = bo8Var.g;
                        int i3 = bo8Var.h;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j3 = bo8Var.C;
                        long j4 = bo8Var.D;
                        long j5 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar2 = bo8Var.G;
                        try {
                            if (!j0cVar.p()) {
                                iacVar = iacVar2;
                                if (vhaVar.a.b >= j0cVar.o()) {
                                    z = false;
                                    g5f.p(z);
                                    a.s = new bo8(m84Var, i2, vhaVar, tn8Var, tn8Var2, i, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j3, j4, j5, lacVar, iacVar);
                                    a.c.a(true, true);
                                    w37 w37Var = (w37) a.h.l.e;
                                    e37 e37Var = w37Var.j;
                                    e37Var.t();
                                    w37Var.q0(e37Var.t);
                                    return;
                                }
                            } else {
                                iacVar = iacVar2;
                            }
                            w37 w37Var2 = (w37) a.h.l.e;
                            e37 e37Var2 = w37Var2.j;
                            e37Var2.t();
                            w37Var2.q0(e37Var2.t);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        g5f.p(z);
                        a.s = new bo8(m84Var, i2, vhaVar, tn8Var, tn8Var2, i, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j3, j4, j5, lacVar, iacVar);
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
    public final void B(uy6 uy6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i2 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i3 = bo8Var.h;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var2 = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        g5f.p(z);
                        a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var2, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(uy6 uy6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    bo8 bo8Var = a.s;
                    m84 m84Var = bo8Var.a;
                    int i = bo8Var.b;
                    vha vhaVar = bo8Var.c;
                    tn8 tn8Var = bo8Var.d;
                    tn8 tn8Var2 = bo8Var.e;
                    int i2 = bo8Var.f;
                    fn8 fn8Var = bo8Var.g;
                    int i3 = bo8Var.h;
                    boolean z2 = bo8Var.i;
                    j0c j0cVar = bo8Var.j;
                    int i4 = bo8Var.k;
                    poc pocVar = bo8Var.l;
                    float f = bo8Var.n;
                    float f2 = bo8Var.o;
                    int i5 = bo8Var.p;
                    x00 x00Var = bo8Var.q;
                    u63 u63Var = bo8Var.r;
                    fh3 fh3Var = bo8Var.s;
                    int i6 = bo8Var.t;
                    boolean z3 = bo8Var.u;
                    boolean z4 = bo8Var.v;
                    int i7 = bo8Var.w;
                    boolean z5 = bo8Var.x;
                    boolean z6 = bo8Var.y;
                    int i8 = bo8Var.z;
                    int i9 = bo8Var.A;
                    uy6 uy6Var2 = bo8Var.B;
                    long j = bo8Var.C;
                    long j2 = bo8Var.D;
                    long j3 = bo8Var.E;
                    lac lacVar = bo8Var.F;
                    iac iacVar = bo8Var.G;
                    if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    g5f.p(z);
                    a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(uy6Var);
                        return;
                    } catch (RemoteException e) {
                        hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(j0c j0cVar, int i) {
        iac iacVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    fo8 fo8Var = (fo8) ((WeakReference) this.c).get();
                    if (fo8Var != null) {
                        vha R0 = fo8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            bo8 bo8Var = a.s;
                            m84 m84Var = bo8Var.a;
                            int i2 = bo8Var.b;
                            vha vhaVar = bo8Var.c;
                            int i3 = bo8Var.f;
                            fn8 fn8Var = bo8Var.g;
                            int i4 = bo8Var.h;
                            boolean z2 = bo8Var.i;
                            j0c j0cVar2 = bo8Var.j;
                            int i5 = bo8Var.k;
                            poc pocVar = bo8Var.l;
                            uy6 uy6Var = bo8Var.m;
                            float f = bo8Var.n;
                            float f2 = bo8Var.o;
                            int i6 = bo8Var.p;
                            x00 x00Var = bo8Var.q;
                            u63 u63Var = bo8Var.r;
                            fh3 fh3Var = bo8Var.s;
                            int i7 = bo8Var.t;
                            boolean z3 = bo8Var.u;
                            boolean z4 = bo8Var.v;
                            int i8 = bo8Var.w;
                            boolean z5 = bo8Var.x;
                            boolean z6 = bo8Var.y;
                            int i9 = bo8Var.z;
                            int i10 = bo8Var.A;
                            uy6 uy6Var2 = bo8Var.B;
                            long j = bo8Var.C;
                            long j2 = bo8Var.D;
                            long j3 = bo8Var.E;
                            lac lacVar = bo8Var.F;
                            iac iacVar2 = bo8Var.G;
                            tn8 tn8Var = bo8Var.e;
                            tn8 tn8Var2 = R0.a;
                            if (!j0cVar2.p()) {
                                iacVar = iacVar2;
                                if (vhaVar.a.b >= j0cVar2.o()) {
                                    z = false;
                                    g5f.p(z);
                                    a.s = new bo8(m84Var, i2, vhaVar, tn8Var, tn8Var2, i3, fn8Var, i4, z2, pocVar, j0cVar2, i5, uy6Var, f, f2, x00Var, i6, u63Var, fh3Var, i7, z3, z4, i8, i9, i10, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                                }
                            } else {
                                iacVar = iacVar2;
                            }
                            z = true;
                            g5f.p(z);
                            a.s = new bo8(m84Var, i2, vhaVar, tn8Var, tn8Var2, i3, fn8Var, i4, z2, pocVar, j0cVar2, i5, uy6Var, f, f2, x00Var, i6, u63Var, fh3Var, i7, z3, z4, i8, i9, i10, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                        }
                        a.s = a.s.c(j0cVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(j0cVar);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(m84 m84Var) {
        byte b = this.a;
    }

    @Override
    public final void F(m84 m84Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        int i = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i2 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i3 = bo8Var.h;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        g5f.p(z);
                        a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            w37 w37Var = (w37) a.h.l.e;
                            e37 e37Var = w37Var.j;
                            e37Var.t();
                            w37Var.q0(e37Var.t);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(dh9 dh9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(fn8 fn8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i2 = bo8Var.f;
                        int i3 = bo8Var.h;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        g5f.p(z);
                        a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            w37 w37Var = (w37) a.h.l.e;
                            e37 e37Var = w37Var.j;
                            e37Var.t();
                            w37Var.q0(e37Var.t);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(qn8 qn8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        a.f(qn8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(kl7 kl7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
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
                a94 a94Var = (a94) this.b;
                tt6 tt6Var = (tt6) obj;
                s76 s76Var = tt6Var.e;
                if (z) {
                    tt6Var.c = a94Var.k();
                } else {
                    long k = a94Var.k();
                    long j = tt6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        tt6Var.c(j, k);
                    }
                    tt6Var.c = -9223372036854775807L;
                }
                am.r(s76Var);
                if (!z) {
                    am.g3(s76Var, 60000L);
                    return;
                }
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) obj).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i2 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i3 = bo8Var.h;
                        boolean z3 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z4 = bo8Var.u;
                        boolean z5 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j2 = bo8Var.C;
                        long j3 = bo8Var.D;
                        long j4 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        g5f.p(z2);
                        a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z3, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z4, z5, i7, i8, i9, z, z6, uy6Var2, j2, j3, j4, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            w37 w37Var = (w37) a.h.l.e;
                            e37 e37Var = w37Var.j;
                            e37Var.t();
                            w37Var.q0(e37Var.t);
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final e37 a() {
        return (e37) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(poc pocVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    bo8 bo8Var = a.s;
                    m84 m84Var = bo8Var.a;
                    int i = bo8Var.b;
                    vha vhaVar = bo8Var.c;
                    tn8 tn8Var = bo8Var.d;
                    tn8 tn8Var2 = bo8Var.e;
                    int i2 = bo8Var.f;
                    fn8 fn8Var = bo8Var.g;
                    int i3 = bo8Var.h;
                    boolean z2 = bo8Var.i;
                    j0c j0cVar = bo8Var.j;
                    int i4 = bo8Var.k;
                    uy6 uy6Var = bo8Var.m;
                    float f = bo8Var.n;
                    float f2 = bo8Var.o;
                    int i5 = bo8Var.p;
                    x00 x00Var = bo8Var.q;
                    u63 u63Var = bo8Var.r;
                    fh3 fh3Var = bo8Var.s;
                    int i6 = bo8Var.t;
                    boolean z3 = bo8Var.u;
                    boolean z4 = bo8Var.v;
                    int i7 = bo8Var.w;
                    boolean z5 = bo8Var.x;
                    boolean z6 = bo8Var.y;
                    int i8 = bo8Var.z;
                    int i9 = bo8Var.A;
                    uy6 uy6Var2 = bo8Var.B;
                    long j = bo8Var.C;
                    long j2 = bo8Var.D;
                    long j3 = bo8Var.E;
                    lac lacVar = bo8Var.F;
                    iac iacVar = bo8Var.G;
                    if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    g5f.p(z);
                    a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        hod.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        a.s = bo8Var.b(bo8Var.w, i, bo8Var.v);
                        a.c.a(true, true);
                        try {
                            w37 w37Var = (w37) a.h.l.e;
                            e37 e37Var = w37Var.j;
                            e37Var.t();
                            w37Var.q0(e37Var.t);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i2 = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i3 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i4 = bo8Var.h;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i5 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        g5f.p(z);
                        a.s = new bo8(m84Var, i2, vhaVar, tn8Var, tn8Var2, i3, fn8Var, i4, z2, pocVar, j0cVar, i5, uy6Var, f, f2, x00Var, i, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(rn8 rn8Var) {
        byte b = this.a;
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
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i2 = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i3 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        g5f.p(z);
                        a.s = new bo8(m84Var, i2, vhaVar, tn8Var, tn8Var2, i3, fn8Var, i, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void l(x00 x00Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i2 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i3 = bo8Var.h;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        g5f.p(z);
                        a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            w37 w37Var = (w37) a.h.l.e;
                            e37 e37Var = w37Var.j;
                            e37Var.t();
                            e37Var.t.H().getClass();
                            ((m27) w37Var.p.b).a.setPlaybackToLocal(x00Var.b());
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(iac iacVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(iacVar);
                        a.c.a(true, true);
                        a.d(new ih6(iacVar, (byte) 16));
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
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i2 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i3 = bo8Var.h;
                        boolean z3 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z4 = bo8Var.u;
                        boolean z5 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z6 = bo8Var.x;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        g5f.p(z2);
                        a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z3, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z4, z5, i7, i8, i9, z6, z, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e37 a = a();
                if (a != null) {
                    a.t();
                    x27 x27Var = a.g.b;
                    bu5 M = x27Var.M();
                    for (int i = 0; i < M.size(); i++) {
                        d27 d27Var = (d27) M.get(i);
                        x27Var.F0();
                        yu2 yu2Var = (yu2) ((ot) x27Var.c).get(d27Var);
                        a.c(d27Var, new ih6((byte) 15));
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
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        a.s = bo8Var.b(i, bo8Var.z, z);
                        a.c.a(true, true);
                        try {
                            w37 w37Var = (w37) a.h.l.e;
                            e37 e37Var = w37Var.j;
                            e37Var.t();
                            w37Var.q0(e37Var.t);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e37 a = a();
                if (a != null) {
                    a.t();
                    bo8 bo8Var = a.s;
                    m84 m84Var = bo8Var.a;
                    int i = bo8Var.b;
                    vha vhaVar = bo8Var.c;
                    tn8 tn8Var = bo8Var.d;
                    tn8 tn8Var2 = bo8Var.e;
                    int i2 = bo8Var.f;
                    fn8 fn8Var = bo8Var.g;
                    int i3 = bo8Var.h;
                    boolean z2 = bo8Var.i;
                    j0c j0cVar = bo8Var.j;
                    int i4 = bo8Var.k;
                    poc pocVar = bo8Var.l;
                    uy6 uy6Var = bo8Var.m;
                    float f2 = bo8Var.n;
                    int i5 = bo8Var.p;
                    x00 x00Var = bo8Var.q;
                    u63 u63Var = bo8Var.r;
                    fh3 fh3Var = bo8Var.s;
                    int i6 = bo8Var.t;
                    boolean z3 = bo8Var.u;
                    boolean z4 = bo8Var.v;
                    int i7 = bo8Var.w;
                    boolean z5 = bo8Var.x;
                    boolean z6 = bo8Var.y;
                    int i8 = bo8Var.z;
                    int i9 = bo8Var.A;
                    uy6 uy6Var2 = bo8Var.B;
                    long j = bo8Var.C;
                    long j2 = bo8Var.D;
                    long j3 = bo8Var.E;
                    lac lacVar = bo8Var.F;
                    iac iacVar = bo8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    g5f.p(z);
                    a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, my6 my6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i2 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i3 = bo8Var.h;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        g5f.p(z);
                        a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(my6Var);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e37 a = a();
                if (a != null) {
                    a.t();
                    fo8 fo8Var = (fo8) ((WeakReference) this.c).get();
                    if (fo8Var != null) {
                        bo8 bo8Var = a.s;
                        m84 U = fo8Var.U();
                        int i2 = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i3 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i4 = bo8Var.h;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i5 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i6 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i7 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i8 = bo8Var.w;
                        boolean z5 = bo8Var.y;
                        int i9 = bo8Var.z;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        g5f.p(z);
                        a.s = new bo8(U, i2, vhaVar, tn8Var, tn8Var2, i3, fn8Var, i4, z2, pocVar, j0cVar, i5, uy6Var, f, f2, x00Var, i6, u63Var, fh3Var, i7, z3, z4, i8, i9, i, z6, z5, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            i80 i80Var = a.h.l;
                            fo8Var.U();
                            w37 w37Var = (w37) i80Var.e;
                            e37 e37Var = w37Var.j;
                            e37Var.t();
                            w37Var.q0(e37Var.t);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i2 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i3 = bo8Var.h;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        u63 u63Var = bo8Var.r;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        g5f.p(z2);
                        a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(u63 u63Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        bo8 bo8Var = a.s;
                        m84 m84Var = bo8Var.a;
                        int i = bo8Var.b;
                        vha vhaVar = bo8Var.c;
                        tn8 tn8Var = bo8Var.d;
                        tn8 tn8Var2 = bo8Var.e;
                        int i2 = bo8Var.f;
                        fn8 fn8Var = bo8Var.g;
                        int i3 = bo8Var.h;
                        boolean z2 = bo8Var.i;
                        j0c j0cVar = bo8Var.j;
                        int i4 = bo8Var.k;
                        poc pocVar = bo8Var.l;
                        uy6 uy6Var = bo8Var.m;
                        float f = bo8Var.n;
                        float f2 = bo8Var.o;
                        int i5 = bo8Var.p;
                        x00 x00Var = bo8Var.q;
                        fh3 fh3Var = bo8Var.s;
                        int i6 = bo8Var.t;
                        boolean z3 = bo8Var.u;
                        boolean z4 = bo8Var.v;
                        int i7 = bo8Var.w;
                        boolean z5 = bo8Var.x;
                        boolean z6 = bo8Var.y;
                        int i8 = bo8Var.z;
                        int i9 = bo8Var.A;
                        uy6 uy6Var2 = bo8Var.B;
                        long j = bo8Var.C;
                        long j2 = bo8Var.D;
                        long j3 = bo8Var.E;
                        lac lacVar = bo8Var.F;
                        iac iacVar = bo8Var.G;
                        if (!j0cVar.p() && vhaVar.a.b >= j0cVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        g5f.p(z);
                        a.s = new bo8(m84Var, i, vhaVar, tn8Var, tn8Var2, i2, fn8Var, i3, z2, pocVar, j0cVar, i4, uy6Var, f, f2, x00Var, i5, u63Var, fh3Var, i6, z3, z4, i7, i8, i9, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(lac lacVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                e37 a = a();
                if (a != null) {
                    a.t();
                    if (((fo8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(lacVar);
                        a.c.a(true, false);
                        a.d(new ih6(lacVar, (byte) 14));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public st6(tt6 tt6Var, a94 a94Var) {
        this.c = tt6Var;
        this.b = a94Var;
    }

    private final void I(rn8 rn8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(uy6 uy6Var) {
    }

    private final void T(kl7 kl7Var) {
    }

    private final void U(kl7 kl7Var) {
    }

    private final void W(fn8 fn8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(m84 m84Var) {
    }

    private final void a0(m84 m84Var) {
    }

    private final void b0(m84 m84Var) {
    }

    private final void e0(uy6 uy6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i0(int i) {
    }

    private final void j(x00 x00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(qn8 qn8Var) {
    }

    private final void o0(iac iacVar) {
    }

    private final void p0(lac lacVar) {
    }

    private final void q0(poc pocVar) {
    }

    private final void r0(float f) {
    }

    private final void s(u63 u63Var) {
    }

    private final void u(dh9 dh9Var) {
    }

    private final void w(dh9 dh9Var) {
    }

    private final void y(rn8 rn8Var) {
    }

    private final void R(int i, my6 my6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(j0c j0cVar, int i) {
    }
}

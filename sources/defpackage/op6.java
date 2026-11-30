package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class op6 implements di8 {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public op6(cz6 cz6Var, qi8 qi8Var) {
        this.b = new WeakReference(cz6Var);
        this.c = new WeakReference(qi8Var);
    }

    @Override
    public final void A(int i, ei8 ei8Var, ei8 ei8Var2) {
        t4c t4cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                pp6 pp6Var = (pp6) obj;
                if (i == 1) {
                    long j = pp6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        pp6Var.c(j, ei8Var.f);
                    }
                    if (((b74) this.b).i()) {
                        j2 = ei8Var2.f;
                    }
                    pp6Var.c = j2;
                    gl.r(pp6Var.e);
                    return;
                }
                return;
            default:
                cz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((qi8) ((WeakReference) obj).get()) != null) {
                        mi8 mi8Var = i2.s;
                        n64 n64Var = mi8Var.a;
                        int i3 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        qh8 qh8Var = mi8Var.g;
                        int i4 = mi8Var.h;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j3 = mi8Var.C;
                        long j4 = mi8Var.D;
                        long j5 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar2 = mi8Var.G;
                        try {
                            if (!qubVar.p()) {
                                t4cVar = t4cVar2;
                                if (qcaVar.a.b >= qubVar.o()) {
                                    z = false;
                                    yye.p(z);
                                    i2.s = new mi8(n64Var, i3, qcaVar, ei8Var, ei8Var2, i, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j3, j4, j5, w4cVar, t4cVar);
                                    i2.c.a(true, true);
                                    uz6 uz6Var = (uz6) i2.h.l.e;
                                    cz6 cz6Var = uz6Var.j;
                                    cz6Var.t();
                                    uz6Var.q0(cz6Var.t);
                                    return;
                                }
                            } else {
                                t4cVar = t4cVar2;
                            }
                            uz6 uz6Var2 = (uz6) i2.h.l.e;
                            cz6 cz6Var2 = uz6Var2.j;
                            cz6Var2.t();
                            uz6Var2.q0(cz6Var2.t);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        yye.p(z);
                        i2.s = new mi8(n64Var, i3, qcaVar, ei8Var, ei8Var2, i, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j3, j4, j5, w4cVar, t4cVar);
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
    public final void B(ru6 ru6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i.s;
                        n64 n64Var = mi8Var.a;
                        int i2 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i3 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i4 = mi8Var.h;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var2 = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        yye.p(z);
                        i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var2, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var, j, j2, j3, w4cVar, t4cVar);
                        i.c.a(true, true);
                        try {
                            i.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(ru6 ru6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    mi8 mi8Var = i.s;
                    n64 n64Var = mi8Var.a;
                    int i2 = mi8Var.b;
                    qca qcaVar = mi8Var.c;
                    ei8 ei8Var = mi8Var.d;
                    ei8 ei8Var2 = mi8Var.e;
                    int i3 = mi8Var.f;
                    qh8 qh8Var = mi8Var.g;
                    int i4 = mi8Var.h;
                    boolean z2 = mi8Var.i;
                    qub qubVar = mi8Var.j;
                    int i5 = mi8Var.k;
                    xic xicVar = mi8Var.l;
                    float f = mi8Var.n;
                    float f2 = mi8Var.o;
                    int i6 = mi8Var.p;
                    nz nzVar = mi8Var.q;
                    w43 w43Var = mi8Var.r;
                    gf3 gf3Var = mi8Var.s;
                    int i7 = mi8Var.t;
                    boolean z3 = mi8Var.u;
                    boolean z4 = mi8Var.v;
                    int i8 = mi8Var.w;
                    boolean z5 = mi8Var.x;
                    boolean z6 = mi8Var.y;
                    int i9 = mi8Var.z;
                    int i10 = mi8Var.A;
                    ru6 ru6Var2 = mi8Var.B;
                    long j = mi8Var.C;
                    long j2 = mi8Var.D;
                    long j3 = mi8Var.E;
                    w4c w4cVar = mi8Var.F;
                    t4c t4cVar = mi8Var.G;
                    if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    yye.p(z);
                    i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                    i.c.a(true, true);
                    try {
                        i.h.l.q(ru6Var);
                        return;
                    } catch (RemoteException e) {
                        bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(qub qubVar, int i) {
        t4c t4cVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    qi8 qi8Var = (qi8) ((WeakReference) this.c).get();
                    if (qi8Var != null) {
                        qca R0 = qi8Var.R0();
                        if (i == 0 && i2.s.j.p()) {
                            mi8 mi8Var = i2.s;
                            n64 n64Var = mi8Var.a;
                            int i3 = mi8Var.b;
                            qca qcaVar = mi8Var.c;
                            int i4 = mi8Var.f;
                            qh8 qh8Var = mi8Var.g;
                            int i5 = mi8Var.h;
                            boolean z2 = mi8Var.i;
                            qub qubVar2 = mi8Var.j;
                            int i6 = mi8Var.k;
                            xic xicVar = mi8Var.l;
                            ru6 ru6Var = mi8Var.m;
                            float f = mi8Var.n;
                            float f2 = mi8Var.o;
                            int i7 = mi8Var.p;
                            nz nzVar = mi8Var.q;
                            w43 w43Var = mi8Var.r;
                            gf3 gf3Var = mi8Var.s;
                            int i8 = mi8Var.t;
                            boolean z3 = mi8Var.u;
                            boolean z4 = mi8Var.v;
                            int i9 = mi8Var.w;
                            boolean z5 = mi8Var.x;
                            boolean z6 = mi8Var.y;
                            int i10 = mi8Var.z;
                            int i11 = mi8Var.A;
                            ru6 ru6Var2 = mi8Var.B;
                            long j = mi8Var.C;
                            long j2 = mi8Var.D;
                            long j3 = mi8Var.E;
                            w4c w4cVar = mi8Var.F;
                            t4c t4cVar2 = mi8Var.G;
                            ei8 ei8Var = mi8Var.e;
                            ei8 ei8Var2 = R0.a;
                            if (!qubVar2.p()) {
                                t4cVar = t4cVar2;
                                if (qcaVar.a.b >= qubVar2.o()) {
                                    z = false;
                                    yye.p(z);
                                    i2.s = new mi8(n64Var, i3, qcaVar, ei8Var, ei8Var2, i4, qh8Var, i5, z2, xicVar, qubVar2, i6, ru6Var, f, f2, nzVar, i7, w43Var, gf3Var, i8, z3, z4, i9, i10, i11, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                                }
                            } else {
                                t4cVar = t4cVar2;
                            }
                            z = true;
                            yye.p(z);
                            i2.s = new mi8(n64Var, i3, qcaVar, ei8Var, ei8Var2, i4, qh8Var, i5, z2, xicVar, qubVar2, i6, ru6Var, f, f2, nzVar, i7, w43Var, gf3Var, i8, z3, z4, i9, i10, i11, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        }
                        i2.s = i2.s.c(qubVar, R0, i);
                        i2.c.a(false, true);
                        try {
                            i2.h.l.t(qubVar);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(n64 n64Var) {
        byte b = this.a;
    }

    @Override
    public final void F(n64 n64Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i.s;
                        int i2 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i3 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i4 = mi8Var.h;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        yye.p(z);
                        i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i.c.a(true, true);
                        try {
                            uz6 uz6Var = (uz6) i.h.l.e;
                            cz6 cz6Var = uz6Var.j;
                            cz6Var.t();
                            uz6Var.q0(cz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(rb9 rb9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(qh8 qh8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i.s;
                        n64 n64Var = mi8Var.a;
                        int i2 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i3 = mi8Var.f;
                        int i4 = mi8Var.h;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        yye.p(z);
                        i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i.c.a(true, true);
                        try {
                            uz6 uz6Var = (uz6) i.h.l.e;
                            cz6 cz6Var = uz6Var.j;
                            cz6Var.t();
                            uz6Var.q0(cz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(bi8 bi8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        i.f(bi8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(ch7 ch7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i3 = i();
                if (i3 != null) {
                    i3.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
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
                b74 b74Var = (b74) this.b;
                pp6 pp6Var = (pp6) obj;
                gb6 gb6Var = pp6Var.e;
                if (z) {
                    pp6Var.c = b74Var.k();
                } else {
                    long k = b74Var.k();
                    long j = pp6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        pp6Var.c(j, k);
                    }
                    pp6Var.c = -9223372036854775807L;
                }
                gl.r(gb6Var);
                if (!z) {
                    gl.e3(gb6Var, 60000L);
                    return;
                }
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) obj).get()) != null) {
                        mi8 mi8Var = i.s;
                        n64 n64Var = mi8Var.a;
                        int i2 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i3 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i4 = mi8Var.h;
                        boolean z3 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z4 = mi8Var.u;
                        boolean z5 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j2 = mi8Var.C;
                        long j3 = mi8Var.D;
                        long j4 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        yye.p(z2);
                        i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z3, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z4, z5, i8, i9, i10, z, z6, ru6Var2, j2, j3, j4, w4cVar, t4cVar);
                        i.c.a(true, true);
                        try {
                            uz6 uz6Var = (uz6) i.h.l.e;
                            cz6 cz6Var = uz6Var.j;
                            cz6Var.t();
                            uz6Var.q0(cz6Var.t);
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void a(xic xicVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    mi8 mi8Var = i.s;
                    n64 n64Var = mi8Var.a;
                    int i2 = mi8Var.b;
                    qca qcaVar = mi8Var.c;
                    ei8 ei8Var = mi8Var.d;
                    ei8 ei8Var2 = mi8Var.e;
                    int i3 = mi8Var.f;
                    qh8 qh8Var = mi8Var.g;
                    int i4 = mi8Var.h;
                    boolean z2 = mi8Var.i;
                    qub qubVar = mi8Var.j;
                    int i5 = mi8Var.k;
                    ru6 ru6Var = mi8Var.m;
                    float f = mi8Var.n;
                    float f2 = mi8Var.o;
                    int i6 = mi8Var.p;
                    nz nzVar = mi8Var.q;
                    w43 w43Var = mi8Var.r;
                    gf3 gf3Var = mi8Var.s;
                    int i7 = mi8Var.t;
                    boolean z3 = mi8Var.u;
                    boolean z4 = mi8Var.v;
                    int i8 = mi8Var.w;
                    boolean z5 = mi8Var.x;
                    boolean z6 = mi8Var.y;
                    int i9 = mi8Var.z;
                    int i10 = mi8Var.A;
                    ru6 ru6Var2 = mi8Var.B;
                    long j = mi8Var.C;
                    long j2 = mi8Var.D;
                    long j3 = mi8Var.E;
                    w4c w4cVar = mi8Var.F;
                    t4c t4cVar = mi8Var.G;
                    if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    yye.p(z);
                    i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                    i.c.a(true, true);
                    try {
                        i.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        bid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                cz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i2.s;
                        i2.s = mi8Var.b(mi8Var.w, i, mi8Var.v);
                        i2.c.a(true, true);
                        try {
                            uz6 uz6Var = (uz6) i2.h.l.e;
                            cz6 cz6Var = uz6Var.j;
                            cz6Var.t();
                            uz6Var.q0(cz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(ci8 ci8Var) {
        byte b = this.a;
    }

    @Override
    public final void d(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i2.s;
                        n64 n64Var = mi8Var.a;
                        int i3 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i4 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i5 = mi8Var.h;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i6 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        yye.p(z);
                        i2.s = new mi8(n64Var, i3, qcaVar, ei8Var, ei8Var2, i4, qh8Var, i5, z2, xicVar, qubVar, i6, ru6Var, f, f2, nzVar, i, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i2.c.a(true, true);
                        try {
                            i2.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                cz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i2.s;
                        n64 n64Var = mi8Var.a;
                        int i3 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i4 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        yye.p(z);
                        i2.s = new mi8(n64Var, i3, qcaVar, ei8Var, ei8Var2, i4, qh8Var, i, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i2.c.a(true, true);
                        try {
                            i2.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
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

    public final cz6 i() {
        return (cz6) ((WeakReference) this.b).get();
    }

    @Override
    public final void l(nz nzVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i.s;
                        n64 n64Var = mi8Var.a;
                        int i2 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i3 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i4 = mi8Var.h;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        yye.p(z);
                        i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i.c.a(true, true);
                        try {
                            uz6 uz6Var = (uz6) i.h.l.e;
                            cz6 cz6Var = uz6Var.j;
                            cz6Var.t();
                            cz6Var.t.H().getClass();
                            ((ky6) uz6Var.p.b).a.setPlaybackToLocal(nzVar.b());
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(t4c t4cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        i.s = i.s.d(t4cVar);
                        i.c.a(true, true);
                        i.d(new wr6(t4cVar, (byte) 6));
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
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i.s;
                        n64 n64Var = mi8Var.a;
                        int i2 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i3 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i4 = mi8Var.h;
                        boolean z3 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z4 = mi8Var.u;
                        boolean z5 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z6 = mi8Var.x;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        yye.p(z2);
                        i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z3, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z4, z5, i8, i9, i10, z6, z, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i.c.a(true, true);
                        try {
                            i.h.l.getClass();
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                cz6 i = i();
                if (i != null) {
                    i.t();
                    vy6 vy6Var = i.g.b;
                    op5 L = vy6Var.L();
                    for (int i2 = 0; i2 < L.size(); i2++) {
                        by6 by6Var = (by6) L.get(i2);
                        vy6Var.D0();
                        dt2 dt2Var = (dt2) ((ps) vy6Var.c).get(by6Var);
                        i.c(by6Var, new wr6((byte) 5));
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
                cz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i2.s;
                        i2.s = mi8Var.b(i, mi8Var.z, z);
                        i2.c.a(true, true);
                        try {
                            uz6 uz6Var = (uz6) i2.h.l.e;
                            cz6 cz6Var = uz6Var.j;
                            cz6Var.t();
                            uz6Var.q0(cz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                cz6 i = i();
                if (i != null) {
                    i.t();
                    mi8 mi8Var = i.s;
                    n64 n64Var = mi8Var.a;
                    int i2 = mi8Var.b;
                    qca qcaVar = mi8Var.c;
                    ei8 ei8Var = mi8Var.d;
                    ei8 ei8Var2 = mi8Var.e;
                    int i3 = mi8Var.f;
                    qh8 qh8Var = mi8Var.g;
                    int i4 = mi8Var.h;
                    boolean z2 = mi8Var.i;
                    qub qubVar = mi8Var.j;
                    int i5 = mi8Var.k;
                    xic xicVar = mi8Var.l;
                    ru6 ru6Var = mi8Var.m;
                    float f2 = mi8Var.n;
                    int i6 = mi8Var.p;
                    nz nzVar = mi8Var.q;
                    w43 w43Var = mi8Var.r;
                    gf3 gf3Var = mi8Var.s;
                    int i7 = mi8Var.t;
                    boolean z3 = mi8Var.u;
                    boolean z4 = mi8Var.v;
                    int i8 = mi8Var.w;
                    boolean z5 = mi8Var.x;
                    boolean z6 = mi8Var.y;
                    int i9 = mi8Var.z;
                    int i10 = mi8Var.A;
                    ru6 ru6Var2 = mi8Var.B;
                    long j = mi8Var.C;
                    long j2 = mi8Var.D;
                    long j3 = mi8Var.E;
                    w4c w4cVar = mi8Var.F;
                    t4c t4cVar = mi8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    yye.p(z);
                    i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                    i.c.a(true, true);
                    try {
                        i.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, ju6 ju6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i2.s;
                        n64 n64Var = mi8Var.a;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i3 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i4 = mi8Var.h;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        yye.p(z);
                        i2.s = new mi8(n64Var, i, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i2.c.a(true, true);
                        try {
                            i2.h.l.o(ju6Var);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                cz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    qi8 qi8Var = (qi8) ((WeakReference) this.c).get();
                    if (qi8Var != null) {
                        mi8 mi8Var = i2.s;
                        n64 U = qi8Var.U();
                        int i3 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i4 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i5 = mi8Var.h;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i6 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i7 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i8 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i9 = mi8Var.w;
                        boolean z5 = mi8Var.y;
                        int i10 = mi8Var.z;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i10 == 0) {
                            z6 = true;
                        }
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        yye.p(z);
                        i2.s = new mi8(U, i3, qcaVar, ei8Var, ei8Var2, i4, qh8Var, i5, z2, xicVar, qubVar, i6, ru6Var, f, f2, nzVar, i7, w43Var, gf3Var, i8, z3, z4, i9, i10, i, z6, z5, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i2.c.a(true, true);
                        try {
                            a70 a70Var = i2.h.l;
                            qi8Var.U();
                            uz6 uz6Var = (uz6) a70Var.e;
                            cz6 cz6Var = uz6Var.j;
                            cz6Var.t();
                            uz6Var.q0(cz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i.s;
                        n64 n64Var = mi8Var.a;
                        int i2 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i3 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i4 = mi8Var.h;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        w43 w43Var = mi8Var.r;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        yye.p(z2);
                        i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i.c.a(true, true);
                        try {
                            i.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(w43 w43Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        mi8 mi8Var = i.s;
                        n64 n64Var = mi8Var.a;
                        int i2 = mi8Var.b;
                        qca qcaVar = mi8Var.c;
                        ei8 ei8Var = mi8Var.d;
                        ei8 ei8Var2 = mi8Var.e;
                        int i3 = mi8Var.f;
                        qh8 qh8Var = mi8Var.g;
                        int i4 = mi8Var.h;
                        boolean z2 = mi8Var.i;
                        qub qubVar = mi8Var.j;
                        int i5 = mi8Var.k;
                        xic xicVar = mi8Var.l;
                        ru6 ru6Var = mi8Var.m;
                        float f = mi8Var.n;
                        float f2 = mi8Var.o;
                        int i6 = mi8Var.p;
                        nz nzVar = mi8Var.q;
                        gf3 gf3Var = mi8Var.s;
                        int i7 = mi8Var.t;
                        boolean z3 = mi8Var.u;
                        boolean z4 = mi8Var.v;
                        int i8 = mi8Var.w;
                        boolean z5 = mi8Var.x;
                        boolean z6 = mi8Var.y;
                        int i9 = mi8Var.z;
                        int i10 = mi8Var.A;
                        ru6 ru6Var2 = mi8Var.B;
                        long j = mi8Var.C;
                        long j2 = mi8Var.D;
                        long j3 = mi8Var.E;
                        w4c w4cVar = mi8Var.F;
                        t4c t4cVar = mi8Var.G;
                        if (!qubVar.p() && qcaVar.a.b >= qubVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        yye.p(z);
                        i.s = new mi8(n64Var, i2, qcaVar, ei8Var, ei8Var2, i3, qh8Var, i4, z2, xicVar, qubVar, i5, ru6Var, f, f2, nzVar, i6, w43Var, gf3Var, i7, z3, z4, i8, i9, i10, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
                        i.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(w4c w4cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                cz6 i = i();
                if (i != null) {
                    i.t();
                    if (((qi8) ((WeakReference) this.c).get()) != null) {
                        i.s = i.s.a(w4cVar);
                        i.c.a(true, false);
                        i.d(new wr6(w4cVar, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public op6(pp6 pp6Var, b74 b74Var) {
        this.c = pp6Var;
        this.b = b74Var;
    }

    private final void I(ci8 ci8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(ru6 ru6Var) {
    }

    private final void T(ch7 ch7Var) {
    }

    private final void U(ch7 ch7Var) {
    }

    private final void W(qh8 qh8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(n64 n64Var) {
    }

    private final void a0(n64 n64Var) {
    }

    private final void b0(n64 n64Var) {
    }

    private final void e0(ru6 ru6Var) {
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

    private final void n(bi8 bi8Var) {
    }

    private final void o0(t4c t4cVar) {
    }

    private final void p0(w4c w4cVar) {
    }

    private final void q0(xic xicVar) {
    }

    private final void r0(float f) {
    }

    private final void s(w43 w43Var) {
    }

    private final void u(rb9 rb9Var) {
    }

    private final void w(rb9 rb9Var) {
    }

    private final void y(ci8 ci8Var) {
    }

    private final void R(int i, ju6 ju6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(qub qubVar, int i) {
    }
}

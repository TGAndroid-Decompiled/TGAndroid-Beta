package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class is6 implements hl8 {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public is6(v17 v17Var, ul8 ul8Var) {
        this.b = new WeakReference(v17Var);
        this.c = new WeakReference(ul8Var);
    }

    @Override
    public final void A(int i, il8 il8Var, il8 il8Var2) {
        a8c a8cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                js6 js6Var = (js6) obj;
                if (i == 1) {
                    long j = js6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        js6Var.c(j, il8Var.f);
                    }
                    if (((t84) this.b).g()) {
                        j2 = il8Var2.f;
                    }
                    js6Var.c = j2;
                    ol.r(js6Var.e);
                    return;
                }
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) obj).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i2 = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        uk8 uk8Var = ql8Var.g;
                        int i3 = ql8Var.h;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j3 = ql8Var.C;
                        long j4 = ql8Var.D;
                        long j5 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar2 = ql8Var.G;
                        try {
                            if (!xxbVar.p()) {
                                a8cVar = a8cVar2;
                                if (qfaVar.a.b >= xxbVar.o()) {
                                    z = false;
                                    w2f.p(z);
                                    h.s = new ql8(f84Var, i2, qfaVar, il8Var, il8Var2, i, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j3, j4, j5, d8cVar, a8cVar);
                                    h.c.a(true, true);
                                    n27 n27Var = (n27) h.h.l.e;
                                    v17 v17Var = n27Var.j;
                                    v17Var.t();
                                    n27Var.q0(v17Var.t);
                                    return;
                                }
                            } else {
                                a8cVar = a8cVar2;
                            }
                            n27 n27Var2 = (n27) h.h.l.e;
                            v17 v17Var2 = n27Var2.j;
                            v17Var2.t();
                            n27Var2.q0(v17Var2.t);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        w2f.p(z);
                        h.s = new ql8(f84Var, i2, qfaVar, il8Var, il8Var2, i, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j3, j4, j5, d8cVar, a8cVar);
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
    public final void B(kx6 kx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i2 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i3 = ql8Var.h;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var2 = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        w2f.p(z);
                        h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var2, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(kx6 kx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    ql8 ql8Var = h.s;
                    f84 f84Var = ql8Var.a;
                    int i = ql8Var.b;
                    qfa qfaVar = ql8Var.c;
                    il8 il8Var = ql8Var.d;
                    il8 il8Var2 = ql8Var.e;
                    int i2 = ql8Var.f;
                    uk8 uk8Var = ql8Var.g;
                    int i3 = ql8Var.h;
                    boolean z2 = ql8Var.i;
                    xxb xxbVar = ql8Var.j;
                    int i4 = ql8Var.k;
                    imc imcVar = ql8Var.l;
                    float f = ql8Var.n;
                    float f2 = ql8Var.o;
                    int i5 = ql8Var.p;
                    n00 n00Var = ql8Var.q;
                    m63 m63Var = ql8Var.r;
                    vg3 vg3Var = ql8Var.s;
                    int i6 = ql8Var.t;
                    boolean z3 = ql8Var.u;
                    boolean z4 = ql8Var.v;
                    int i7 = ql8Var.w;
                    boolean z5 = ql8Var.x;
                    boolean z6 = ql8Var.y;
                    int i8 = ql8Var.z;
                    int i9 = ql8Var.A;
                    kx6 kx6Var2 = ql8Var.B;
                    long j = ql8Var.C;
                    long j2 = ql8Var.D;
                    long j3 = ql8Var.E;
                    d8c d8cVar = ql8Var.F;
                    a8c a8cVar = ql8Var.G;
                    if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    w2f.p(z);
                    h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.q(kx6Var);
                        return;
                    } catch (RemoteException e) {
                        bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(xxb xxbVar, int i) {
        a8c a8cVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    ul8 ul8Var = (ul8) ((WeakReference) this.c).get();
                    if (ul8Var != null) {
                        qfa R0 = ul8Var.R0();
                        if (i == 0 && h.s.j.p()) {
                            ql8 ql8Var = h.s;
                            f84 f84Var = ql8Var.a;
                            int i2 = ql8Var.b;
                            qfa qfaVar = ql8Var.c;
                            int i3 = ql8Var.f;
                            uk8 uk8Var = ql8Var.g;
                            int i4 = ql8Var.h;
                            boolean z2 = ql8Var.i;
                            xxb xxbVar2 = ql8Var.j;
                            int i5 = ql8Var.k;
                            imc imcVar = ql8Var.l;
                            kx6 kx6Var = ql8Var.m;
                            float f = ql8Var.n;
                            float f2 = ql8Var.o;
                            int i6 = ql8Var.p;
                            n00 n00Var = ql8Var.q;
                            m63 m63Var = ql8Var.r;
                            vg3 vg3Var = ql8Var.s;
                            int i7 = ql8Var.t;
                            boolean z3 = ql8Var.u;
                            boolean z4 = ql8Var.v;
                            int i8 = ql8Var.w;
                            boolean z5 = ql8Var.x;
                            boolean z6 = ql8Var.y;
                            int i9 = ql8Var.z;
                            int i10 = ql8Var.A;
                            kx6 kx6Var2 = ql8Var.B;
                            long j = ql8Var.C;
                            long j2 = ql8Var.D;
                            long j3 = ql8Var.E;
                            d8c d8cVar = ql8Var.F;
                            a8c a8cVar2 = ql8Var.G;
                            il8 il8Var = ql8Var.e;
                            il8 il8Var2 = R0.a;
                            if (!xxbVar2.p()) {
                                a8cVar = a8cVar2;
                                if (qfaVar.a.b >= xxbVar2.o()) {
                                    z = false;
                                    w2f.p(z);
                                    h.s = new ql8(f84Var, i2, qfaVar, il8Var, il8Var2, i3, uk8Var, i4, z2, imcVar, xxbVar2, i5, kx6Var, f, f2, n00Var, i6, m63Var, vg3Var, i7, z3, z4, i8, i9, i10, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                                }
                            } else {
                                a8cVar = a8cVar2;
                            }
                            z = true;
                            w2f.p(z);
                            h.s = new ql8(f84Var, i2, qfaVar, il8Var, il8Var2, i3, uk8Var, i4, z2, imcVar, xxbVar2, i5, kx6Var, f, f2, n00Var, i6, m63Var, vg3Var, i7, z3, z4, i8, i9, i10, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        }
                        h.s = h.s.c(xxbVar, R0, i);
                        h.c.a(false, true);
                        try {
                            h.h.l.t(xxbVar);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(f84 f84Var) {
        byte b = this.a;
    }

    @Override
    public final void F(f84 f84Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        int i = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i2 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i3 = ql8Var.h;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        w2f.p(z);
                        h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            n27 n27Var = (n27) h.h.l.e;
                            v17 v17Var = n27Var.j;
                            v17Var.t();
                            n27Var.q0(v17Var.t);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(te9 te9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(uk8 uk8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i2 = ql8Var.f;
                        int i3 = ql8Var.h;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        w2f.p(z);
                        h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            n27 n27Var = (n27) h.h.l.e;
                            v17 v17Var = n27Var.j;
                            v17Var.t();
                            n27Var.q0(v17Var.t);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(fl8 fl8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        h.f(fl8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(ak7 ak7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        h.d(new jm0(i, i2, (byte) 3));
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
                t84 t84Var = (t84) this.b;
                js6 js6Var = (js6) obj;
                qc6 qc6Var = js6Var.e;
                if (z) {
                    js6Var.c = t84Var.k();
                } else {
                    long k = t84Var.k();
                    long j = js6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        js6Var.c(j, k);
                    }
                    js6Var.c = -9223372036854775807L;
                }
                ol.r(qc6Var);
                if (!z) {
                    ol.e3(qc6Var, 60000L);
                    return;
                }
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) obj).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i2 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i3 = ql8Var.h;
                        boolean z3 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z4 = ql8Var.u;
                        boolean z5 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j2 = ql8Var.C;
                        long j3 = ql8Var.D;
                        long j4 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        w2f.p(z2);
                        h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z3, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z4, z5, i7, i8, i9, z, z6, kx6Var2, j2, j3, j4, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            n27 n27Var = (n27) h.h.l.e;
                            v17 v17Var = n27Var.j;
                            v17Var.t();
                            n27Var.q0(v17Var.t);
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void a(imc imcVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    ql8 ql8Var = h.s;
                    f84 f84Var = ql8Var.a;
                    int i = ql8Var.b;
                    qfa qfaVar = ql8Var.c;
                    il8 il8Var = ql8Var.d;
                    il8 il8Var2 = ql8Var.e;
                    int i2 = ql8Var.f;
                    uk8 uk8Var = ql8Var.g;
                    int i3 = ql8Var.h;
                    boolean z2 = ql8Var.i;
                    xxb xxbVar = ql8Var.j;
                    int i4 = ql8Var.k;
                    kx6 kx6Var = ql8Var.m;
                    float f = ql8Var.n;
                    float f2 = ql8Var.o;
                    int i5 = ql8Var.p;
                    n00 n00Var = ql8Var.q;
                    m63 m63Var = ql8Var.r;
                    vg3 vg3Var = ql8Var.s;
                    int i6 = ql8Var.t;
                    boolean z3 = ql8Var.u;
                    boolean z4 = ql8Var.v;
                    int i7 = ql8Var.w;
                    boolean z5 = ql8Var.x;
                    boolean z6 = ql8Var.y;
                    int i8 = ql8Var.z;
                    int i9 = ql8Var.A;
                    kx6 kx6Var2 = ql8Var.B;
                    long j = ql8Var.C;
                    long j2 = ql8Var.D;
                    long j3 = ql8Var.E;
                    d8c d8cVar = ql8Var.F;
                    a8c a8cVar = ql8Var.G;
                    if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    w2f.p(z);
                    h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        h.s = ql8Var.b(ql8Var.w, i, ql8Var.v);
                        h.c.a(true, true);
                        try {
                            n27 n27Var = (n27) h.h.l.e;
                            v17 v17Var = n27Var.j;
                            v17Var.t();
                            n27Var.q0(v17Var.t);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(gl8 gl8Var) {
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
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i2 = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i3 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i4 = ql8Var.h;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i5 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        w2f.p(z);
                        h.s = new ql8(f84Var, i2, qfaVar, il8Var, il8Var2, i3, uk8Var, i4, z2, imcVar, xxbVar, i5, kx6Var, f, f2, n00Var, i, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i2 = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i3 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        w2f.p(z);
                        h.s = new ql8(f84Var, i2, qfaVar, il8Var, il8Var2, i3, uk8Var, i, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public final v17 h() {
        return (v17) ((WeakReference) this.b).get();
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(n00 n00Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i2 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i3 = ql8Var.h;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        w2f.p(z);
                        h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            n27 n27Var = (n27) h.h.l.e;
                            v17 v17Var = n27Var.j;
                            v17Var.t();
                            v17Var.t.H().getClass();
                            ((d17) n27Var.p.b).a.setPlaybackToLocal(n00Var.b());
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(a8c a8cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.d(a8cVar);
                        h.c.a(true, true);
                        h.d(new of6(a8cVar, (byte) 16));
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
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i2 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i3 = ql8Var.h;
                        boolean z3 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z4 = ql8Var.u;
                        boolean z5 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z6 = ql8Var.x;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        w2f.p(z2);
                        h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z3, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z4, z5, i7, i8, i9, z6, z, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                v17 h = h();
                if (h != null) {
                    h.t();
                    o17 o17Var = h.g.b;
                    js5 M = o17Var.M();
                    for (int i = 0; i < M.size(); i++) {
                        u07 u07Var = (u07) M.get(i);
                        o17Var.F0();
                        pu2 pu2Var = (pu2) ((bt) o17Var.c).get(u07Var);
                        h.c(u07Var, new of6((byte) 15));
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
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        h.s = ql8Var.b(i, ql8Var.z, z);
                        h.c.a(true, true);
                        try {
                            n27 n27Var = (n27) h.h.l.e;
                            v17 v17Var = n27Var.j;
                            v17Var.t();
                            n27Var.q0(v17Var.t);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                v17 h = h();
                if (h != null) {
                    h.t();
                    ql8 ql8Var = h.s;
                    f84 f84Var = ql8Var.a;
                    int i = ql8Var.b;
                    qfa qfaVar = ql8Var.c;
                    il8 il8Var = ql8Var.d;
                    il8 il8Var2 = ql8Var.e;
                    int i2 = ql8Var.f;
                    uk8 uk8Var = ql8Var.g;
                    int i3 = ql8Var.h;
                    boolean z2 = ql8Var.i;
                    xxb xxbVar = ql8Var.j;
                    int i4 = ql8Var.k;
                    imc imcVar = ql8Var.l;
                    kx6 kx6Var = ql8Var.m;
                    float f2 = ql8Var.n;
                    int i5 = ql8Var.p;
                    n00 n00Var = ql8Var.q;
                    m63 m63Var = ql8Var.r;
                    vg3 vg3Var = ql8Var.s;
                    int i6 = ql8Var.t;
                    boolean z3 = ql8Var.u;
                    boolean z4 = ql8Var.v;
                    int i7 = ql8Var.w;
                    boolean z5 = ql8Var.x;
                    boolean z6 = ql8Var.y;
                    int i8 = ql8Var.z;
                    int i9 = ql8Var.A;
                    kx6 kx6Var2 = ql8Var.B;
                    long j = ql8Var.C;
                    long j2 = ql8Var.D;
                    long j3 = ql8Var.E;
                    d8c d8cVar = ql8Var.F;
                    a8c a8cVar = ql8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    w2f.p(z);
                    h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, cx6 cx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i2 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i3 = ql8Var.h;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        w2f.p(z);
                        h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.o(cx6Var);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                v17 h = h();
                if (h != null) {
                    h.t();
                    ul8 ul8Var = (ul8) ((WeakReference) this.c).get();
                    if (ul8Var != null) {
                        ql8 ql8Var = h.s;
                        f84 U = ul8Var.U();
                        int i2 = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i3 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i4 = ql8Var.h;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i5 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i6 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i7 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i8 = ql8Var.w;
                        boolean z5 = ql8Var.y;
                        int i9 = ql8Var.z;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        w2f.p(z);
                        h.s = new ql8(U, i2, qfaVar, il8Var, il8Var2, i3, uk8Var, i4, z2, imcVar, xxbVar, i5, kx6Var, f, f2, n00Var, i6, m63Var, vg3Var, i7, z3, z4, i8, i9, i, z6, z5, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            x70 x70Var = h.h.l;
                            ul8Var.U();
                            n27 n27Var = (n27) x70Var.e;
                            v17 v17Var = n27Var.j;
                            v17Var.t();
                            n27Var.q0(v17Var.t);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i2 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i3 = ql8Var.h;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        m63 m63Var = ql8Var.r;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        w2f.p(z2);
                        h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(m63 m63Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        ql8 ql8Var = h.s;
                        f84 f84Var = ql8Var.a;
                        int i = ql8Var.b;
                        qfa qfaVar = ql8Var.c;
                        il8 il8Var = ql8Var.d;
                        il8 il8Var2 = ql8Var.e;
                        int i2 = ql8Var.f;
                        uk8 uk8Var = ql8Var.g;
                        int i3 = ql8Var.h;
                        boolean z2 = ql8Var.i;
                        xxb xxbVar = ql8Var.j;
                        int i4 = ql8Var.k;
                        imc imcVar = ql8Var.l;
                        kx6 kx6Var = ql8Var.m;
                        float f = ql8Var.n;
                        float f2 = ql8Var.o;
                        int i5 = ql8Var.p;
                        n00 n00Var = ql8Var.q;
                        vg3 vg3Var = ql8Var.s;
                        int i6 = ql8Var.t;
                        boolean z3 = ql8Var.u;
                        boolean z4 = ql8Var.v;
                        int i7 = ql8Var.w;
                        boolean z5 = ql8Var.x;
                        boolean z6 = ql8Var.y;
                        int i8 = ql8Var.z;
                        int i9 = ql8Var.A;
                        kx6 kx6Var2 = ql8Var.B;
                        long j = ql8Var.C;
                        long j2 = ql8Var.D;
                        long j3 = ql8Var.E;
                        d8c d8cVar = ql8Var.F;
                        a8c a8cVar = ql8Var.G;
                        if (!xxbVar.p() && qfaVar.a.b >= xxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        w2f.p(z);
                        h.s = new ql8(f84Var, i, qfaVar, il8Var, il8Var2, i2, uk8Var, i3, z2, imcVar, xxbVar, i4, kx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, kx6Var2, j, j2, j3, d8cVar, a8cVar);
                        h.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(d8c d8cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                v17 h = h();
                if (h != null) {
                    h.t();
                    if (((ul8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.a(d8cVar);
                        h.c.a(true, false);
                        h.d(new of6(d8cVar, (byte) 14));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public is6(js6 js6Var, t84 t84Var) {
        this.c = js6Var;
        this.b = t84Var;
    }

    private final void I(gl8 gl8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(kx6 kx6Var) {
    }

    private final void T(ak7 ak7Var) {
    }

    private final void U(ak7 ak7Var) {
    }

    private final void W(uk8 uk8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(f84 f84Var) {
    }

    private final void a0(f84 f84Var) {
    }

    private final void b0(f84 f84Var) {
    }

    private final void e0(kx6 kx6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i0(int i) {
    }

    private final void j(n00 n00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(fl8 fl8Var) {
    }

    private final void o0(a8c a8cVar) {
    }

    private final void p0(d8c d8cVar) {
    }

    private final void q0(imc imcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(m63 m63Var) {
    }

    private final void u(te9 te9Var) {
    }

    private final void w(te9 te9Var) {
    }

    private final void y(gl8 gl8Var) {
    }

    private final void R(int i, cx6 cx6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(xxb xxbVar, int i) {
    }
}

package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class ts6 implements om8 {
    public final byte a = 1;
    public final Object b;
    public final Object c;

    public ts6(g27 g27Var, bn8 bn8Var) {
        this.b = new WeakReference(g27Var);
        this.c = new WeakReference(bn8Var);
    }

    @Override
    public final void A(int i, pm8 pm8Var, pm8 pm8Var2) {
        o9c o9cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                us6 us6Var = (us6) obj;
                if (i == 1) {
                    long j = us6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        us6Var.c(j, pm8Var.f);
                    }
                    if (((t84) this.b).g()) {
                        j2 = pm8Var2.f;
                    }
                    us6Var.c = j2;
                    pl.r(us6Var.e);
                    return;
                }
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) obj).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i2 = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        bm8 bm8Var = xm8Var.g;
                        int i3 = xm8Var.h;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j3 = xm8Var.C;
                        long j4 = xm8Var.D;
                        long j5 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar2 = xm8Var.G;
                        try {
                            if (!nzbVar.p()) {
                                o9cVar = o9cVar2;
                                if (xgaVar.a.b >= nzbVar.o()) {
                                    z = false;
                                    q4f.p(z);
                                    a.s = new xm8(f84Var, i2, xgaVar, pm8Var, pm8Var2, i, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j3, j4, j5, r9cVar, o9cVar);
                                    a.c.a(true, true);
                                    y27 y27Var = (y27) a.h.l.e;
                                    g27 g27Var = y27Var.j;
                                    g27Var.t();
                                    y27Var.q0(g27Var.t);
                                    return;
                                }
                            } else {
                                o9cVar = o9cVar2;
                            }
                            y27 y27Var2 = (y27) a.h.l.e;
                            g27 g27Var2 = y27Var2.j;
                            g27Var2.t();
                            y27Var2.q0(g27Var2.t);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        q4f.p(z);
                        a.s = new xm8(f84Var, i2, xgaVar, pm8Var, pm8Var2, i, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j3, j4, j5, r9cVar, o9cVar);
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
    public final void B(vx6 vx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i2 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i3 = xm8Var.h;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var2 = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        q4f.p(z);
                        a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var2, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(vx6 vx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    xm8 xm8Var = a.s;
                    f84 f84Var = xm8Var.a;
                    int i = xm8Var.b;
                    xga xgaVar = xm8Var.c;
                    pm8 pm8Var = xm8Var.d;
                    pm8 pm8Var2 = xm8Var.e;
                    int i2 = xm8Var.f;
                    bm8 bm8Var = xm8Var.g;
                    int i3 = xm8Var.h;
                    boolean z2 = xm8Var.i;
                    nzb nzbVar = xm8Var.j;
                    int i4 = xm8Var.k;
                    ync yncVar = xm8Var.l;
                    float f = xm8Var.n;
                    float f2 = xm8Var.o;
                    int i5 = xm8Var.p;
                    o00 o00Var = xm8Var.q;
                    m63 m63Var = xm8Var.r;
                    vg3 vg3Var = xm8Var.s;
                    int i6 = xm8Var.t;
                    boolean z3 = xm8Var.u;
                    boolean z4 = xm8Var.v;
                    int i7 = xm8Var.w;
                    boolean z5 = xm8Var.x;
                    boolean z6 = xm8Var.y;
                    int i8 = xm8Var.z;
                    int i9 = xm8Var.A;
                    vx6 vx6Var2 = xm8Var.B;
                    long j = xm8Var.C;
                    long j2 = xm8Var.D;
                    long j3 = xm8Var.E;
                    r9c r9cVar = xm8Var.F;
                    o9c o9cVar = xm8Var.G;
                    if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    q4f.p(z);
                    a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(vx6Var);
                        return;
                    } catch (RemoteException e) {
                        qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(nzb nzbVar, int i) {
        o9c o9cVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    bn8 bn8Var = (bn8) ((WeakReference) this.c).get();
                    if (bn8Var != null) {
                        xga R0 = bn8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            xm8 xm8Var = a.s;
                            f84 f84Var = xm8Var.a;
                            int i2 = xm8Var.b;
                            xga xgaVar = xm8Var.c;
                            int i3 = xm8Var.f;
                            bm8 bm8Var = xm8Var.g;
                            int i4 = xm8Var.h;
                            boolean z2 = xm8Var.i;
                            nzb nzbVar2 = xm8Var.j;
                            int i5 = xm8Var.k;
                            ync yncVar = xm8Var.l;
                            vx6 vx6Var = xm8Var.m;
                            float f = xm8Var.n;
                            float f2 = xm8Var.o;
                            int i6 = xm8Var.p;
                            o00 o00Var = xm8Var.q;
                            m63 m63Var = xm8Var.r;
                            vg3 vg3Var = xm8Var.s;
                            int i7 = xm8Var.t;
                            boolean z3 = xm8Var.u;
                            boolean z4 = xm8Var.v;
                            int i8 = xm8Var.w;
                            boolean z5 = xm8Var.x;
                            boolean z6 = xm8Var.y;
                            int i9 = xm8Var.z;
                            int i10 = xm8Var.A;
                            vx6 vx6Var2 = xm8Var.B;
                            long j = xm8Var.C;
                            long j2 = xm8Var.D;
                            long j3 = xm8Var.E;
                            r9c r9cVar = xm8Var.F;
                            o9c o9cVar2 = xm8Var.G;
                            pm8 pm8Var = xm8Var.e;
                            pm8 pm8Var2 = R0.a;
                            if (!nzbVar2.p()) {
                                o9cVar = o9cVar2;
                                if (xgaVar.a.b >= nzbVar2.o()) {
                                    z = false;
                                    q4f.p(z);
                                    a.s = new xm8(f84Var, i2, xgaVar, pm8Var, pm8Var2, i3, bm8Var, i4, z2, yncVar, nzbVar2, i5, vx6Var, f, f2, o00Var, i6, m63Var, vg3Var, i7, z3, z4, i8, i9, i10, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                                }
                            } else {
                                o9cVar = o9cVar2;
                            }
                            z = true;
                            q4f.p(z);
                            a.s = new xm8(f84Var, i2, xgaVar, pm8Var, pm8Var2, i3, bm8Var, i4, z2, yncVar, nzbVar2, i5, vx6Var, f, f2, o00Var, i6, m63Var, vg3Var, i7, z3, z4, i8, i9, i10, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        }
                        a.s = a.s.c(nzbVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(nzbVar);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        int i = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i2 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i3 = xm8Var.h;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        q4f.p(z);
                        a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            y27 y27Var = (y27) a.h.l.e;
                            g27 g27Var = y27Var.j;
                            g27Var.t();
                            y27Var.q0(g27Var.t);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(yf9 yf9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(bm8 bm8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i2 = xm8Var.f;
                        int i3 = xm8Var.h;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        q4f.p(z);
                        a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            y27 y27Var = (y27) a.h.l.e;
                            g27 g27Var = y27Var.j;
                            g27Var.t();
                            y27Var.q0(g27Var.t);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(mm8 mm8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        a.f(mm8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(lk7 lk7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        a.d(new km0(i, i2, (byte) 3));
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
                us6 us6Var = (us6) obj;
                ka6 ka6Var = us6Var.e;
                if (z) {
                    us6Var.c = t84Var.k();
                } else {
                    long k = t84Var.k();
                    long j = us6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        us6Var.c(j, k);
                    }
                    us6Var.c = -9223372036854775807L;
                }
                pl.r(ka6Var);
                if (!z) {
                    pl.f3(ka6Var, 60000L);
                    return;
                }
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) obj).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i2 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i3 = xm8Var.h;
                        boolean z3 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z4 = xm8Var.u;
                        boolean z5 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j2 = xm8Var.C;
                        long j3 = xm8Var.D;
                        long j4 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        q4f.p(z2);
                        a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z3, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z4, z5, i7, i8, i9, z, z6, vx6Var2, j2, j3, j4, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            y27 y27Var = (y27) a.h.l.e;
                            g27 g27Var = y27Var.j;
                            g27Var.t();
                            y27Var.q0(g27Var.t);
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final g27 a() {
        return (g27) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(ync yncVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    xm8 xm8Var = a.s;
                    f84 f84Var = xm8Var.a;
                    int i = xm8Var.b;
                    xga xgaVar = xm8Var.c;
                    pm8 pm8Var = xm8Var.d;
                    pm8 pm8Var2 = xm8Var.e;
                    int i2 = xm8Var.f;
                    bm8 bm8Var = xm8Var.g;
                    int i3 = xm8Var.h;
                    boolean z2 = xm8Var.i;
                    nzb nzbVar = xm8Var.j;
                    int i4 = xm8Var.k;
                    vx6 vx6Var = xm8Var.m;
                    float f = xm8Var.n;
                    float f2 = xm8Var.o;
                    int i5 = xm8Var.p;
                    o00 o00Var = xm8Var.q;
                    m63 m63Var = xm8Var.r;
                    vg3 vg3Var = xm8Var.s;
                    int i6 = xm8Var.t;
                    boolean z3 = xm8Var.u;
                    boolean z4 = xm8Var.v;
                    int i7 = xm8Var.w;
                    boolean z5 = xm8Var.x;
                    boolean z6 = xm8Var.y;
                    int i8 = xm8Var.z;
                    int i9 = xm8Var.A;
                    vx6 vx6Var2 = xm8Var.B;
                    long j = xm8Var.C;
                    long j2 = xm8Var.D;
                    long j3 = xm8Var.E;
                    r9c r9cVar = xm8Var.F;
                    o9c o9cVar = xm8Var.G;
                    if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    q4f.p(z);
                    a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        a.s = xm8Var.b(xm8Var.w, i, xm8Var.v);
                        a.c.a(true, true);
                        try {
                            y27 y27Var = (y27) a.h.l.e;
                            g27 g27Var = y27Var.j;
                            g27Var.t();
                            y27Var.q0(g27Var.t);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(nm8 nm8Var) {
        byte b = this.a;
    }

    @Override
    public final void e(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i2 = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i3 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i4 = xm8Var.h;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i5 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        q4f.p(z);
                        a.s = new xm8(f84Var, i2, xgaVar, pm8Var, pm8Var2, i3, bm8Var, i4, z2, yncVar, nzbVar, i5, vx6Var, f, f2, o00Var, i, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i2 = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i3 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        q4f.p(z);
                        a.s = new xm8(f84Var, i2, xgaVar, pm8Var, pm8Var2, i3, bm8Var, i, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void i(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(o00 o00Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i2 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i3 = xm8Var.h;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        q4f.p(z);
                        a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            y27 y27Var = (y27) a.h.l.e;
                            g27 g27Var = y27Var.j;
                            g27Var.t();
                            g27Var.t.H().getClass();
                            ((o17) y27Var.p.b).a.setPlaybackToLocal(o00Var.b());
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(o9c o9cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(o9cVar);
                        a.c.a(true, true);
                        a.d(new zf6(o9cVar, (byte) 16));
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i2 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i3 = xm8Var.h;
                        boolean z3 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z4 = xm8Var.u;
                        boolean z5 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z6 = xm8Var.x;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        q4f.p(z2);
                        a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z3, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z4, z5, i7, i8, i9, z6, z, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    z17 z17Var = a.g.b;
                    rs5 N = z17Var.N();
                    for (int i = 0; i < N.size(); i++) {
                        f17 f17Var = (f17) N.get(i);
                        z17Var.F0();
                        qu2 qu2Var = (qu2) ((ct) z17Var.c).get(f17Var);
                        a.c(f17Var, new zf6((byte) 15));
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        a.s = xm8Var.b(i, xm8Var.z, z);
                        a.c.a(true, true);
                        try {
                            y27 y27Var = (y27) a.h.l.e;
                            g27 g27Var = y27Var.j;
                            g27Var.t();
                            y27Var.q0(g27Var.t);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    xm8 xm8Var = a.s;
                    f84 f84Var = xm8Var.a;
                    int i = xm8Var.b;
                    xga xgaVar = xm8Var.c;
                    pm8 pm8Var = xm8Var.d;
                    pm8 pm8Var2 = xm8Var.e;
                    int i2 = xm8Var.f;
                    bm8 bm8Var = xm8Var.g;
                    int i3 = xm8Var.h;
                    boolean z2 = xm8Var.i;
                    nzb nzbVar = xm8Var.j;
                    int i4 = xm8Var.k;
                    ync yncVar = xm8Var.l;
                    vx6 vx6Var = xm8Var.m;
                    float f2 = xm8Var.n;
                    int i5 = xm8Var.p;
                    o00 o00Var = xm8Var.q;
                    m63 m63Var = xm8Var.r;
                    vg3 vg3Var = xm8Var.s;
                    int i6 = xm8Var.t;
                    boolean z3 = xm8Var.u;
                    boolean z4 = xm8Var.v;
                    int i7 = xm8Var.w;
                    boolean z5 = xm8Var.x;
                    boolean z6 = xm8Var.y;
                    int i8 = xm8Var.z;
                    int i9 = xm8Var.A;
                    vx6 vx6Var2 = xm8Var.B;
                    long j = xm8Var.C;
                    long j2 = xm8Var.D;
                    long j3 = xm8Var.E;
                    r9c r9cVar = xm8Var.F;
                    o9c o9cVar = xm8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    q4f.p(z);
                    a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, nx6 nx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i2 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i3 = xm8Var.h;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        q4f.p(z);
                        a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(nx6Var);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    bn8 bn8Var = (bn8) ((WeakReference) this.c).get();
                    if (bn8Var != null) {
                        xm8 xm8Var = a.s;
                        f84 U = bn8Var.U();
                        int i2 = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i3 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i4 = xm8Var.h;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i5 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i6 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i7 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i8 = xm8Var.w;
                        boolean z5 = xm8Var.y;
                        int i9 = xm8Var.z;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        q4f.p(z);
                        a.s = new xm8(U, i2, xgaVar, pm8Var, pm8Var2, i3, bm8Var, i4, z2, yncVar, nzbVar, i5, vx6Var, f, f2, o00Var, i6, m63Var, vg3Var, i7, z3, z4, i8, i9, i, z6, z5, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            y70 y70Var = a.h.l;
                            bn8Var.U();
                            y27 y27Var = (y27) y70Var.e;
                            g27 g27Var = y27Var.j;
                            g27Var.t();
                            y27Var.q0(g27Var.t);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i2 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i3 = xm8Var.h;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        m63 m63Var = xm8Var.r;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        q4f.p(z2);
                        a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        xm8 xm8Var = a.s;
                        f84 f84Var = xm8Var.a;
                        int i = xm8Var.b;
                        xga xgaVar = xm8Var.c;
                        pm8 pm8Var = xm8Var.d;
                        pm8 pm8Var2 = xm8Var.e;
                        int i2 = xm8Var.f;
                        bm8 bm8Var = xm8Var.g;
                        int i3 = xm8Var.h;
                        boolean z2 = xm8Var.i;
                        nzb nzbVar = xm8Var.j;
                        int i4 = xm8Var.k;
                        ync yncVar = xm8Var.l;
                        vx6 vx6Var = xm8Var.m;
                        float f = xm8Var.n;
                        float f2 = xm8Var.o;
                        int i5 = xm8Var.p;
                        o00 o00Var = xm8Var.q;
                        vg3 vg3Var = xm8Var.s;
                        int i6 = xm8Var.t;
                        boolean z3 = xm8Var.u;
                        boolean z4 = xm8Var.v;
                        int i7 = xm8Var.w;
                        boolean z5 = xm8Var.x;
                        boolean z6 = xm8Var.y;
                        int i8 = xm8Var.z;
                        int i9 = xm8Var.A;
                        vx6 vx6Var2 = xm8Var.B;
                        long j = xm8Var.C;
                        long j2 = xm8Var.D;
                        long j3 = xm8Var.E;
                        r9c r9cVar = xm8Var.F;
                        o9c o9cVar = xm8Var.G;
                        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        q4f.p(z);
                        a.s = new xm8(f84Var, i, xgaVar, pm8Var, pm8Var2, i2, bm8Var, i3, z2, yncVar, nzbVar, i4, vx6Var, f, f2, o00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(r9c r9cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                g27 a = a();
                if (a != null) {
                    a.t();
                    if (((bn8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(r9cVar);
                        a.c.a(true, false);
                        a.d(new zf6(r9cVar, (byte) 14));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public ts6(us6 us6Var, t84 t84Var) {
        this.c = us6Var;
        this.b = t84Var;
    }

    private final void I(nm8 nm8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(vx6 vx6Var) {
    }

    private final void T(lk7 lk7Var) {
    }

    private final void U(lk7 lk7Var) {
    }

    private final void W(bm8 bm8Var) {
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

    private final void e0(vx6 vx6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i0(int i) {
    }

    private final void j(o00 o00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(mm8 mm8Var) {
    }

    private final void o0(o9c o9cVar) {
    }

    private final void p0(r9c r9cVar) {
    }

    private final void q0(ync yncVar) {
    }

    private final void r0(float f) {
    }

    private final void s(m63 m63Var) {
    }

    private final void u(yf9 yf9Var) {
    }

    private final void w(yf9 yf9Var) {
    }

    private final void y(nm8 nm8Var) {
    }

    private final void R(int i, nx6 nx6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(nzb nzbVar, int i) {
    }
}

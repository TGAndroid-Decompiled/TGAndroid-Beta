package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class hs6 implements gl8 {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public hs6(u17 u17Var, tl8 tl8Var) {
        this.b = new WeakReference(u17Var);
        this.c = new WeakReference(tl8Var);
    }

    @Override
    public final void A(int i, hl8 hl8Var, hl8 hl8Var2) {
        z7c z7cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                is6 is6Var = (is6) obj;
                if (i == 1) {
                    long j = is6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        is6Var.c(j, hl8Var.f);
                    }
                    if (((t84) this.b).g()) {
                        j2 = hl8Var2.f;
                    }
                    is6Var.c = j2;
                    ol.r(is6Var.e);
                    return;
                }
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) obj).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i2 = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        tk8 tk8Var = pl8Var.g;
                        int i3 = pl8Var.h;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j3 = pl8Var.C;
                        long j4 = pl8Var.D;
                        long j5 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar2 = pl8Var.G;
                        try {
                            if (!wxbVar.p()) {
                                z7cVar = z7cVar2;
                                if (pfaVar.a.b >= wxbVar.o()) {
                                    z = false;
                                    v2f.p(z);
                                    h.s = new pl8(f84Var, i2, pfaVar, hl8Var, hl8Var2, i, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j3, j4, j5, c8cVar, z7cVar);
                                    h.c.a(true, true);
                                    m27 m27Var = (m27) h.h.l.e;
                                    u17 u17Var = m27Var.j;
                                    u17Var.t();
                                    m27Var.q0(u17Var.t);
                                    return;
                                }
                            } else {
                                z7cVar = z7cVar2;
                            }
                            m27 m27Var2 = (m27) h.h.l.e;
                            u17 u17Var2 = m27Var2.j;
                            u17Var2.t();
                            m27Var2.q0(u17Var2.t);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        v2f.p(z);
                        h.s = new pl8(f84Var, i2, pfaVar, hl8Var, hl8Var2, i, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j3, j4, j5, c8cVar, z7cVar);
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
    public final void B(jx6 jx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i2 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i3 = pl8Var.h;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var2 = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        v2f.p(z);
                        h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var2, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(jx6 jx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    pl8 pl8Var = h.s;
                    f84 f84Var = pl8Var.a;
                    int i = pl8Var.b;
                    pfa pfaVar = pl8Var.c;
                    hl8 hl8Var = pl8Var.d;
                    hl8 hl8Var2 = pl8Var.e;
                    int i2 = pl8Var.f;
                    tk8 tk8Var = pl8Var.g;
                    int i3 = pl8Var.h;
                    boolean z2 = pl8Var.i;
                    wxb wxbVar = pl8Var.j;
                    int i4 = pl8Var.k;
                    hmc hmcVar = pl8Var.l;
                    float f = pl8Var.n;
                    float f2 = pl8Var.o;
                    int i5 = pl8Var.p;
                    n00 n00Var = pl8Var.q;
                    m63 m63Var = pl8Var.r;
                    vg3 vg3Var = pl8Var.s;
                    int i6 = pl8Var.t;
                    boolean z3 = pl8Var.u;
                    boolean z4 = pl8Var.v;
                    int i7 = pl8Var.w;
                    boolean z5 = pl8Var.x;
                    boolean z6 = pl8Var.y;
                    int i8 = pl8Var.z;
                    int i9 = pl8Var.A;
                    jx6 jx6Var2 = pl8Var.B;
                    long j = pl8Var.C;
                    long j2 = pl8Var.D;
                    long j3 = pl8Var.E;
                    c8c c8cVar = pl8Var.F;
                    z7c z7cVar = pl8Var.G;
                    if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    v2f.p(z);
                    h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.q(jx6Var);
                        return;
                    } catch (RemoteException e) {
                        amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(wxb wxbVar, int i) {
        z7c z7cVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    tl8 tl8Var = (tl8) ((WeakReference) this.c).get();
                    if (tl8Var != null) {
                        pfa R0 = tl8Var.R0();
                        if (i == 0 && h.s.j.p()) {
                            pl8 pl8Var = h.s;
                            f84 f84Var = pl8Var.a;
                            int i2 = pl8Var.b;
                            pfa pfaVar = pl8Var.c;
                            int i3 = pl8Var.f;
                            tk8 tk8Var = pl8Var.g;
                            int i4 = pl8Var.h;
                            boolean z2 = pl8Var.i;
                            wxb wxbVar2 = pl8Var.j;
                            int i5 = pl8Var.k;
                            hmc hmcVar = pl8Var.l;
                            jx6 jx6Var = pl8Var.m;
                            float f = pl8Var.n;
                            float f2 = pl8Var.o;
                            int i6 = pl8Var.p;
                            n00 n00Var = pl8Var.q;
                            m63 m63Var = pl8Var.r;
                            vg3 vg3Var = pl8Var.s;
                            int i7 = pl8Var.t;
                            boolean z3 = pl8Var.u;
                            boolean z4 = pl8Var.v;
                            int i8 = pl8Var.w;
                            boolean z5 = pl8Var.x;
                            boolean z6 = pl8Var.y;
                            int i9 = pl8Var.z;
                            int i10 = pl8Var.A;
                            jx6 jx6Var2 = pl8Var.B;
                            long j = pl8Var.C;
                            long j2 = pl8Var.D;
                            long j3 = pl8Var.E;
                            c8c c8cVar = pl8Var.F;
                            z7c z7cVar2 = pl8Var.G;
                            hl8 hl8Var = pl8Var.e;
                            hl8 hl8Var2 = R0.a;
                            if (!wxbVar2.p()) {
                                z7cVar = z7cVar2;
                                if (pfaVar.a.b >= wxbVar2.o()) {
                                    z = false;
                                    v2f.p(z);
                                    h.s = new pl8(f84Var, i2, pfaVar, hl8Var, hl8Var2, i3, tk8Var, i4, z2, hmcVar, wxbVar2, i5, jx6Var, f, f2, n00Var, i6, m63Var, vg3Var, i7, z3, z4, i8, i9, i10, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                                }
                            } else {
                                z7cVar = z7cVar2;
                            }
                            z = true;
                            v2f.p(z);
                            h.s = new pl8(f84Var, i2, pfaVar, hl8Var, hl8Var2, i3, tk8Var, i4, z2, hmcVar, wxbVar2, i5, jx6Var, f, f2, n00Var, i6, m63Var, vg3Var, i7, z3, z4, i8, i9, i10, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        }
                        h.s = h.s.c(wxbVar, R0, i);
                        h.c.a(false, true);
                        try {
                            h.h.l.t(wxbVar);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        int i = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i2 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i3 = pl8Var.h;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        v2f.p(z);
                        h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            m27 m27Var = (m27) h.h.l.e;
                            u17 u17Var = m27Var.j;
                            u17Var.t();
                            m27Var.q0(u17Var.t);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(se9 se9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(tk8 tk8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i2 = pl8Var.f;
                        int i3 = pl8Var.h;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        v2f.p(z);
                        h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            m27 m27Var = (m27) h.h.l.e;
                            u17 u17Var = m27Var.j;
                            u17Var.t();
                            m27Var.q0(u17Var.t);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(el8 el8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        h.f(el8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(zj7 zj7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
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
                is6 is6Var = (is6) obj;
                pc6 pc6Var = is6Var.e;
                if (z) {
                    is6Var.c = t84Var.k();
                } else {
                    long k = t84Var.k();
                    long j = is6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        is6Var.c(j, k);
                    }
                    is6Var.c = -9223372036854775807L;
                }
                ol.r(pc6Var);
                if (!z) {
                    ol.e3(pc6Var, 60000L);
                    return;
                }
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) obj).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i2 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i3 = pl8Var.h;
                        boolean z3 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z4 = pl8Var.u;
                        boolean z5 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j2 = pl8Var.C;
                        long j3 = pl8Var.D;
                        long j4 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        v2f.p(z2);
                        h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z3, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z4, z5, i7, i8, i9, z, z6, jx6Var2, j2, j3, j4, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            m27 m27Var = (m27) h.h.l.e;
                            u17 u17Var = m27Var.j;
                            u17Var.t();
                            m27Var.q0(u17Var.t);
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void a(hmc hmcVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    pl8 pl8Var = h.s;
                    f84 f84Var = pl8Var.a;
                    int i = pl8Var.b;
                    pfa pfaVar = pl8Var.c;
                    hl8 hl8Var = pl8Var.d;
                    hl8 hl8Var2 = pl8Var.e;
                    int i2 = pl8Var.f;
                    tk8 tk8Var = pl8Var.g;
                    int i3 = pl8Var.h;
                    boolean z2 = pl8Var.i;
                    wxb wxbVar = pl8Var.j;
                    int i4 = pl8Var.k;
                    jx6 jx6Var = pl8Var.m;
                    float f = pl8Var.n;
                    float f2 = pl8Var.o;
                    int i5 = pl8Var.p;
                    n00 n00Var = pl8Var.q;
                    m63 m63Var = pl8Var.r;
                    vg3 vg3Var = pl8Var.s;
                    int i6 = pl8Var.t;
                    boolean z3 = pl8Var.u;
                    boolean z4 = pl8Var.v;
                    int i7 = pl8Var.w;
                    boolean z5 = pl8Var.x;
                    boolean z6 = pl8Var.y;
                    int i8 = pl8Var.z;
                    int i9 = pl8Var.A;
                    jx6 jx6Var2 = pl8Var.B;
                    long j = pl8Var.C;
                    long j2 = pl8Var.D;
                    long j3 = pl8Var.E;
                    c8c c8cVar = pl8Var.F;
                    z7c z7cVar = pl8Var.G;
                    if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    v2f.p(z);
                    h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        amd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        h.s = pl8Var.b(pl8Var.w, i, pl8Var.v);
                        h.c.a(true, true);
                        try {
                            m27 m27Var = (m27) h.h.l.e;
                            u17 u17Var = m27Var.j;
                            u17Var.t();
                            m27Var.q0(u17Var.t);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(fl8 fl8Var) {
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i2 = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i3 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i4 = pl8Var.h;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i5 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        v2f.p(z);
                        h.s = new pl8(f84Var, i2, pfaVar, hl8Var, hl8Var2, i3, tk8Var, i4, z2, hmcVar, wxbVar, i5, jx6Var, f, f2, n00Var, i, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i2 = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i3 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        v2f.p(z);
                        h.s = new pl8(f84Var, i2, pfaVar, hl8Var, hl8Var2, i3, tk8Var, i, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public final u17 h() {
        return (u17) ((WeakReference) this.b).get();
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i2 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i3 = pl8Var.h;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        v2f.p(z);
                        h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            m27 m27Var = (m27) h.h.l.e;
                            u17 u17Var = m27Var.j;
                            u17Var.t();
                            u17Var.t.H().getClass();
                            ((c17) m27Var.p.b).a.setPlaybackToLocal(n00Var.b());
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(z7c z7cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.d(z7cVar);
                        h.c.a(true, true);
                        h.d(new nf6(z7cVar, (byte) 16));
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i2 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i3 = pl8Var.h;
                        boolean z3 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z4 = pl8Var.u;
                        boolean z5 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z6 = pl8Var.x;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        v2f.p(z2);
                        h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z3, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z4, z5, i7, i8, i9, z6, z, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    n17 n17Var = h.g.b;
                    is5 M = n17Var.M();
                    for (int i = 0; i < M.size(); i++) {
                        t07 t07Var = (t07) M.get(i);
                        n17Var.F0();
                        pu2 pu2Var = (pu2) ((bt) n17Var.c).get(t07Var);
                        h.c(t07Var, new nf6((byte) 15));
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        h.s = pl8Var.b(i, pl8Var.z, z);
                        h.c.a(true, true);
                        try {
                            m27 m27Var = (m27) h.h.l.e;
                            u17 u17Var = m27Var.j;
                            u17Var.t();
                            m27Var.q0(u17Var.t);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    pl8 pl8Var = h.s;
                    f84 f84Var = pl8Var.a;
                    int i = pl8Var.b;
                    pfa pfaVar = pl8Var.c;
                    hl8 hl8Var = pl8Var.d;
                    hl8 hl8Var2 = pl8Var.e;
                    int i2 = pl8Var.f;
                    tk8 tk8Var = pl8Var.g;
                    int i3 = pl8Var.h;
                    boolean z2 = pl8Var.i;
                    wxb wxbVar = pl8Var.j;
                    int i4 = pl8Var.k;
                    hmc hmcVar = pl8Var.l;
                    jx6 jx6Var = pl8Var.m;
                    float f2 = pl8Var.n;
                    int i5 = pl8Var.p;
                    n00 n00Var = pl8Var.q;
                    m63 m63Var = pl8Var.r;
                    vg3 vg3Var = pl8Var.s;
                    int i6 = pl8Var.t;
                    boolean z3 = pl8Var.u;
                    boolean z4 = pl8Var.v;
                    int i7 = pl8Var.w;
                    boolean z5 = pl8Var.x;
                    boolean z6 = pl8Var.y;
                    int i8 = pl8Var.z;
                    int i9 = pl8Var.A;
                    jx6 jx6Var2 = pl8Var.B;
                    long j = pl8Var.C;
                    long j2 = pl8Var.D;
                    long j3 = pl8Var.E;
                    c8c c8cVar = pl8Var.F;
                    z7c z7cVar = pl8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    v2f.p(z);
                    h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, bx6 bx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i2 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i3 = pl8Var.h;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        v2f.p(z);
                        h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.o(bx6Var);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    tl8 tl8Var = (tl8) ((WeakReference) this.c).get();
                    if (tl8Var != null) {
                        pl8 pl8Var = h.s;
                        f84 U = tl8Var.U();
                        int i2 = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i3 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i4 = pl8Var.h;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i5 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i6 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i7 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i8 = pl8Var.w;
                        boolean z5 = pl8Var.y;
                        int i9 = pl8Var.z;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        v2f.p(z);
                        h.s = new pl8(U, i2, pfaVar, hl8Var, hl8Var2, i3, tk8Var, i4, z2, hmcVar, wxbVar, i5, jx6Var, f, f2, n00Var, i6, m63Var, vg3Var, i7, z3, z4, i8, i9, i, z6, z5, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            x70 x70Var = h.h.l;
                            tl8Var.U();
                            m27 m27Var = (m27) x70Var.e;
                            u17 u17Var = m27Var.j;
                            u17Var.t();
                            m27Var.q0(u17Var.t);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i2 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i3 = pl8Var.h;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        m63 m63Var = pl8Var.r;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        v2f.p(z2);
                        h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        pl8 pl8Var = h.s;
                        f84 f84Var = pl8Var.a;
                        int i = pl8Var.b;
                        pfa pfaVar = pl8Var.c;
                        hl8 hl8Var = pl8Var.d;
                        hl8 hl8Var2 = pl8Var.e;
                        int i2 = pl8Var.f;
                        tk8 tk8Var = pl8Var.g;
                        int i3 = pl8Var.h;
                        boolean z2 = pl8Var.i;
                        wxb wxbVar = pl8Var.j;
                        int i4 = pl8Var.k;
                        hmc hmcVar = pl8Var.l;
                        jx6 jx6Var = pl8Var.m;
                        float f = pl8Var.n;
                        float f2 = pl8Var.o;
                        int i5 = pl8Var.p;
                        n00 n00Var = pl8Var.q;
                        vg3 vg3Var = pl8Var.s;
                        int i6 = pl8Var.t;
                        boolean z3 = pl8Var.u;
                        boolean z4 = pl8Var.v;
                        int i7 = pl8Var.w;
                        boolean z5 = pl8Var.x;
                        boolean z6 = pl8Var.y;
                        int i8 = pl8Var.z;
                        int i9 = pl8Var.A;
                        jx6 jx6Var2 = pl8Var.B;
                        long j = pl8Var.C;
                        long j2 = pl8Var.D;
                        long j3 = pl8Var.E;
                        c8c c8cVar = pl8Var.F;
                        z7c z7cVar = pl8Var.G;
                        if (!wxbVar.p() && pfaVar.a.b >= wxbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        v2f.p(z);
                        h.s = new pl8(f84Var, i, pfaVar, hl8Var, hl8Var2, i2, tk8Var, i3, z2, hmcVar, wxbVar, i4, jx6Var, f, f2, n00Var, i5, m63Var, vg3Var, i6, z3, z4, i7, i8, i9, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
                        h.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(c8c c8cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                u17 h = h();
                if (h != null) {
                    h.t();
                    if (((tl8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.a(c8cVar);
                        h.c.a(true, false);
                        h.d(new nf6(c8cVar, (byte) 14));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public hs6(is6 is6Var, t84 t84Var) {
        this.c = is6Var;
        this.b = t84Var;
    }

    private final void I(fl8 fl8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(jx6 jx6Var) {
    }

    private final void T(zj7 zj7Var) {
    }

    private final void U(zj7 zj7Var) {
    }

    private final void W(tk8 tk8Var) {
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

    private final void e0(jx6 jx6Var) {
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

    private final void n(el8 el8Var) {
    }

    private final void o0(z7c z7cVar) {
    }

    private final void p0(c8c c8cVar) {
    }

    private final void q0(hmc hmcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(m63 m63Var) {
    }

    private final void u(se9 se9Var) {
    }

    private final void w(se9 se9Var) {
    }

    private final void y(fl8 fl8Var) {
    }

    private final void R(int i, bx6 bx6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(wxb wxbVar, int i) {
    }
}

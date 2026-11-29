package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class iq6 implements mi8 {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public iq6(vz6 vz6Var, zi8 zi8Var) {
        this.b = new WeakReference(vz6Var);
        this.c = new WeakReference(zi8Var);
    }

    @Override
    public final void A(int i, ni8 ni8Var, ni8 ni8Var2) {
        d5c d5cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                jq6 jq6Var = (jq6) obj;
                if (i == 1) {
                    long j = jq6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        jq6Var.c(j, ni8Var.f);
                    }
                    if (((v74) this.b).i()) {
                        j2 = ni8Var2.f;
                    }
                    jq6Var.c = j2;
                    hm.r(jq6Var.e);
                    return;
                }
                return;
            default:
                vz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((zi8) ((WeakReference) obj).get()) != null) {
                        vi8 vi8Var = i2.s;
                        i74 i74Var = vi8Var.a;
                        int i3 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        zh8 zh8Var = vi8Var.g;
                        int i4 = vi8Var.h;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j3 = vi8Var.C;
                        long j4 = vi8Var.D;
                        long j5 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar2 = vi8Var.G;
                        try {
                            if (!cvbVar.p()) {
                                d5cVar = d5cVar2;
                                if (wcaVar.a.b >= cvbVar.o()) {
                                    z = false;
                                    kze.p(z);
                                    i2.s = new vi8(i74Var, i3, wcaVar, ni8Var, ni8Var2, i, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j3, j4, j5, g5cVar, d5cVar);
                                    i2.c.a(true, true);
                                    n07 n07Var = (n07) i2.h.l.e;
                                    vz6 vz6Var = n07Var.j;
                                    vz6Var.t();
                                    n07Var.q0(vz6Var.t);
                                    return;
                                }
                            } else {
                                d5cVar = d5cVar2;
                            }
                            n07 n07Var2 = (n07) i2.h.l.e;
                            vz6 vz6Var2 = n07Var2.j;
                            vz6Var2.t();
                            n07Var2.q0(vz6Var2.t);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        kze.p(z);
                        i2.s = new vi8(i74Var, i3, wcaVar, ni8Var, ni8Var2, i, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j3, j4, j5, g5cVar, d5cVar);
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
    public final void B(lv6 lv6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i.s;
                        i74 i74Var = vi8Var.a;
                        int i2 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i3 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i4 = vi8Var.h;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var2 = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kze.p(z);
                        i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var2, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var, j, j2, j3, g5cVar, d5cVar);
                        i.c.a(true, true);
                        try {
                            i.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(lv6 lv6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    vi8 vi8Var = i.s;
                    i74 i74Var = vi8Var.a;
                    int i2 = vi8Var.b;
                    wca wcaVar = vi8Var.c;
                    ni8 ni8Var = vi8Var.d;
                    ni8 ni8Var2 = vi8Var.e;
                    int i3 = vi8Var.f;
                    zh8 zh8Var = vi8Var.g;
                    int i4 = vi8Var.h;
                    boolean z2 = vi8Var.i;
                    cvb cvbVar = vi8Var.j;
                    int i5 = vi8Var.k;
                    ijc ijcVar = vi8Var.l;
                    float f = vi8Var.n;
                    float f2 = vi8Var.o;
                    int i6 = vi8Var.p;
                    o00 o00Var = vi8Var.q;
                    u53 u53Var = vi8Var.r;
                    fg3 fg3Var = vi8Var.s;
                    int i7 = vi8Var.t;
                    boolean z3 = vi8Var.u;
                    boolean z4 = vi8Var.v;
                    int i8 = vi8Var.w;
                    boolean z5 = vi8Var.x;
                    boolean z6 = vi8Var.y;
                    int i9 = vi8Var.z;
                    int i10 = vi8Var.A;
                    lv6 lv6Var2 = vi8Var.B;
                    long j = vi8Var.C;
                    long j2 = vi8Var.D;
                    long j3 = vi8Var.E;
                    g5c g5cVar = vi8Var.F;
                    d5c d5cVar = vi8Var.G;
                    if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    kze.p(z);
                    i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                    i.c.a(true, true);
                    try {
                        i.h.l.q(lv6Var);
                        return;
                    } catch (RemoteException e) {
                        rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(cvb cvbVar, int i) {
        d5c d5cVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    zi8 zi8Var = (zi8) ((WeakReference) this.c).get();
                    if (zi8Var != null) {
                        wca R0 = zi8Var.R0();
                        if (i == 0 && i2.s.j.p()) {
                            vi8 vi8Var = i2.s;
                            i74 i74Var = vi8Var.a;
                            int i3 = vi8Var.b;
                            wca wcaVar = vi8Var.c;
                            int i4 = vi8Var.f;
                            zh8 zh8Var = vi8Var.g;
                            int i5 = vi8Var.h;
                            boolean z2 = vi8Var.i;
                            cvb cvbVar2 = vi8Var.j;
                            int i6 = vi8Var.k;
                            ijc ijcVar = vi8Var.l;
                            lv6 lv6Var = vi8Var.m;
                            float f = vi8Var.n;
                            float f2 = vi8Var.o;
                            int i7 = vi8Var.p;
                            o00 o00Var = vi8Var.q;
                            u53 u53Var = vi8Var.r;
                            fg3 fg3Var = vi8Var.s;
                            int i8 = vi8Var.t;
                            boolean z3 = vi8Var.u;
                            boolean z4 = vi8Var.v;
                            int i9 = vi8Var.w;
                            boolean z5 = vi8Var.x;
                            boolean z6 = vi8Var.y;
                            int i10 = vi8Var.z;
                            int i11 = vi8Var.A;
                            lv6 lv6Var2 = vi8Var.B;
                            long j = vi8Var.C;
                            long j2 = vi8Var.D;
                            long j3 = vi8Var.E;
                            g5c g5cVar = vi8Var.F;
                            d5c d5cVar2 = vi8Var.G;
                            ni8 ni8Var = vi8Var.e;
                            ni8 ni8Var2 = R0.a;
                            if (!cvbVar2.p()) {
                                d5cVar = d5cVar2;
                                if (wcaVar.a.b >= cvbVar2.o()) {
                                    z = false;
                                    kze.p(z);
                                    i2.s = new vi8(i74Var, i3, wcaVar, ni8Var, ni8Var2, i4, zh8Var, i5, z2, ijcVar, cvbVar2, i6, lv6Var, f, f2, o00Var, i7, u53Var, fg3Var, i8, z3, z4, i9, i10, i11, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                                }
                            } else {
                                d5cVar = d5cVar2;
                            }
                            z = true;
                            kze.p(z);
                            i2.s = new vi8(i74Var, i3, wcaVar, ni8Var, ni8Var2, i4, zh8Var, i5, z2, ijcVar, cvbVar2, i6, lv6Var, f, f2, o00Var, i7, u53Var, fg3Var, i8, z3, z4, i9, i10, i11, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        }
                        i2.s = i2.s.c(cvbVar, R0, i);
                        i2.c.a(false, true);
                        try {
                            i2.h.l.t(cvbVar);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(i74 i74Var) {
        byte b = this.a;
    }

    @Override
    public final void F(i74 i74Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i.s;
                        int i2 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i3 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i4 = vi8Var.h;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kze.p(z);
                        i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i.c.a(true, true);
                        try {
                            n07 n07Var = (n07) i.h.l.e;
                            vz6 vz6Var = n07Var.j;
                            vz6Var.t();
                            n07Var.q0(vz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(bc9 bc9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(zh8 zh8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i.s;
                        i74 i74Var = vi8Var.a;
                        int i2 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i3 = vi8Var.f;
                        int i4 = vi8Var.h;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kze.p(z);
                        i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i.c.a(true, true);
                        try {
                            n07 n07Var = (n07) i.h.l.e;
                            vz6 vz6Var = n07Var.j;
                            vz6Var.t();
                            n07Var.q0(vz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(ki8 ki8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        i.f(ki8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(yh7 yh7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i3 = i();
                if (i3 != null) {
                    i3.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        i3.d(new mm0(i, i2, (byte) 3));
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
                v74 v74Var = (v74) this.b;
                jq6 jq6Var = (jq6) obj;
                z76 z76Var = jq6Var.e;
                if (z) {
                    jq6Var.c = v74Var.k();
                } else {
                    long k = v74Var.k();
                    long j = jq6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        jq6Var.c(j, k);
                    }
                    jq6Var.c = -9223372036854775807L;
                }
                hm.r(z76Var);
                if (!z) {
                    hm.d3(z76Var, 60000L);
                    return;
                }
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) obj).get()) != null) {
                        vi8 vi8Var = i.s;
                        i74 i74Var = vi8Var.a;
                        int i2 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i3 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i4 = vi8Var.h;
                        boolean z3 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z4 = vi8Var.u;
                        boolean z5 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j2 = vi8Var.C;
                        long j3 = vi8Var.D;
                        long j4 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        kze.p(z2);
                        i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z3, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z4, z5, i8, i9, i10, z, z6, lv6Var2, j2, j3, j4, g5cVar, d5cVar);
                        i.c.a(true, true);
                        try {
                            n07 n07Var = (n07) i.h.l.e;
                            vz6 vz6Var = n07Var.j;
                            vz6Var.t();
                            n07Var.q0(vz6Var.t);
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void a(ijc ijcVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    vi8 vi8Var = i.s;
                    i74 i74Var = vi8Var.a;
                    int i2 = vi8Var.b;
                    wca wcaVar = vi8Var.c;
                    ni8 ni8Var = vi8Var.d;
                    ni8 ni8Var2 = vi8Var.e;
                    int i3 = vi8Var.f;
                    zh8 zh8Var = vi8Var.g;
                    int i4 = vi8Var.h;
                    boolean z2 = vi8Var.i;
                    cvb cvbVar = vi8Var.j;
                    int i5 = vi8Var.k;
                    lv6 lv6Var = vi8Var.m;
                    float f = vi8Var.n;
                    float f2 = vi8Var.o;
                    int i6 = vi8Var.p;
                    o00 o00Var = vi8Var.q;
                    u53 u53Var = vi8Var.r;
                    fg3 fg3Var = vi8Var.s;
                    int i7 = vi8Var.t;
                    boolean z3 = vi8Var.u;
                    boolean z4 = vi8Var.v;
                    int i8 = vi8Var.w;
                    boolean z5 = vi8Var.x;
                    boolean z6 = vi8Var.y;
                    int i9 = vi8Var.z;
                    int i10 = vi8Var.A;
                    lv6 lv6Var2 = vi8Var.B;
                    long j = vi8Var.C;
                    long j2 = vi8Var.D;
                    long j3 = vi8Var.E;
                    g5c g5cVar = vi8Var.F;
                    d5c d5cVar = vi8Var.G;
                    if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    kze.p(z);
                    i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                    i.c.a(true, true);
                    try {
                        i.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        rid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                vz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i2.s;
                        i2.s = vi8Var.b(vi8Var.w, i, vi8Var.v);
                        i2.c.a(true, true);
                        try {
                            n07 n07Var = (n07) i2.h.l.e;
                            vz6 vz6Var = n07Var.j;
                            vz6Var.t();
                            n07Var.q0(vz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(li8 li8Var) {
        byte b = this.a;
    }

    @Override
    public final void d(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i2.s;
                        i74 i74Var = vi8Var.a;
                        int i3 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i4 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i5 = vi8Var.h;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i6 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kze.p(z);
                        i2.s = new vi8(i74Var, i3, wcaVar, ni8Var, ni8Var2, i4, zh8Var, i5, z2, ijcVar, cvbVar, i6, lv6Var, f, f2, o00Var, i, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i2.c.a(true, true);
                        try {
                            i2.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                vz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i2.s;
                        i74 i74Var = vi8Var.a;
                        int i3 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i4 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kze.p(z);
                        i2.s = new vi8(i74Var, i3, wcaVar, ni8Var, ni8Var2, i4, zh8Var, i, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i2.c.a(true, true);
                        try {
                            i2.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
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

    public final vz6 i() {
        return (vz6) ((WeakReference) this.b).get();
    }

    @Override
    public final void l(o00 o00Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i.s;
                        i74 i74Var = vi8Var.a;
                        int i2 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i3 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i4 = vi8Var.h;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kze.p(z);
                        i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i.c.a(true, true);
                        try {
                            n07 n07Var = (n07) i.h.l.e;
                            vz6 vz6Var = n07Var.j;
                            vz6Var.t();
                            vz6Var.t.H().getClass();
                            ((dz6) n07Var.p.b).a.setPlaybackToLocal(o00Var.b());
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(d5c d5cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        i.s = i.s.d(d5cVar);
                        i.c.a(true, true);
                        i.d(new mo6(d5cVar, (byte) 11));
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
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i.s;
                        i74 i74Var = vi8Var.a;
                        int i2 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i3 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i4 = vi8Var.h;
                        boolean z3 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z4 = vi8Var.u;
                        boolean z5 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z6 = vi8Var.x;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        kze.p(z2);
                        i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z3, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z4, z5, i8, i9, i10, z6, z, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i.c.a(true, true);
                        try {
                            i.h.l.getClass();
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                vz6 i = i();
                if (i != null) {
                    i.t();
                    oz6 oz6Var = i.g.b;
                    kq5 L = oz6Var.L();
                    for (int i2 = 0; i2 < L.size(); i2++) {
                        uy6 uy6Var = (uy6) L.get(i2);
                        oz6Var.B0();
                        au2 au2Var = (au2) ((qt) oz6Var.c).get(uy6Var);
                        i.c(uy6Var, new mo6((byte) 10));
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
                vz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i2.s;
                        i2.s = vi8Var.b(i, vi8Var.z, z);
                        i2.c.a(true, true);
                        try {
                            n07 n07Var = (n07) i2.h.l.e;
                            vz6 vz6Var = n07Var.j;
                            vz6Var.t();
                            n07Var.q0(vz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                vz6 i = i();
                if (i != null) {
                    i.t();
                    vi8 vi8Var = i.s;
                    i74 i74Var = vi8Var.a;
                    int i2 = vi8Var.b;
                    wca wcaVar = vi8Var.c;
                    ni8 ni8Var = vi8Var.d;
                    ni8 ni8Var2 = vi8Var.e;
                    int i3 = vi8Var.f;
                    zh8 zh8Var = vi8Var.g;
                    int i4 = vi8Var.h;
                    boolean z2 = vi8Var.i;
                    cvb cvbVar = vi8Var.j;
                    int i5 = vi8Var.k;
                    ijc ijcVar = vi8Var.l;
                    lv6 lv6Var = vi8Var.m;
                    float f2 = vi8Var.n;
                    int i6 = vi8Var.p;
                    o00 o00Var = vi8Var.q;
                    u53 u53Var = vi8Var.r;
                    fg3 fg3Var = vi8Var.s;
                    int i7 = vi8Var.t;
                    boolean z3 = vi8Var.u;
                    boolean z4 = vi8Var.v;
                    int i8 = vi8Var.w;
                    boolean z5 = vi8Var.x;
                    boolean z6 = vi8Var.y;
                    int i9 = vi8Var.z;
                    int i10 = vi8Var.A;
                    lv6 lv6Var2 = vi8Var.B;
                    long j = vi8Var.C;
                    long j2 = vi8Var.D;
                    long j3 = vi8Var.E;
                    g5c g5cVar = vi8Var.F;
                    d5c d5cVar = vi8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    kze.p(z);
                    i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                    i.c.a(true, true);
                    try {
                        i.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, dv6 dv6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i2.s;
                        i74 i74Var = vi8Var.a;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i3 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i4 = vi8Var.h;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kze.p(z);
                        i2.s = new vi8(i74Var, i, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i2.c.a(true, true);
                        try {
                            i2.h.l.o(dv6Var);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                vz6 i2 = i();
                if (i2 != null) {
                    i2.t();
                    zi8 zi8Var = (zi8) ((WeakReference) this.c).get();
                    if (zi8Var != null) {
                        vi8 vi8Var = i2.s;
                        i74 U = zi8Var.U();
                        int i3 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i4 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i5 = vi8Var.h;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i6 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i7 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i8 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i9 = vi8Var.w;
                        boolean z5 = vi8Var.y;
                        int i10 = vi8Var.z;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i10 == 0) {
                            z6 = true;
                        }
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kze.p(z);
                        i2.s = new vi8(U, i3, wcaVar, ni8Var, ni8Var2, i4, zh8Var, i5, z2, ijcVar, cvbVar, i6, lv6Var, f, f2, o00Var, i7, u53Var, fg3Var, i8, z3, z4, i9, i10, i, z6, z5, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i2.c.a(true, true);
                        try {
                            a80 a80Var = i2.h.l;
                            zi8Var.U();
                            n07 n07Var = (n07) a80Var.e;
                            vz6 vz6Var = n07Var.j;
                            vz6Var.t();
                            n07Var.q0(vz6Var.t);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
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
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i.s;
                        i74 i74Var = vi8Var.a;
                        int i2 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i3 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i4 = vi8Var.h;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        u53 u53Var = vi8Var.r;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        kze.p(z2);
                        i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i.c.a(true, true);
                        try {
                            i.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(u53 u53Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        vi8 vi8Var = i.s;
                        i74 i74Var = vi8Var.a;
                        int i2 = vi8Var.b;
                        wca wcaVar = vi8Var.c;
                        ni8 ni8Var = vi8Var.d;
                        ni8 ni8Var2 = vi8Var.e;
                        int i3 = vi8Var.f;
                        zh8 zh8Var = vi8Var.g;
                        int i4 = vi8Var.h;
                        boolean z2 = vi8Var.i;
                        cvb cvbVar = vi8Var.j;
                        int i5 = vi8Var.k;
                        ijc ijcVar = vi8Var.l;
                        lv6 lv6Var = vi8Var.m;
                        float f = vi8Var.n;
                        float f2 = vi8Var.o;
                        int i6 = vi8Var.p;
                        o00 o00Var = vi8Var.q;
                        fg3 fg3Var = vi8Var.s;
                        int i7 = vi8Var.t;
                        boolean z3 = vi8Var.u;
                        boolean z4 = vi8Var.v;
                        int i8 = vi8Var.w;
                        boolean z5 = vi8Var.x;
                        boolean z6 = vi8Var.y;
                        int i9 = vi8Var.z;
                        int i10 = vi8Var.A;
                        lv6 lv6Var2 = vi8Var.B;
                        long j = vi8Var.C;
                        long j2 = vi8Var.D;
                        long j3 = vi8Var.E;
                        g5c g5cVar = vi8Var.F;
                        d5c d5cVar = vi8Var.G;
                        if (!cvbVar.p() && wcaVar.a.b >= cvbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        kze.p(z);
                        i.s = new vi8(i74Var, i2, wcaVar, ni8Var, ni8Var2, i3, zh8Var, i4, z2, ijcVar, cvbVar, i5, lv6Var, f, f2, o00Var, i6, u53Var, fg3Var, i7, z3, z4, i8, i9, i10, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
                        i.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(g5c g5cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                vz6 i = i();
                if (i != null) {
                    i.t();
                    if (((zi8) ((WeakReference) this.c).get()) != null) {
                        i.s = i.s.a(g5cVar);
                        i.c.a(true, false);
                        i.d(new mo6(g5cVar, (byte) 9));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public iq6(jq6 jq6Var, v74 v74Var) {
        this.c = jq6Var;
        this.b = v74Var;
    }

    private final void I(li8 li8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(lv6 lv6Var) {
    }

    private final void T(yh7 yh7Var) {
    }

    private final void U(yh7 yh7Var) {
    }

    private final void W(zh8 zh8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(i74 i74Var) {
    }

    private final void a0(i74 i74Var) {
    }

    private final void b0(i74 i74Var) {
    }

    private final void e0(lv6 lv6Var) {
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

    private final void n(ki8 ki8Var) {
    }

    private final void o0(d5c d5cVar) {
    }

    private final void p0(g5c g5cVar) {
    }

    private final void q0(ijc ijcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(u53 u53Var) {
    }

    private final void u(bc9 bc9Var) {
    }

    private final void w(bc9 bc9Var) {
    }

    private final void y(li8 li8Var) {
    }

    private final void R(int i, dv6 dv6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(cvb cvbVar, int i) {
    }
}

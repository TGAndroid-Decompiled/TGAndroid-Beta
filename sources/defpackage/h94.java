package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
public final class h94 implements Handler.Callback, ky6, pmc {
    public static final long x0 = dkc.i0(10000);
    public final ArrayList E;
    public final mob F;
    public final o84 G;
    public final oy6 H;
    public final w47 I;
    public final he3 J;
    public final short K;
    public final cn8 L;
    public final boolean M;
    public final ic3 N;
    public final oob O;
    public final boolean P;
    public final g10 Q;
    public boolean R;
    public d6a S;
    public h2a T;
    public boolean U;
    public boolean V;
    public g94 W;
    public int X;
    public hm8 Y;
    public e94 Z;
    public final rh9[] a;
    public boolean a0;
    public final yh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final rf3 d;
    public boolean d0;
    public final v9c e;
    public long e0;
    public final je3 f;
    public boolean f0;
    public int g0;
    public final oob h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public g94 m0;
    public final ktf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public j84 r0;
    public final tzb s;
    public long s0;
    public l84 t0;
    public long u0;
    public boolean v0;
    public final rzb w;
    public float w0;
    public final long x;
    public final ke3 y;

    public h94(Context context, yh0[] yh0VarArr, yh0[] yh0VarArr2, rf3 rf3Var, v9c v9cVar, je3 je3Var, pc3 pc3Var, int i, boolean z, ic3 ic3Var, d6a d6aVar, he3 he3Var, long j, boolean z2, Looper looper, mob mobVar, o84 o84Var, cn8 cn8Var, final pmc pmcVar, boolean z3) {
        l84 l84Var = l84.a;
        this.u0 = -9223372036854775807L;
        this.G = o84Var;
        this.d = rf3Var;
        this.e = v9cVar;
        this.f = je3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = d6aVar;
        this.J = he3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = mobVar;
        this.L = cn8Var;
        this.t0 = l84Var;
        this.N = ic3Var;
        this.w0 = 1.0f;
        this.T = h2a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = je3Var.m;
        qzb qzbVar = uzb.a;
        hm8 k = hm8.k(v9cVar);
        this.Y = k;
        this.Z = new e94(k);
        this.b = new yh0[yh0VarArr.length];
        this.c = new boolean[yh0VarArr.length];
        rf3Var.getClass();
        this.a = new rh9[yh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < yh0VarArr.length; i2++) {
            yh0 yh0Var = yh0VarArr[i2];
            yh0Var.e = i2;
            yh0Var.f = cn8Var;
            yh0Var.h = mobVar;
            this.b[i2] = yh0Var;
            yh0 yh0Var2 = this.b[i2];
            synchronized (yh0Var2.a) {
                yh0Var2.J = rf3Var;
            }
            yh0 yh0Var3 = yh0VarArr2[i2];
            if (yh0Var3 != null) {
                yh0Var3.e = i2;
                yh0Var3.f = cn8Var;
                yh0Var3.h = mobVar;
                z4 = true;
            }
            this.a[i2] = new rh9(yh0VarArr[i2], yh0Var3, i2);
        }
        this.P = z4;
        this.y = new ke3(this, mobVar);
        this.E = new ArrayList();
        this.s = new tzb();
        this.w = new rzb();
        u4f.p(rf3Var.a == null);
        rf3Var.a = this;
        rf3Var.b = pc3Var;
        rf3Var.g = rf3Var.f;
        this.q0 = true;
        oob a = mobVar.a(looper, null);
        this.O = a;
        this.H = new oy6(ic3Var, a, new ow3(this, (byte) 15), yh0VarArr.length);
        this.I = new w47(this, ic3Var, a, cn8Var, pc3Var);
        ktf ktfVar = new ktf((byte) 2);
        this.n = ktfVar;
        Looper p = ktfVar.p();
        this.r = p;
        oob a2 = mobVar.a(p, this);
        this.h = a2;
        this.Q = new g10(context, p, this);
        a2.c(35, new pmc() {
            @Override
            public final void b(long j2, long j3, or4 or4Var, MediaFormat mediaFormat) {
                pmcVar.b(j2, j3, or4Var, mediaFormat);
                h94.this.b(j2, j3, or4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new a94(this)).b();
    }

    public static Pair S(uzb uzbVar, g94 g94Var, boolean z, int i, boolean z2, tzb tzbVar, rzb rzbVar) {
        uzb uzbVar2;
        int T;
        uzb uzbVar3 = g94Var.a;
        if (!uzbVar.p()) {
            if (uzbVar3.p()) {
                uzbVar2 = uzbVar;
            } else {
                uzbVar2 = uzbVar3;
            }
            try {
                Pair i2 = uzbVar2.i(tzbVar, rzbVar, g94Var.b, g94Var.c);
                if (!uzbVar.equals(uzbVar2)) {
                    if (uzbVar.b(i2.first) != -1) {
                        if (uzbVar2.g(i2.first, rzbVar).f && uzbVar2.m(rzbVar.c, tzbVar, 0L).m == uzbVar2.b(i2.first)) {
                            return uzbVar.i(tzbVar, rzbVar, uzbVar.g(i2.first, rzbVar).c, g94Var.c);
                        }
                    } else if (z && (T = T(tzbVar, rzbVar, i, z2, i2.first, uzbVar2, uzbVar)) != -1) {
                        return uzbVar.i(tzbVar, rzbVar, T, -9223372036854775807L);
                    } else {
                        return null;
                    }
                }
                return i2;
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return null;
    }

    public static int T(tzb tzbVar, rzb rzbVar, int i, boolean z, Object obj, uzb uzbVar, uzb uzbVar2) {
        tzb tzbVar2 = tzbVar;
        uzb uzbVar3 = uzbVar;
        Object obj2 = uzbVar3.m(uzbVar3.g(obj, rzbVar).c, tzbVar, 0L).a;
        for (int i2 = 0; i2 < uzbVar2.o(); i2++) {
            if (uzbVar2.m(i2, tzbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = uzbVar3.b(obj);
        int h = uzbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            uzb uzbVar4 = uzbVar3;
            int d = uzbVar4.d(b, rzbVar, tzbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = uzbVar2.b(uzbVar4.l(d));
            i4++;
            uzbVar3 = uzbVar4;
            b = d;
            tzbVar2 = tzbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return uzbVar2.f(i3, rzbVar, false).c;
    }

    public static boolean y(my6 my6Var) {
        c0a[] c0aVarArr;
        long g;
        if (my6Var != null) {
            try {
                zp6 zp6Var = my6Var.a;
                if (!my6Var.e) {
                    zp6Var.j();
                } else {
                    for (c0a c0aVar : my6Var.c) {
                        if (c0aVar != null) {
                            c0aVar.f();
                        }
                    }
                }
                if (!my6Var.e) {
                    g = 0;
                } else {
                    g = zp6Var.g();
                }
                if (g != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, j47 j47Var) {
        oy6 oy6Var = this.H;
        my6 my6Var = oy6Var.k[i];
        if (my6Var != null && my6Var.g.a.equals(j47Var)) {
            return this.a[i].h(oy6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        j94[] j94VarArr;
        if (z && i != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.U;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            if (z3) {
                i2 = 4;
            } else {
                i2 = 0;
            }
        }
        hm8 hm8Var = this.Y;
        if (hm8Var.l != z2 || hm8Var.n != i2 || hm8Var.m != i3) {
            this.Y = hm8Var.e(i3, i2, z2);
            D0(false, false);
            oy6 oy6Var = this.H;
            for (my6 my6Var = oy6Var.i; my6Var != null; my6Var = my6Var.m) {
                for (j94 j94Var : (j94[]) my6Var.o.d) {
                    if (j94Var != null) {
                        j94Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                hm8 hm8Var2 = this.Y;
                if (hm8Var2.p) {
                    this.Y = hm8Var2.i(false);
                }
                oy6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            oob oobVar = this.h;
            if (i4 == 3) {
                ke3 ke3Var = this.y;
                ke3Var.b = true;
                ((ug2) ke3Var.c).b();
                u0();
                oobVar.h(2);
            } else if (i4 == 2) {
                oobVar.h(2);
            }
        }
    }

    public final boolean B() {
        my6 my6Var = this.H.i;
        long j = my6Var.g.e;
        if (my6Var.e) {
            if (j == -9223372036854775807L || this.Y.s < j || !s0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B0() {
        long j;
        long j2;
        long max;
        long j3;
        float f;
        long j4;
        my6 my6Var = this.H.i;
        if (my6Var != null) {
            if (my6Var.e) {
                j = my6Var.a.n();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!my6Var.g()) {
                    this.H.s(my6Var);
                    f();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    hm8 hm8Var = this.Y;
                    this.Y = x(hm8Var.b, j, hm8Var.c, j, true, 5);
                }
            } else {
                ke3 ke3Var = this.y;
                boolean z = z();
                ug2 ug2Var = (ug2) ke3Var.c;
                yh0 yh0Var = (yh0) ke3Var.e;
                if (yh0Var != null && !yh0Var.n() && ((!z || ((yh0) ke3Var.e).n == 2) && (((yh0) ke3Var.e).o() || (!z && !((yh0) ke3Var.e).m())))) {
                    yq6 yq6Var = (yq6) ke3Var.f;
                    yq6Var.getClass();
                    long k = yq6Var.k();
                    if (ke3Var.a) {
                        if (k < ug2Var.k()) {
                            if (ug2Var.c) {
                                ug2Var.a(ug2Var.k());
                                ug2Var.c = false;
                            }
                        } else {
                            ke3Var.a = false;
                            if (ke3Var.b) {
                                ug2Var.b();
                            }
                        }
                    }
                    ug2Var.a(k);
                    im8 j5 = yq6Var.j();
                    if (!j5.equals((im8) ug2Var.e)) {
                        ug2Var.c(j5);
                        ((h94) ke3Var.d).h.c(16, j5).b();
                    }
                } else {
                    ke3Var.a = true;
                    if (ke3Var.b) {
                        ug2Var.b();
                    }
                }
                long k2 = ke3Var.k();
                this.n0 = k2;
                long j6 = k2 - my6Var.p;
                long j7 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    hm8 hm8Var2 = this.Y;
                    hm8Var2.a.b(hm8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        lec.d();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        lec.d();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.l()) {
                    boolean z2 = !this.Z.d;
                    hm8 hm8Var3 = this.Y;
                    this.Y = x(hm8Var3.b, j6, hm8Var3.c, j6, z2, 6);
                } else {
                    hm8 hm8Var4 = this.Y;
                    hm8Var4.s = j6;
                    hm8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            hm8 hm8Var5 = this.Y;
            hm8Var5.r = n(hm8Var5.q);
            hm8 hm8Var6 = this.Y;
            if (hm8Var6.l && hm8Var6.e == 3 && t0(hm8Var6.a, hm8Var6.b)) {
                hm8 hm8Var7 = this.Y;
                float f2 = 1.0f;
                if (hm8Var7.o.a == 1.0f) {
                    he3 he3Var = this.J;
                    long k3 = k(hm8Var7.a, hm8Var7.b.a, hm8Var7.s);
                    long j8 = this.Y.r;
                    if (he3Var.c != -9223372036854775807L) {
                        long j9 = k3 - j8;
                        if (he3Var.m == -9223372036854775807L) {
                            he3Var.m = j9;
                            he3Var.n = 0L;
                        } else {
                            he3Var.m = Math.max(j9, (((float) j9) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            he3Var.n = (9.999871E-4f * ((float) Math.abs(j9 - max))) + (((float) he3Var.n) * 0.999f);
                        }
                        if (he3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - he3Var.l < 1000) {
                                f2 = he3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        he3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (he3Var.n * 3) + he3Var.m;
                        if (he3Var.h > j10) {
                            float T = (float) dkc.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j10, he3Var.e, he3Var.h - (((he3Var.k - 1.0f) * T) + ((he3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j11 = jArr[i];
                                if (j11 > j4) {
                                    j4 = j11;
                                }
                            }
                            he3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = dkc.j(k3 - (Math.max(0.0f, he3Var.k - 1.0f) / 1.0E-7f), he3Var.h, j10);
                            he3Var.h = j4;
                            long j12 = he3Var.g;
                            if (j12 != -9223372036854775807L && j4 > j12) {
                                he3Var.h = j12;
                                j4 = j12;
                            }
                        }
                        long j13 = k3 - j4;
                        if (Math.abs(j13) < he3Var.a) {
                            he3Var.k = 1.0f;
                        } else {
                            f2 = dkc.h((f * ((float) j13)) + 1.0f, he3Var.j, he3Var.i);
                            he3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        im8 im8Var = new im8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(im8Var);
                        w(this.Y.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long g;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.H.l)) {
            c = false;
        } else {
            my6 my6Var = this.H.l;
            if (!my6Var.e) {
                g = 0;
            } else {
                g = my6Var.a.g();
            }
            long n = n(g);
            my6 my6Var2 = this.H.i;
            if (t0(this.Y.a, my6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            cn8 cn8Var = this.L;
            uzb uzbVar = this.Y.a;
            j47 j47Var = my6Var.g.a;
            float f = this.y.j().a;
            boolean z4 = this.Y.l;
            ve6 ve6Var = new ve6(cn8Var, uzbVar, j47Var, n, f, this.d0, j);
            c = this.f.c(ve6Var);
            my6 my6Var3 = this.H.i;
            if (!c && my6Var3.e && n < 500000 && this.x > 0) {
                my6Var3.a.l(this.Y.s);
                c = this.f.c(ve6Var);
            }
        }
        this.f0 = c;
        if (c) {
            my6 my6Var4 = this.H.l;
            my6Var4.getClass();
            mf6 mf6Var = new mf6();
            mf6Var.a = this.n0 - my6Var4.p;
            float f2 = this.y.j().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            u4f.f(z);
            mf6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            u4f.f(z2);
            mf6Var.c = j2;
            nf6 nf6Var = new nf6(mf6Var);
            if (my6Var4.m == null) {
                z3 = true;
            }
            u4f.p(z3);
            my6Var4.a.r(nf6Var);
        }
        x0();
    }

    public final void C0(uzb uzbVar, j47 j47Var, uzb uzbVar2, j47 j47Var2, long j, boolean z) {
        Object obj;
        im8 im8Var;
        boolean t0 = t0(uzbVar, j47Var);
        Object obj2 = j47Var.a;
        if (!t0) {
            if (j47Var.c()) {
                im8Var = im8.d;
            } else {
                im8Var = this.Y.o;
            }
            ke3 ke3Var = this.y;
            if (!ke3Var.j().equals(im8Var)) {
                this.h.g(16);
                ke3Var.c(im8Var);
                w(this.Y.o, im8Var.a, false, false);
                return;
            }
            return;
        }
        rzb rzbVar = this.w;
        int i = uzbVar.g(obj2, rzbVar).c;
        tzb tzbVar = this.s;
        uzbVar.n(i, tzbVar);
        nx6 nx6Var = tzbVar.i;
        String str = dkc.a;
        he3 he3Var = this.J;
        he3Var.getClass();
        he3Var.c = dkc.T(nx6Var.a);
        he3Var.f = dkc.T(nx6Var.b);
        he3Var.g = dkc.T(nx6Var.c);
        float f = nx6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        he3Var.j = f;
        float f2 = nx6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        he3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            he3Var.c = -9223372036854775807L;
        }
        he3Var.a();
        if (j != -9223372036854775807L) {
            he3Var.d = k(uzbVar, obj2, j);
            he3Var.a();
            return;
        }
        Object obj3 = tzbVar.a;
        if (!uzbVar2.p()) {
            obj = uzbVar2.m(uzbVar2.g(j47Var2.a, rzbVar).c, tzbVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        he3Var.d = -9223372036854775807L;
        he3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        oy6 oy6Var = this.H;
        oy6Var.p();
        my6 my6Var = oy6Var.m;
        if (my6Var != null) {
            zp6 zp6Var = my6Var.a;
            if ((!my6Var.d || my6Var.e) && !zp6Var.e()) {
                uzb uzbVar = this.Y.a;
                if (my6Var.e) {
                    zp6Var.s();
                }
                for (ie3 ie3Var : this.f.o.values()) {
                    if (ie3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!my6Var.d) {
                    long j = my6Var.g.b;
                    my6Var.d = true;
                    zp6Var.o(this, j);
                    return;
                }
                mf6 mf6Var = new mf6();
                mf6Var.a = this.n0 - my6Var.p;
                float f = this.y.j().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                u4f.f(z);
                mf6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                u4f.f(z2);
                mf6Var.c = j2;
                nf6 nf6Var = new nf6(mf6Var);
                if (my6Var.m != null) {
                    z3 = false;
                }
                u4f.p(z3);
                zp6Var.r(nf6Var);
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        long j;
        this.d0 = z;
        if (z && !z2) {
            this.F.getClass();
            j = SystemClock.elapsedRealtime();
        } else {
            j = -9223372036854775807L;
        }
        this.e0 = j;
    }

    public final void E(int i) {
        boolean z;
        boolean z2;
        e94 e94Var = this.Z;
        hm8 hm8Var = this.Y;
        boolean z3 = e94Var.a;
        if (e94Var.b != hm8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        e94Var.a = z4;
        e94Var.b = hm8Var;
        if (z4) {
            if (!hm8Var.a.p()) {
                hm8 hm8Var2 = this.Y;
                if (hm8Var2.a.b(hm8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                hm8 hm8Var3 = this.Y;
                u4f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", hm8Var3.b.a, hm8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            e94 e94Var2 = this.Z;
            x84 x84Var = this.G.b;
            x84Var.j.e(new h24(x84Var, e94Var2, (byte) 8));
            this.Z = new e94(this.Y);
        }
    }

    public final void F(int i) {
        rh9 rh9Var = this.a[i];
        try {
            my6 my6Var = this.H.i;
            my6Var.getClass();
            yh0 d = rh9Var.d(my6Var);
            d.getClass();
            c0a c0aVar = d.r;
            c0aVar.getClass();
            c0aVar.f();
        } catch (IOException | RuntimeException e) {
            byte b = rh9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            v9c v9cVar = this.H.i.o;
            vnd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(or4.c(((j94[]) v9cVar.d)[i].n())), e);
            v9c v9cVar2 = new v9c((qh9[]) ((qh9[]) v9cVar.c).clone(), (j94[]) ((j94[]) v9cVar.d).clone(), (x9c) v9cVar.e, (yx4) v9cVar.f);
            ((qh9[]) v9cVar2.c)[i] = null;
            ((j94[]) v9cVar2.d)[i] = null;
            g(i);
            my6 my6Var2 = this.H.i;
            my6Var2.a(v9cVar2, this.Y.s, false, new boolean[my6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new y84(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(d94 d94Var) {
        boolean z;
        uzb b;
        this.Z.a(1);
        int i = d94Var.a;
        int i2 = d94Var.b;
        int i3 = d94Var.c;
        zra zraVar = d94Var.d;
        w47 w47Var = this.I;
        ArrayList arrayList = w47Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        w47Var.k = zraVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((v47) arrayList.get(min)).d;
            dkc.S(i, i2, i3, arrayList);
            while (min <= max) {
                v47 v47Var = (v47) arrayList.get(min);
                v47Var.d = i4;
                i4 += v47Var.a.o.e.o();
                min++;
            }
            b = w47Var.b();
        } else {
            b = w47Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        je3 je3Var = this.f;
        ConcurrentHashMap concurrentHashMap = je3Var.o;
        long id = Thread.currentThread().getId();
        long j = je3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        u4f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        je3Var.p = id;
        cn8 cn8Var = this.L;
        ie3 ie3Var = (ie3) concurrentHashMap.get(cn8Var);
        if (ie3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(cn8Var, obj);
        } else {
            ie3Var.a++;
        }
        ie3 ie3Var2 = (ie3) concurrentHashMap.get(cn8Var);
        ie3Var2.getClass();
        Integer num = (Integer) je3Var.n.get(cn8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        ie3Var2.c = i;
        ie3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        hm8 hm8Var = this.Y;
        boolean z2 = hm8Var.l;
        A0(this.Q.c(hm8Var.e, z2), hm8Var.n, hm8Var.m, z2);
        w47 w47Var = this.I;
        ArrayList arrayList = w47Var.c;
        u4f.p(!w47Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            v47 v47Var = (v47) arrayList.get(i3);
            w47Var.e(v47Var);
            w47Var.h.add(v47Var);
        }
        w47Var.l = true;
        this.h.h(2);
    }

    public final void K(ot2 ot2Var) {
        awa awaVar;
        try {
            O(true, false, true, false);
            L();
            je3 je3Var = this.f;
            cn8 cn8Var = this.L;
            ConcurrentHashMap concurrentHashMap = je3Var.o;
            ie3 ie3Var = (ie3) concurrentHashMap.get(cn8Var);
            if (ie3Var != null) {
                int i = ie3Var.a - 1;
                ie3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(cn8Var);
                    je3Var.d();
                }
            }
            if (je3Var.o.isEmpty()) {
                je3Var.p = -1L;
            }
            g10 g10Var = this.Q;
            g10Var.c = null;
            g10Var.a();
            g10Var.b(0);
            rf3 rf3Var = this.d;
            if (rf3Var.h != null) {
                u4f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(rf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (awaVar = rf3Var.i) != null) {
                awaVar.e();
                rf3Var.i = null;
            }
            rf3Var.a = null;
            rf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            ot2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            yh0 yh0Var = this.b[i];
            synchronized (yh0Var.a) {
                yh0Var.J = null;
            }
            rh9 rh9Var = this.a[i];
            yh0 yh0Var2 = rh9Var.a;
            boolean z2 = true;
            if (yh0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
            yh0Var2.t();
            rh9Var.e = false;
            yh0 yh0Var3 = rh9Var.c;
            if (yh0Var3 != null) {
                if (yh0Var3.n != 0) {
                    z2 = false;
                }
                u4f.p(z2);
                yh0Var3.t();
                rh9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, zra zraVar) {
        boolean z = true;
        this.Z.a(1);
        w47 w47Var = this.I;
        w47Var.getClass();
        if (i < 0 || i > i2 || i2 > w47Var.c.size()) {
            z = false;
        }
        u4f.f(z);
        w47Var.k = zraVar;
        w47Var.f(i, i2);
        u(w47Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h94.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h94.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        my6 my6Var = this.H.i;
        if (my6Var != null && my6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        oy6 oy6Var;
        long j2;
        rh9[] rh9VarArr;
        j94[] j94VarArr;
        my6 my6Var = this.H.i;
        if (my6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = my6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((ug2) this.y.c).a(j3);
        for (rh9 rh9Var : this.a) {
            long j4 = this.n0;
            yh0 d = rh9Var.d(my6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (my6 my6Var2 = oy6Var.i; my6Var2 != null; my6Var2 = my6Var2.m) {
            for (j94 j94Var : (j94[]) my6Var2.o.d) {
                if (j94Var != null) {
                    j94Var.s();
                }
            }
        }
    }

    public final void R(uzb uzbVar, uzb uzbVar2) {
        if (uzbVar.p() && uzbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            gu2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        rh9[] rh9VarArr;
        my6 my6Var;
        long j2;
        boolean z = this.M;
        long j3 = 1000;
        long j4 = x0;
        if (!z) {
            if (this.U) {
                this.T.getClass();
            } else {
                if (this.Y.e != 3 || s0()) {
                    j3 = j4;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + j3);
            }
        }
        if (this.Y.e != 3) {
            j3 = j4;
        }
        for (rh9 rh9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            yh0 yh0Var = rh9Var.c;
            yh0 yh0Var2 = rh9Var.a;
            if (rh9.k(yh0Var2)) {
                j2 = yh0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (yh0Var != null && yh0Var.n != 0) {
                j2 = Math.min(j2, yh0Var.g(j5, j6));
            }
            j3 = Math.min(j3, dkc.i0(j2));
        }
        if (this.Y.m()) {
            my6 my6Var2 = this.H.i;
            if (my6Var2 != null) {
                my6Var = my6Var2.m;
            } else {
                my6Var = null;
            }
            if (my6Var != null) {
                if ((((float) dkc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) my6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        j47 j47Var = this.H.i.g.a;
        long X = X(j47Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            hm8 hm8Var = this.Y;
            this.Y = x(j47Var, X, hm8Var.c, hm8Var.d, z, 5);
        }
    }

    public final void W(defpackage.g94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h94.W(g94):void");
    }

    public final long X(j47 j47Var, long j, boolean z, boolean z2) {
        oy6 oy6Var;
        rh9[] rh9VarArr;
        boolean z3;
        rh9[] rh9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        my6 my6Var = this.H.i;
        my6 my6Var2 = my6Var;
        while (my6Var2 != null && !j47Var.equals(my6Var2.g.a)) {
            my6Var2 = my6Var2.m;
        }
        if (z || my6Var != my6Var2 || (my6Var2 != null && my6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (my6Var2 != null) {
                while (true) {
                    oy6Var = this.H;
                    if (oy6Var.i == my6Var2) {
                        break;
                    }
                    oy6Var.a();
                }
                oy6Var.s(my6Var2);
                my6Var2.p = 1000000000000L;
                u4f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(my6Var2);
            }
        }
        f();
        if (this.U) {
            for (rh9 rh9Var : this.a) {
                if (rh9Var.j() && ((b = rh9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        oy6 oy6Var2 = this.H;
        if (my6Var2 != null) {
            oy6Var2.s(my6Var2);
            if (!my6Var2.e) {
                my6Var2.g = my6Var2.g.b(j, -9223372036854775807L);
            } else if (my6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && my6Var2.g.a.equals(this.Y.b)) {
                        long j2 = my6Var2.p + j;
                        boolean z5 = true;
                        for (rh9 rh9Var2 : this.a) {
                            if (rh9Var2.j()) {
                                yh0 d = rh9Var2.d(my6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            zp6 zp6Var = my6Var2.a;
                            long j3 = this.Y.s;
                            d6a d6aVar = d6a.e;
                            if (zp6Var.h(j3, d6aVar) == my6Var2.a.h(j, d6aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = my6Var2.a.k(j);
                my6Var2.a.l(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            oy6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(gn8 gn8Var) {
        gn8Var.getClass();
        oob oobVar = this.h;
        if (gn8Var.e == this.r) {
            synchronized (gn8Var) {
            }
            try {
                gn8Var.a.d(gn8Var.c, gn8Var.d);
                gn8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                oobVar.h(2);
                return;
            } catch (Throwable th) {
                gn8Var.a(true);
                throw th;
            }
        }
        oobVar.c(15, gn8Var).b();
    }

    public final void Z(gn8 gn8Var) {
        Looper looper = gn8Var.e;
        if (!looper.getThread().isAlive()) {
            vnd.f("TAG", "Trying to send message on a dead thread.");
            gn8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new dy3(this, gn8Var));
    }

    @Override
    public final void a(ly6 ly6Var) {
        this.h.c(8, ly6Var).b();
    }

    public final void a0(my6 my6Var) {
        for (int i = 0; i < this.a.length; i++) {
            my6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, or4 or4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.t00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h94.b0(t00, boolean):void");
    }

    public final void c(c94 c94Var, int i) {
        this.Z.a(1);
        w47 w47Var = this.I;
        if (i == -1) {
            i = w47Var.c.size();
        }
        u(w47Var.a(i, c94Var.a, c94Var.b), false);
    }

    public final void c0(int i) {
        rh9[] rh9VarArr;
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            byte b = yh0Var.b;
            if (b == 1 || b == 2) {
                yh0Var.d(10, Integer.valueOf(i));
                yh0 yh0Var2 = rh9Var.c;
                if (yh0Var2 != null) {
                    yh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        rh9[] rh9VarArr;
        h2a h2aVar;
        for (rh9 rh9Var : this.a) {
            if (this.U) {
                h2aVar = this.T;
            } else {
                h2aVar = null;
            }
            rh9Var.a.d(18, h2aVar);
            yh0 yh0Var = rh9Var.c;
            if (yh0Var != null) {
                yh0Var.d(18, h2aVar);
            }
        }
    }

    public final void d0(boolean z, ot2 ot2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (rh9 rh9Var : this.a) {
                    rh9Var.n();
                }
            }
        }
        if (ot2Var != null) {
            ot2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (rh9 rh9Var : this.a) {
                if (rh9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(a94 a94Var) {
        rh9[] rh9VarArr;
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            if (yh0Var.b == 4) {
                yh0Var.d(23, a94Var);
                yh0 yh0Var2 = rh9Var.c;
                if (yh0Var2 != null) {
                    yh0Var2.d(23, a94Var);
                }
            }
        }
    }

    public final void f() {
        rh9[] rh9VarArr;
        boolean z;
        yh0 yh0Var;
        if (this.P && e()) {
            for (rh9 rh9Var : this.a) {
                int c = rh9Var.c();
                ke3 ke3Var = this.y;
                if (rh9Var.g()) {
                    byte b = rh9Var.d;
                    byte b2 = 1;
                    if (b != 5 && b != 2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            yh0Var = rh9Var.a;
                        } catch (RuntimeException e) {
                            vnd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        yh0Var = rh9Var.c;
                        yh0Var.getClass();
                    }
                    rh9Var.a(yh0Var, ke3Var);
                    try {
                        rh9Var.l(z);
                    } catch (RuntimeException e2) {
                        vnd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    rh9Var.d = b2;
                }
                this.l0 -= c - rh9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(c94 c94Var) {
        this.Z.a(1);
        int i = c94Var.c;
        zra zraVar = c94Var.b;
        ArrayList arrayList = c94Var.a;
        if (i != -1) {
            this.m0 = new g94(new ln8(arrayList, zraVar), c94Var.c, c94Var.d);
        }
        w47 w47Var = this.I;
        ArrayList arrayList2 = w47Var.c;
        w47Var.f(0, arrayList2.size());
        u(w47Var.a(arrayList2.size(), arrayList, zraVar), false);
    }

    public final void g(int i) {
        rh9[] rh9VarArr = this.a;
        int c = rh9VarArr[i].c();
        rh9 rh9Var = rh9VarArr[i];
        yh0 yh0Var = rh9Var.a;
        ke3 ke3Var = this.y;
        rh9Var.a(yh0Var, ke3Var);
        yh0 yh0Var2 = rh9Var.c;
        if (yh0Var2 != null) {
            byte b = rh9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            rh9Var.a(yh0Var2, ke3Var);
            rh9Var.l(false);
            if (z) {
                yh0 yh0Var3 = rh9Var.a;
                yh0Var2.getClass();
                yh0Var2.d(17, yh0Var3);
            }
        }
        rh9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h94.h():void");
    }

    public final void h0(im8 im8Var) {
        this.h.g(16);
        ke3 ke3Var = this.y;
        ke3Var.c(im8Var);
        im8 j = ke3Var.j();
        w(j, j.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        oob oobVar;
        int i2;
        my6 my6Var;
        j47 j47Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 1:
                    if (message.arg1 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = message.arg2;
                    this.Z.a(1);
                    A0(this.Q.c(this.Y.e, z), i4 >> 4, i4 & 15, z);
                    break;
                case 2:
                    h();
                    break;
                case 3:
                    W((g94) message.obj);
                    break;
                case 4:
                    h0((im8) message.obj);
                    break;
                case 5:
                    this.S = (d6a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((ot2) message.obj);
                    return true;
                case 8:
                    v((ly6) message.obj);
                    break;
                case 9:
                    r((ly6) message.obj);
                    break;
                case 10:
                    this.d.i((u9c) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    if (message.arg1 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m0(z2);
                    break;
                case 13:
                    if (message.arg1 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    d0(z3, (ot2) message.obj);
                    break;
                case 14:
                    Y((gn8) message.obj);
                    break;
                case 15:
                    Z((gn8) message.obj);
                    break;
                case 16:
                    im8 im8Var = (im8) message.obj;
                    w(im8Var, im8Var.a, true, false);
                    break;
                case 17:
                    f0((c94) message.obj);
                    break;
                case 18:
                    c((c94) message.obj, message.arg1);
                    break;
                case 19:
                    I((d94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (zra) message.obj);
                    break;
                case 21:
                    n0((zra) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    if (message.arg1 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    g0(z4);
                    break;
                case 24:
                    if (message.arg1 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.R = z5;
                    break;
                case 25:
                    N();
                    V(true);
                    break;
                case 26:
                    N();
                    V(true);
                    break;
                case 27:
                    z0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    i0((l84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (ot2) pair.second);
                    break;
                case 31:
                    t00 t00Var = (t00) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(t00Var, z6);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    o(message.arg1);
                    break;
                case 34:
                    p();
                    break;
                case 35:
                    p0((pmc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    g94 g94Var = this.W;
                    if (g94Var != null) {
                        W(g94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((h2a) message.obj);
                    break;
                case 39:
                    e0((a94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (j84 e) {
            e = e;
            byte b = e.d;
            oy6 oy6Var = this.H;
            if (b == 1 && e.r == null) {
                rh9 rh9Var = this.a[e.f];
                my6 my6Var2 = oy6Var.i;
                while (true) {
                    if (my6Var2 != null) {
                        if (rh9Var.i(my6Var2)) {
                            break;
                        }
                        my6Var2 = my6Var2.m;
                    } else {
                        my6Var2 = oy6Var.d();
                        break;
                    }
                }
                if (my6Var2 != null) {
                    e = e.a(my6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            oob oobVar2 = this.h;
            if (b2 == 1 && (j47Var = e.r) != null && A(i5, j47Var)) {
                this.v0 = true;
                f();
                my6 k = oy6Var.k(i5);
                my6 my6Var3 = oy6Var.i;
                if (my6Var3 != k) {
                    while (my6Var3 != null) {
                        my6 my6Var4 = my6Var3.m;
                        if (my6Var4 == k) {
                            break;
                        }
                        my6Var3 = my6Var4;
                    }
                }
                oy6Var.s(my6Var3);
                if (this.Y.e != 4) {
                    C();
                    oobVar2.h(2);
                }
            } else {
                j84 j84Var = this.r0;
                if (j84Var != null) {
                    j84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && oy6Var.i != oy6Var.f()) {
                    my6 my6Var5 = oy6Var.i;
                    while (true) {
                        if (my6Var5 != null) {
                            if (my6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            my6Var5 = my6Var5.m;
                        } else {
                            my6Var5 = oy6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        my6Var = oy6Var.i;
                        if (my6Var == my6Var5) {
                            break;
                        }
                        oy6Var.a();
                    }
                    u4f.k(my6Var);
                    E(message.what);
                    ny6 ny6Var = my6Var.g;
                    j47 j47Var2 = ny6Var.a;
                    long j = ny6Var.b;
                    oobVar = oobVar2;
                    this.Y = x(j47Var2, j, ny6Var.d, j, true, 0);
                } else {
                    oobVar = oobVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    vnd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    nob c = oobVar.c(25, e);
                    Handler handler = oobVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    vnd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (RuntimeException e2) {
            j84 j84Var2 = new j84(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1004);
            vnd.d("ExoPlayerImplInternal", "Playback error", j84Var2);
            v0(true, false);
            this.Y = this.Y.f(j84Var2);
        } catch (ni0 e3) {
            s(e3, 1002);
        } catch (o93 e4) {
            s(e4, e4.a);
        } catch (pt3 e5) {
            s(e5, e5.a);
        } catch (u48 e6) {
            boolean z7 = e6.a;
            byte b3 = e6.b;
            if (b3 == 1) {
                if (z7) {
                    i = 3001;
                } else {
                    i = 3003;
                }
            } else {
                if (b3 == 4) {
                    if (z7) {
                        i = 3002;
                    } else {
                        i = 3004;
                    }
                }
                s(e6, i3);
            }
            i3 = i;
            s(e6, i3);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(my6 my6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        rh9 rh9Var = this.a[i];
        boolean j2 = rh9Var.j();
        yh0 yh0Var = rh9Var.a;
        if (!j2) {
            if (my6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            v9c v9cVar = my6Var.o;
            qh9 qh9Var = ((qh9[]) v9cVar.c)[i];
            j94 j94Var = ((j94[]) v9cVar.d)[i];
            if (s0() && this.Y.e == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.l0++;
            c0a c0aVar = my6Var.c[i];
            long j3 = my6Var.p;
            j47 j47Var = my6Var.g.a;
            yh0 yh0Var2 = rh9Var.c;
            if (j94Var != null) {
                i2 = j94Var.length();
            } else {
                i2 = 0;
            }
            or4[] or4VarArr = new or4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                j94Var.getClass();
                or4VarArr[i3] = j94Var.i(i3);
            }
            byte b = rh9Var.d;
            ke3 ke3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                rh9Var.f = true;
                yh0Var2.getClass();
                if (yh0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                u4f.p(z6);
                yh0Var2.d = qh9Var;
                yh0Var2.H = j47Var;
                yh0Var2.n = (byte) 1;
                yh0Var2.r(z4, z2);
                yh0Var2.C(or4VarArr, c0aVar, j, j3, j47Var);
                yh0Var2.D(j, z4, true);
                ke3Var.f(yh0Var2);
            } else {
                rh9Var.e = true;
                if (yh0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                u4f.p(z5);
                yh0Var.d = qh9Var;
                yh0Var.H = j47Var;
                yh0Var.n = (byte) 1;
                yh0Var.r(z4, z2);
                yh0Var.C(or4VarArr, c0aVar, j, j3, j47Var);
                yh0Var.D(j, z4, true);
                ke3Var.f(yh0Var);
            }
            b94 b94Var = new b94(this);
            yh0 d = rh9Var.d(my6Var);
            d.getClass();
            d.d(11, b94Var);
            if (z3 && z2) {
                rh9Var.p();
            }
        }
    }

    public final void i0(l84 l84Var) {
        this.t0 = l84Var;
        uzb uzbVar = this.Y.a;
        oy6 oy6Var = this.H;
        oy6Var.getClass();
        l84Var.getClass();
        if (!oy6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < oy6Var.q.size(); i++) {
                ((my6) oy6Var.q.get(i)).i();
            }
            oy6Var.q = arrayList;
            oy6Var.m = null;
            oy6Var.p();
        }
    }

    public final void j(long j, boolean[] zArr) {
        rh9[] rh9VarArr;
        h94 h94Var;
        long j2;
        u4f.p(!z());
        my6 d = this.H.d();
        v9c v9cVar = d.o;
        int i = 0;
        while (true) {
            rh9VarArr = this.a;
            if (i >= rh9VarArr.length) {
                break;
            }
            if (!v9cVar.q(i)) {
                rh9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < rh9VarArr.length) {
            if (v9cVar.q(i2) && !rh9VarArr[i2].i(d)) {
                h94Var = this;
                j2 = j;
                h94Var.i(d, i2, zArr[i2], j2);
            } else {
                h94Var = this;
                j2 = j;
            }
            i2++;
            this = h94Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        uzb uzbVar = this.Y.a;
        oy6 oy6Var = this.H;
        oy6Var.g = i;
        int w = oy6Var.w(uzbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(uzb uzbVar, Object obj, long j) {
        rzb rzbVar = this.w;
        int i = uzbVar.g(obj, rzbVar).c;
        tzb tzbVar = this.s;
        uzbVar.n(i, tzbVar);
        if (tzbVar.e == -9223372036854775807L || !tzbVar.a() || !tzbVar.h) {
            return -9223372036854775807L;
        }
        return dkc.T(dkc.E(tzbVar.f) - tzbVar.e) - (j + rzbVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            g94 g94Var = this.W;
            oob oobVar = this.h;
            if (g94Var != null && this.V && !oobVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new kn3(this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            oobVar.g(37);
            g94 g94Var2 = this.W;
            if (g94Var2 != null) {
                W(g94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(uzb uzbVar) {
        long j = 0;
        if (uzbVar.p()) {
            return Pair.create(hm8.u, 0L);
        }
        int a = uzbVar.a(this.h0);
        Pair i = uzbVar.i(this.s, this.w, a, -9223372036854775807L);
        j47 u = this.H.u(this.Y, uzbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            rzb rzbVar = this.w;
            uzbVar.g(obj, rzbVar);
            if (u.c == rzbVar.e(u.b)) {
                ga gaVar = ga.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(h2a h2aVar) {
        this.T = h2aVar;
        d();
    }

    public final long m(my6 my6Var, int i) {
        if (my6Var == null) {
            return 0L;
        }
        if (my6Var.e) {
            rh9[] rh9VarArr = this.a;
            if (rh9VarArr[i].i(my6Var)) {
                yh0 d = rh9VarArr[i].d(my6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return my6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        uzb uzbVar = this.Y.a;
        oy6 oy6Var = this.H;
        oy6Var.h = z;
        int w = oy6Var.w(uzbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        my6 my6Var = this.H.l;
        if (my6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - my6Var.p));
    }

    public final void n0(zra zraVar) {
        this.Z.a(1);
        w47 w47Var = this.I;
        int size = w47Var.c.size();
        if (zraVar.c() != size) {
            zraVar = zraVar.a().b(0, size);
        }
        w47Var.k = zraVar;
        u(w47Var.b(), false);
    }

    public final void o(int i) {
        hm8 hm8Var = this.Y;
        A0(i, hm8Var.n, hm8Var.m, hm8Var.l);
    }

    public final void o0(int i) {
        hm8 hm8Var = this.Y;
        if (hm8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && hm8Var.p) {
                hm8Var = hm8Var.i(false);
                this.Y = hm8Var;
            }
            this.Y = hm8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(pmc pmcVar) {
        rh9[] rh9VarArr;
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            byte b = yh0Var.b;
            if (b == 2 || b == 4) {
                yh0Var.d(7, pmcVar);
                yh0 yh0Var2 = rh9Var.c;
                if (yh0Var2 != null) {
                    yh0Var2.d(7, pmcVar);
                }
            }
        }
    }

    @Override
    public final void q(nfa nfaVar) {
        this.h.c(9, (ly6) nfaVar).b();
    }

    public final void q0(Object obj, ot2 ot2Var) {
        rh9[] rh9VarArr;
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            if (yh0Var.b == 2) {
                byte b = rh9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    yh0Var.d(1, obj);
                } else {
                    yh0 yh0Var2 = rh9Var.c;
                    yh0Var2.getClass();
                    yh0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (ot2Var != null) {
            ot2Var.e();
        }
    }

    public final void r(ly6 ly6Var) {
        oy6 oy6Var = this.H;
        my6 my6Var = oy6Var.l;
        if (my6Var != null && my6Var.a == ly6Var) {
            oy6Var.r(this.n0);
            C();
            return;
        }
        my6 my6Var2 = oy6Var.m;
        if (my6Var2 != null && my6Var2.a == ly6Var) {
            D();
        }
    }

    public final void r0(float f) {
        rh9[] rh9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            if (yh0Var.b == 1) {
                yh0Var.d(2, Float.valueOf(f2));
                yh0 yh0Var2 = rh9Var.c;
                if (yh0Var2 != null) {
                    yh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        j84 j84Var = new j84(0, iOException, i);
        my6 my6Var = this.H.i;
        if (my6Var != null) {
            j84Var = j84Var.a(my6Var.g.a);
        }
        vnd.d("ExoPlayerImplInternal", "Playback error", j84Var);
        v0(false, false);
        this.Y = this.Y.f(j84Var);
    }

    public final boolean s0() {
        hm8 hm8Var = this.Y;
        if (hm8Var.l && hm8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        j47 j47Var;
        long d;
        my6 my6Var = this.H.l;
        if (my6Var == null) {
            j47Var = this.Y.b;
        } else {
            j47Var = my6Var.g.a;
        }
        boolean equals = this.Y.k.equals(j47Var);
        if (!equals) {
            this.Y = this.Y.c(j47Var);
        }
        hm8 hm8Var = this.Y;
        if (my6Var == null) {
            d = hm8Var.s;
        } else {
            d = my6Var.d();
        }
        hm8Var.q = d;
        hm8 hm8Var2 = this.Y;
        hm8Var2.r = n(hm8Var2.q);
        if ((!equals || z) && my6Var != null && my6Var.e) {
            y0(my6Var.g.a, my6Var.o);
        }
    }

    public final boolean t0(uzb uzbVar, j47 j47Var) {
        if (!j47Var.c() && !uzbVar.p()) {
            int i = uzbVar.g(j47Var.a, this.w).c;
            tzb tzbVar = this.s;
            uzbVar.n(i, tzbVar);
            if (tzbVar.a() && tzbVar.h && tzbVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.uzb r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h94.u(uzb, boolean):void");
    }

    public final void u0() {
        my6 my6Var = this.H.i;
        if (my6Var != null) {
            v9c v9cVar = my6Var.o;
            int i = 0;
            while (true) {
                rh9[] rh9VarArr = this.a;
                if (i < rh9VarArr.length) {
                    if (v9cVar.q(i)) {
                        rh9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(ly6 ly6Var) {
        my6 my6Var;
        h94 h94Var;
        oy6 oy6Var = this.H;
        my6 my6Var2 = oy6Var.l;
        ke3 ke3Var = this.y;
        if (my6Var2 != null && my6Var2.a == ly6Var) {
            my6Var2.getClass();
            if (!my6Var2.e) {
                float f = ke3Var.j().a;
                hm8 hm8Var = this.Y;
                my6Var2.f(f, hm8Var.a, hm8Var.l);
            }
            y0(my6Var2.g.a, my6Var2.o);
            if (my6Var2 == oy6Var.i) {
                Q(my6Var2.g.b, true);
                u4f.p(!z());
                j(oy6Var.d().e(), new boolean[this.a.length]);
                a0(my6Var2);
                hm8 hm8Var2 = this.Y;
                j47 j47Var = hm8Var2.b;
                long j = my6Var2.g.b;
                h94Var = this;
                h94Var.Y = x(j47Var, j, hm8Var2.c, j, false, 5);
            } else {
                h94Var = this;
            }
            h94Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < oy6Var.q.size()) {
                my6Var = (my6) oy6Var.q.get(i);
                if (my6Var.a == ly6Var) {
                    break;
                }
                i++;
            } else {
                my6Var = null;
                break;
            }
        }
        if (my6Var != null) {
            u4f.p(!my6Var.e);
            float f2 = ke3Var.j().a;
            hm8 hm8Var3 = this.Y;
            my6Var.f(f2, hm8Var3.a, hm8Var3.l);
            my6 my6Var3 = oy6Var.m;
            if (my6Var3 != null && my6Var3.a == ly6Var) {
                D();
            }
        }
    }

    public final void v0(boolean z, boolean z2) {
        boolean z3;
        if (!z && this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        O(z3, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        je3 je3Var = this.f;
        ConcurrentHashMap concurrentHashMap = je3Var.o;
        cn8 cn8Var = this.L;
        ie3 ie3Var = (ie3) concurrentHashMap.get(cn8Var);
        if (ie3Var != null) {
            int i = ie3Var.a - 1;
            ie3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(cn8Var);
                je3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(im8 im8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(im8Var);
        }
        float f2 = im8Var.a;
        my6 my6Var = this.H.i;
        while (true) {
            i = 0;
            if (my6Var == null) {
                break;
            }
            j94[] j94VarArr = (j94[]) my6Var.o.d;
            int length = j94VarArr.length;
            while (i < length) {
                j94 j94Var = j94VarArr[i];
                if (j94Var != null) {
                    j94Var.q(f2);
                }
                i++;
            }
            my6Var = my6Var.m;
        }
        rh9[] rh9VarArr = this.a;
        int length2 = rh9VarArr.length;
        while (i < length2) {
            rh9 rh9Var = rh9VarArr[i];
            float f3 = im8Var.a;
            rh9Var.a.E(f, f3);
            yh0 yh0Var = rh9Var.c;
            if (yh0Var != null) {
                yh0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        rh9[] rh9VarArr;
        ke3 ke3Var = this.y;
        ke3Var.b = false;
        ug2 ug2Var = (ug2) ke3Var.c;
        if (ug2Var.c) {
            ug2Var.a(ug2Var.k());
            ug2Var.c = false;
        }
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.c;
            yh0 yh0Var2 = rh9Var.a;
            if (rh9.k(yh0Var2)) {
                rh9.b(yh0Var2);
            }
            if (yh0Var != null && yh0Var.n != 0) {
                rh9.b(yh0Var);
            }
        }
    }

    public final hm8 x(j47 j47Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        ig9 ig9Var;
        my6 my6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && j47Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        hm8 hm8Var = this.Y;
        m9c m9cVar = hm8Var.h;
        v9c v9cVar = hm8Var.i;
        List list = hm8Var.j;
        if (this.I.l) {
            my6 my6Var2 = this.H.i;
            if (my6Var2 == null) {
                m9cVar = m9c.d;
                v9cVar = this.e;
            } else {
                m9cVar = my6Var2.n;
                v9cVar = my6Var2.o;
            }
            j94[] j94VarArr = (j94[]) v9cVar.d;
            ?? qs5Var = new qs5(4);
            boolean z6 = false;
            for (j94 j94Var : j94VarArr) {
                if (j94Var != null) {
                    rk7 rk7Var = j94Var.i(0).m;
                    if (rk7Var == null) {
                        qs5Var.c(new rk7(new pk7[0]));
                    } else {
                        qs5Var.c(rk7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                ig9Var = qs5Var.f();
            } else {
                ws5 ws5Var = ys5.b;
                ig9Var = ig9.e;
            }
            list = ig9Var;
            if (my6Var2 != null) {
                ny6 ny6Var = my6Var2.g;
                if (ny6Var.d != j2) {
                    my6Var2.g = ny6Var.a(j2);
                }
            }
            rh9[] rh9VarArr = this.a;
            if (!z() && (my6Var = this.H.i) != null) {
                v9c v9cVar2 = my6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < rh9VarArr.length) {
                        if (v9cVar2.q(i2)) {
                            if (rh9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((qh9[]) v9cVar2.c)[i2].a != 0) {
                                z7 = true;
                            }
                        }
                        i2++;
                    } else {
                        z4 = true;
                        break;
                    }
                }
                if (z7 && z4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != this.k0) {
                    this.k0 = z5;
                    if (!z5 && this.Y.p) {
                        this.h.h(2);
                    }
                }
            }
        } else if (!j47Var.equals(hm8Var.b)) {
            m9cVar = m9c.d;
            v9cVar = this.e;
            ws5 ws5Var2 = ys5.b;
            list = ig9.e;
        }
        v9c v9cVar3 = v9cVar;
        List list2 = list;
        m9c m9cVar2 = m9cVar;
        if (z) {
            e94 e94Var = this.Z;
            if (e94Var.d && e94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u4f.f(z3);
            } else {
                e94Var.a = true;
                e94Var.d = true;
                e94Var.e = i;
            }
        }
        hm8 hm8Var2 = this.Y;
        return hm8Var2.d(j47Var, j, j2, j3, n(hm8Var2.q), m9cVar2, v9cVar3, list2);
    }

    public final void x0() {
        boolean z;
        my6 my6Var = this.H.l;
        if (!this.f0 && (my6Var == null || !my6Var.a.e())) {
            z = false;
        } else {
            z = true;
        }
        hm8 hm8Var = this.Y;
        if (z != hm8Var.g) {
            this.Y = hm8Var.b(z);
        }
    }

    public final void y0(defpackage.j47 r9, defpackage.v9c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h94.y0(j47, v9c):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            oy6 oy6Var = this.H;
            if (oy6Var.i != oy6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        w47 w47Var = this.I;
        w47Var.getClass();
        ArrayList arrayList = w47Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        u4f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((v47) arrayList.get(i3)).a.t((tx6) list.get(i3 - i));
        }
        u(w47Var.b(), false);
    }
}

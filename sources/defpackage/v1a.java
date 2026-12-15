package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class v1a implements dcc {
    public boolean C;
    public hs4 D;
    public hs4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final r1a a;
    public final ou3 d;
    public final lu3 e;
    public u1a f;
    public hs4 g;
    public iu3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final gf1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public ccc[] o = new ccc[1000];
    public final kq c = new kq(new gy9((byte) 19));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public v1a(v37 v37Var, ou3 ou3Var, lu3 lu3Var) {
        this.d = ou3Var;
        this.e = lu3Var;
        this.a = new r1a(v37Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        hs4 hs4Var;
        boolean z3;
        int v = v();
        int i = this.x;
        boolean z4 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (i == -1 && this.y != -1 && v() >= this.y) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                if (((t1a) this.c.k(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((hs4Var = this.E) == null || hs4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        iu3 iu3Var = this.h;
        if (iu3Var != null && iu3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        iu3 iu3Var = this.h;
        if (iu3Var != null && iu3Var.e() == 1) {
            hu3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(hs4 hs4Var, qq4 qq4Var) {
        gu3 gu3Var;
        boolean z;
        hs4 hs4Var2;
        hs4 hs4Var3 = this.g;
        if (hs4Var3 == null) {
            z = true;
            gu3Var = null;
        } else {
            gu3Var = hs4Var3.x;
            z = false;
        }
        this.g = hs4Var;
        gu3 gu3Var2 = hs4Var.x;
        ou3 ou3Var = this.d;
        if (ou3Var != null) {
            int o = ou3Var.o(hs4Var);
            gs4 a = hs4Var.a();
            a.W = o;
            hs4Var2 = new hs4(a);
        } else {
            hs4Var2 = hs4Var;
        }
        qq4Var.c = hs4Var2;
        qq4Var.b = this.h;
        if (ou3Var != null) {
            if (z || !Objects.equals(gu3Var, gu3Var2)) {
                iu3 iu3Var = this.h;
                lu3 lu3Var = this.e;
                iu3 c = ou3Var.c(lu3Var, hs4Var);
                this.h = c;
                qq4Var.b = c;
                if (iu3Var != null) {
                    iu3Var.c(lu3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        boolean z;
        long j;
        int w = w(this.s);
        if (this.s != this.p) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            j = this.j[w];
        } else {
            j = this.F;
        }
        return j;
    }

    public final int F(qq4 qq4Var, nc3 nc3Var, int i, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6 = false;
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        gf1 gf1Var = this.b;
        synchronized (this) {
            nc3Var.d = false;
            int v = v();
            int i3 = this.x;
            if (i3 != -1 && v >= i3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.s != this.p) {
                z4 = true;
            } else {
                z4 = false;
            }
            i2 = -5;
            if (z4) {
                if (i3 == -1 && this.y != -1 && v() >= this.y) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5 && !z3) {
                    hs4 hs4Var = ((t1a) this.c.k(v)).a;
                    if (!z2 && hs4Var == this.g) {
                        int w = w(this.s);
                        if (!B(w)) {
                            nc3Var.d = true;
                            i2 = -3;
                        } else {
                            nc3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                nc3Var.addFlag(536870912);
                            }
                            nc3Var.e = this.n[w];
                            gf1Var.a = this.l[w];
                            gf1Var.b = this.k[w];
                            gf1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(hs4Var, qq4Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                hs4 hs4Var2 = this.E;
                if (hs4Var2 == null || (!z2 && hs4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(hs4Var2, qq4Var);
                }
            } else {
                nc3Var.setFlags(4);
                nc3Var.e = Long.MIN_VALUE;
                i2 = -4;
            }
        }
        if (i2 == -4 && !nc3Var.isEndOfStream()) {
            if ((i & 1) != 0) {
                z6 = true;
            }
            if ((i & 4) == 0) {
                r1a r1aVar = this.a;
                gf1 gf1Var2 = this.b;
                if (z6) {
                    r1a.f(r1aVar.e, nc3Var, gf1Var2, r1aVar.c);
                } else {
                    r1aVar.e = r1a.f(r1aVar.e, nc3Var, gf1Var2, r1aVar.c);
                }
            }
            if (!z6) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        boolean z2;
        r1a r1aVar = this.a;
        c01 c01Var = r1aVar.d;
        if (((hk) c01Var.c) != null) {
            v37 v37Var = r1aVar.a;
            synchronized (v37Var) {
                ((af3) v37Var.d).c.z(c01Var);
                c01 c01Var2 = c01Var;
                while (c01Var2 != null) {
                    hk hkVar = (hk) c01Var2.c;
                    hkVar.getClass();
                    v37Var.e0(hkVar);
                    c01Var2 = (c01) c01Var2.d;
                    if (c01Var2 == null || ((hk) c01Var2.c) == null) {
                        c01Var2 = null;
                    }
                }
            }
            c01Var.c = null;
            c01Var.d = null;
        }
        c01 c01Var3 = r1aVar.d;
        int i = r1aVar.b;
        if (((hk) c01Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        k7f.p(z2);
        c01Var3.a = 0L;
        c01Var3.b = i;
        c01 c01Var4 = r1aVar.d;
        r1aVar.e = c01Var4;
        r1aVar.f = c01Var4;
        r1aVar.g = 0L;
        r1aVar.a.u0();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = -1;
        this.y = -1;
        this.A = true;
        this.t = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.z = false;
        kq kqVar = this.c;
        SparseArray sparseArray = (SparseArray) kqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((gy9) kqVar.d).accept(sparseArray.valueAt(i2));
        }
        kqVar.b = -1;
        sparseArray.clear();
        if (z) {
            this.D = null;
            this.E = null;
            this.B = true;
            this.G = true;
        }
    }

    public final synchronized void H() {
        this.s = 0;
        r1a r1aVar = this.a;
        r1aVar.e = r1aVar.d;
    }

    public final synchronized boolean I(int i) {
        H();
        int i2 = this.q;
        if (i < i2 || i > this.p + i2) {
            return false;
        }
        int i3 = this.x;
        if (i3 != -1 && i >= i3) {
            return false;
        }
        int i4 = this.y;
        if (i4 != -1 && i >= i4) {
            return false;
        }
        this.t = Long.MIN_VALUE;
        this.s = i - i2;
        return true;
    }

    public final synchronized boolean J(long j, boolean z) {
        v1a v1aVar;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        v1a v1aVar2;
        long j3;
        int p;
        try {
            try {
                H();
                w = w(this.s);
                long j4 = this.u;
                int i = (j4 > Long.MIN_VALUE ? 1 : (j4 == Long.MIN_VALUE ? 0 : -1));
                j2 = this.w;
                if (i != 0) {
                    try {
                        j2 = Math.min(j2, j4);
                    } catch (Throwable th2) {
                        th = th2;
                        v1aVar = this;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
            try {
                int i2 = this.s;
                int i3 = this.p;
                if (i2 != i3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && j >= this.n[w] && (j <= j2 || z)) {
                    if (this.G) {
                        int i4 = i3 - i2;
                        int i5 = 0;
                        while (true) {
                            if (i5 < i4) {
                                if (this.n[w] >= j) {
                                    i4 = i5;
                                    break;
                                }
                                w++;
                                if (w == this.i) {
                                    w = 0;
                                }
                                i5++;
                            } else if (!z) {
                                i4 = -1;
                            }
                        }
                        int i6 = i4;
                        v1aVar2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        v1aVar2 = this;
                        j3 = j;
                        p = v1aVar2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    v1aVar2.t = j3;
                    v1aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                v1aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            v1aVar = this;
            th = th;
            throw th;
        }
        return false;
    }

    public final synchronized void K(long j) {
        if (j == this.u) {
            return;
        }
        this.u = j;
        this.x = -1;
        this.y = -1;
        if (j != Long.MIN_VALUE && j <= this.w) {
            for (int i = 0; i < this.p; i++) {
                int w = w(i);
                M(this.q + i, this.m[w], this.n[w]);
                if (this.x != -1) {
                    break;
                }
            }
        }
    }

    public final synchronized void L(int i) {
        boolean z;
        if (i >= 0) {
            if (this.s + i <= this.p) {
                z = true;
                k7f.f(z);
                this.s += i;
            }
        }
        z = false;
        k7f.f(z);
        this.s += i;
    }

    public final void M(int i, int i2, long j) {
        boolean z;
        long j2 = this.u;
        if (j2 != Long.MIN_VALUE && this.x == -1) {
            if (j < j2) {
                this.y = -1;
                return;
            }
            int i3 = this.y;
            if (i3 == -1) {
                this.y = i;
                i3 = i;
            }
            int i4 = (i - i3) + 1;
            boolean z2 = false;
            if ((i2 & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((i2 & 536870912) != 0) {
                z2 = true;
            }
            hs4 hs4Var = this.E;
            if (i4 < ((hs4Var == null || (r6 = hs4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.ccc r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1a.a(long, int, int, int, ccc):void");
    }

    @Override
    public final void b(s68 s68Var, int i, int i2) {
        while (i > 0) {
            r1a r1aVar = this.a;
            int c = r1aVar.c(i);
            c01 c01Var = r1aVar.f;
            hk hkVar = (hk) c01Var.c;
            s68Var.k(((int) (r1aVar.g - c01Var.a)) + hkVar.b, c, hkVar.a);
            i -= c;
            long j = r1aVar.g + c;
            r1aVar.g = j;
            c01 c01Var2 = r1aVar.f;
            if (j == c01Var2.b) {
                r1aVar.f = (c01) c01Var2.d;
            }
        }
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        r1a r1aVar = this.a;
        int c = r1aVar.c(i);
        c01 c01Var = r1aVar.f;
        hk hkVar = (hk) c01Var.c;
        int read = u93Var.read(hkVar.a, ((int) (r1aVar.g - c01Var.a)) + hkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = r1aVar.g + read;
        r1aVar.g = j;
        c01 c01Var2 = r1aVar.f;
        if (j == c01Var2.b) {
            r1aVar.f = (c01) c01Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, s68 s68Var) {
        j4c.b(this, s68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(hs4 hs4Var) {
        boolean z;
        String str;
        boolean z2;
        hs4 q = q(hs4Var);
        boolean z3 = false;
        this.C = false;
        this.D = hs4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (((SparseArray) this.c.c).size() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((t1a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((t1a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (tm7.h(str) != 1 && tm7.a(str, str2)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.G = z4 & z2;
                        this.H = false;
                        z3 = true;
                    }
                }
                this.E = q;
                boolean z42 = this.G;
                str = q.t;
                String str22 = q.l;
                if (tm7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        u1a u1aVar = this.f;
        if (u1aVar != null && z3) {
            u1aVar.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.ccc r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1a.h(long, int, long, int, ccc):void");
    }

    public final int i(long j) {
        int i = this.p;
        int w = w(i - 1);
        while (i > this.s && this.n[w] >= j) {
            i--;
            w--;
            if (w == -1) {
                w = this.i - 1;
            }
        }
        return i;
    }

    public final long j(int i) {
        int i2;
        this.v = Math.max(this.v, u(i));
        this.p -= i;
        int i3 = this.q + i;
        this.q = i3;
        int i4 = this.r + i;
        this.r = i4;
        int i5 = this.i;
        if (i4 >= i5) {
            this.r = i4 - i5;
        }
        int i6 = this.s - i;
        this.s = i6;
        int i7 = 0;
        if (i6 < 0) {
            this.s = 0;
        }
        kq kqVar = this.c;
        SparseArray sparseArray = (SparseArray) kqVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((gy9) kqVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = kqVar.b;
            if (i9 > 0) {
                kqVar.b = i9 - 1;
            }
            i7 = i8;
        }
        if (this.p == 0) {
            int i10 = this.r;
            if (i10 == 0) {
                i10 = this.i;
            }
            return this.k[i10 - 1] + this.l[i2];
        }
        return this.k[this.r];
    }

    public final void k(long j, boolean z) {
        Throwable th;
        v1a v1aVar;
        long j2;
        r1a r1aVar = this.a;
        synchronized (this) {
            try {
                try {
                    int i = this.p;
                    j2 = -1;
                    if (i != 0) {
                        long[] jArr = this.n;
                        int i2 = this.r;
                        if (j >= jArr[i2]) {
                            if (z) {
                                try {
                                    int i3 = this.s;
                                    if (i3 != i) {
                                        i = i3 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    v1aVar = this;
                                    throw th;
                                }
                            }
                            int p = p(i2, i, j, false);
                            if (p != -1) {
                                j2 = j(p);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    v1aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        r1aVar.b(j2);
    }

    public final void l() {
        long j;
        r1a r1aVar = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        r1aVar.b(j);
    }

    public final void m(long j) {
        boolean z;
        if (this.p == 0) {
            return;
        }
        if (j > t()) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        o(this.q + i(j));
    }

    public final long n(int i) {
        boolean z;
        int w;
        int z2 = z() - i;
        boolean z3 = false;
        if (z2 >= 0 && z2 <= this.p - this.s) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        int i2 = this.p - z2;
        this.p = i2;
        this.w = Math.max(this.v, u(i2));
        if (z2 == 0 && this.z) {
            z3 = true;
        }
        this.z = z3;
        int i3 = this.x;
        int i4 = -1;
        if (i3 != -1 && i < i3) {
            this.x = -1;
        }
        int i5 = this.y;
        if (i5 != -1 && i < i5) {
            this.y = -1;
        }
        kq kqVar = this.c;
        SparseArray sparseArray = (SparseArray) kqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((gy9) kqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(kqVar.b, sparseArray.size() - 1);
        }
        kqVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        c01 c01Var;
        r1a r1aVar = this.a;
        long n = n(i);
        int i2 = r1aVar.b;
        if (n <= r1aVar.g) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        r1aVar.g = n;
        if (n != 0) {
            c01 c01Var2 = r1aVar.d;
            if (n != c01Var2.a) {
                while (true) {
                    int i3 = (r1aVar.g > c01Var2.b ? 1 : (r1aVar.g == c01Var2.b ? 0 : -1));
                    c01Var = (c01) c01Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    c01Var2 = c01Var;
                }
                c01Var.getClass();
                if (((hk) c01Var.c) != null) {
                    v37 v37Var = r1aVar.a;
                    synchronized (v37Var) {
                        ((af3) v37Var.d).c.z(c01Var);
                        c01 c01Var3 = c01Var;
                        while (c01Var3 != null) {
                            hk hkVar = (hk) c01Var3.c;
                            hkVar.getClass();
                            v37Var.e0(hkVar);
                            c01Var3 = (c01) c01Var3.d;
                            if (c01Var3 == null || ((hk) c01Var3.c) == null) {
                                c01Var3 = null;
                            }
                        }
                    }
                    c01Var.c = null;
                    c01Var.d = null;
                }
                c01 c01Var4 = new c01(c01Var2.b, i2);
                c01Var2.d = c01Var4;
                if (r1aVar.g == c01Var2.b) {
                    c01Var2 = c01Var4;
                }
                r1aVar.f = c01Var2;
                if (r1aVar.e == c01Var) {
                    r1aVar.e = c01Var4;
                    return;
                }
                return;
            }
        }
        r1aVar.a(r1aVar.d);
        c01 c01Var5 = new c01(r1aVar.g, i2);
        r1aVar.d = c01Var5;
        r1aVar.e = c01Var5;
        r1aVar.f = c01Var5;
    }

    public final int p(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (this.n[i] > j ? 1 : (this.n[i] == j ? 0 : -1));
            if (i5 > 0) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (i5 == 0) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public hs4 q(hs4 hs4Var) {
        if (this.I != 0 && hs4Var.y != Long.MAX_VALUE) {
            gs4 a = hs4Var.a();
            a.x = hs4Var.y + this.I;
            return new hs4(a);
        }
        return hs4Var;
    }

    public final synchronized long r() {
        long j;
        if (this.p == 0) {
            j = Long.MIN_VALUE;
        } else {
            j = this.n[this.r];
        }
        return j;
    }

    public final synchronized long s() {
        return this.w;
    }

    public final synchronized long t() {
        return Math.max(this.v, u(this.s));
    }

    public final long u(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int w = w(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.n[w]);
            if ((this.m[w] & 1) != 0) {
                return j;
            }
            w--;
            if (w == -1) {
                w = this.i - 1;
            }
        }
        return j;
    }

    public final int v() {
        return this.q + this.s;
    }

    public final int w(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        if (i2 < i3) {
            return i2;
        }
        return i2 - i3;
    }

    public final synchronized int x(long j, boolean z) {
        boolean z2;
        try {
            try {
                int w = w(this.s);
                int i = this.s;
                int i2 = this.p;
                if (i != i2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 || j < this.n[w]) {
                    return 0;
                }
                if (j > this.w && z) {
                    return i2 - i;
                }
                int p = p(w, i2 - i, j, true);
                if (p == -1) {
                    return 0;
                }
                return p;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized hs4 y() {
        hs4 hs4Var;
        if (this.B) {
            hs4Var = null;
        } else {
            hs4Var = this.E;
        }
        return hs4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

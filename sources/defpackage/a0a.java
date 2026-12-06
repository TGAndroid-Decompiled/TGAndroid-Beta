package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class a0a implements p9c {
    public boolean C;
    public or4 D;
    public or4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final wz9 a;
    public final wt3 d;
    public final tt3 e;
    public zz9 f;
    public or4 g;
    public qt3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final xe1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public o9c[] o = new o9c[1000];
    public final cq c = new cq(new kw9((byte) 18));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public a0a(f27 f27Var, wt3 wt3Var, tt3 tt3Var) {
        this.d = wt3Var;
        this.e = tt3Var;
        this.a = new wz9(f27Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        or4 or4Var;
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
                if (((yz9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((or4Var = this.E) == null || or4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        qt3 qt3Var = this.h;
        if (qt3Var != null && qt3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        qt3 qt3Var = this.h;
        if (qt3Var != null && qt3Var.e() == 1) {
            pt3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(or4 or4Var, xp4 xp4Var) {
        ot3 ot3Var;
        boolean z;
        or4 or4Var2;
        or4 or4Var3 = this.g;
        if (or4Var3 == null) {
            z = true;
            ot3Var = null;
        } else {
            ot3Var = or4Var3.x;
            z = false;
        }
        this.g = or4Var;
        ot3 ot3Var2 = or4Var.x;
        wt3 wt3Var = this.d;
        if (wt3Var != null) {
            int w = wt3Var.w(or4Var);
            nr4 a = or4Var.a();
            a.W = w;
            or4Var2 = new or4(a);
        } else {
            or4Var2 = or4Var;
        }
        xp4Var.c = or4Var2;
        xp4Var.b = this.h;
        if (wt3Var != null) {
            if (z || !Objects.equals(ot3Var, ot3Var2)) {
                qt3 qt3Var = this.h;
                tt3 tt3Var = this.e;
                qt3 c = wt3Var.c(tt3Var, or4Var);
                this.h = c;
                xp4Var.b = c;
                if (qt3Var != null) {
                    qt3Var.c(tt3Var);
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

    public final int F(xp4 xp4Var, wb3 wb3Var, int i, boolean z) {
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
        xe1 xe1Var = this.b;
        synchronized (this) {
            wb3Var.d = false;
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
                    or4 or4Var = ((yz9) this.c.l(v)).a;
                    if (!z2 && or4Var == this.g) {
                        int w = w(this.s);
                        if (!B(w)) {
                            wb3Var.d = true;
                            i2 = -3;
                        } else {
                            wb3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                wb3Var.addFlag(536870912);
                            }
                            wb3Var.e = this.n[w];
                            xe1Var.a = this.l[w];
                            xe1Var.b = this.k[w];
                            xe1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(or4Var, xp4Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                or4 or4Var2 = this.E;
                if (or4Var2 == null || (!z2 && or4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(or4Var2, xp4Var);
                }
            } else {
                wb3Var.setFlags(4);
                wb3Var.e = Long.MIN_VALUE;
                i2 = -4;
            }
        }
        if (i2 == -4 && !wb3Var.isEndOfStream()) {
            if ((i & 1) != 0) {
                z6 = true;
            }
            if ((i & 4) == 0) {
                wz9 wz9Var = this.a;
                xe1 xe1Var2 = this.b;
                if (z6) {
                    wz9.f(wz9Var.e, wb3Var, xe1Var2, wz9Var.c);
                } else {
                    wz9Var.e = wz9.f(wz9Var.e, wb3Var, xe1Var2, wz9Var.c);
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
        wz9 wz9Var = this.a;
        xz0 xz0Var = wz9Var.d;
        if (((bk) xz0Var.c) != null) {
            f27 f27Var = wz9Var.a;
            synchronized (f27Var) {
                ((je3) f27Var.d).c.z(xz0Var);
                xz0 xz0Var2 = xz0Var;
                while (xz0Var2 != null) {
                    bk bkVar = (bk) xz0Var2.c;
                    bkVar.getClass();
                    f27Var.g0(bkVar);
                    xz0Var2 = (xz0) xz0Var2.d;
                    if (xz0Var2 == null || ((bk) xz0Var2.c) == null) {
                        xz0Var2 = null;
                    }
                }
            }
            xz0Var.c = null;
            xz0Var.d = null;
        }
        xz0 xz0Var3 = wz9Var.d;
        int i = wz9Var.b;
        if (((bk) xz0Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        u4f.p(z2);
        xz0Var3.a = 0L;
        xz0Var3.b = i;
        xz0 xz0Var4 = wz9Var.d;
        wz9Var.e = xz0Var4;
        wz9Var.f = xz0Var4;
        wz9Var.g = 0L;
        wz9Var.a.z0();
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
        cq cqVar = this.c;
        SparseArray sparseArray = (SparseArray) cqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((kw9) cqVar.d).accept(sparseArray.valueAt(i2));
        }
        cqVar.b = -1;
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
        wz9 wz9Var = this.a;
        wz9Var.e = wz9Var.d;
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
        a0a a0aVar;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        a0a a0aVar2;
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
                        a0aVar = this;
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
                        a0aVar2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        a0aVar2 = this;
                        j3 = j;
                        p = a0aVar2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    a0aVar2.t = j3;
                    a0aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                a0aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            a0aVar = this;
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
                u4f.f(z);
                this.s += i;
            }
        }
        z = false;
        u4f.f(z);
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
            or4 or4Var = this.E;
            if (i4 < ((or4Var == null || (r6 = or4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.o9c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0a.a(long, int, int, int, o9c):void");
    }

    @Override
    public final void b(r48 r48Var, int i, int i2) {
        while (i > 0) {
            wz9 wz9Var = this.a;
            int c = wz9Var.c(i);
            xz0 xz0Var = wz9Var.f;
            bk bkVar = (bk) xz0Var.c;
            r48Var.k(((int) (wz9Var.g - xz0Var.a)) + bkVar.b, c, bkVar.a);
            i -= c;
            long j = wz9Var.g + c;
            wz9Var.g = j;
            xz0 xz0Var2 = wz9Var.f;
            if (j == xz0Var2.b) {
                wz9Var.f = (xz0) xz0Var2.d;
            }
        }
    }

    @Override
    public final int c(d93 d93Var, int i, boolean z) {
        wz9 wz9Var = this.a;
        int c = wz9Var.c(i);
        xz0 xz0Var = wz9Var.f;
        bk bkVar = (bk) xz0Var.c;
        int read = d93Var.read(bkVar.a, ((int) (wz9Var.g - xz0Var.a)) + bkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = wz9Var.g + read;
        wz9Var.g = j;
        xz0 xz0Var2 = wz9Var.f;
        if (j == xz0Var2.b) {
            wz9Var.f = (xz0) xz0Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, r48 r48Var) {
        pvb.b(this, r48Var, i);
    }

    @Override
    public final int f(d93 d93Var, int i, boolean z) {
        return c(d93Var, i, z);
    }

    @Override
    public final void g(or4 or4Var) {
        boolean z;
        String str;
        boolean z2;
        or4 q = q(or4Var);
        boolean z3 = false;
        this.C = false;
        this.D = or4Var;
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
                    if (((yz9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((yz9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (al7.h(str) != 1 && al7.a(str, str2)) {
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
                if (al7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        zz9 zz9Var = this.f;
        if (zz9Var != null && z3) {
            zz9Var.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.o9c r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0a.h(long, int, long, int, o9c):void");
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
        cq cqVar = this.c;
        SparseArray sparseArray = (SparseArray) cqVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((kw9) cqVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = cqVar.b;
            if (i9 > 0) {
                cqVar.b = i9 - 1;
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
        a0a a0aVar;
        long j2;
        wz9 wz9Var = this.a;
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
                                    a0aVar = this;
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
                    a0aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        wz9Var.b(j2);
    }

    public final void l() {
        long j;
        wz9 wz9Var = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        wz9Var.b(j);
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
        u4f.f(z);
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
        u4f.f(z);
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
        cq cqVar = this.c;
        SparseArray sparseArray = (SparseArray) cqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((kw9) cqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(cqVar.b, sparseArray.size() - 1);
        }
        cqVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        xz0 xz0Var;
        wz9 wz9Var = this.a;
        long n = n(i);
        int i2 = wz9Var.b;
        if (n <= wz9Var.g) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        wz9Var.g = n;
        if (n != 0) {
            xz0 xz0Var2 = wz9Var.d;
            if (n != xz0Var2.a) {
                while (true) {
                    int i3 = (wz9Var.g > xz0Var2.b ? 1 : (wz9Var.g == xz0Var2.b ? 0 : -1));
                    xz0Var = (xz0) xz0Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    xz0Var2 = xz0Var;
                }
                xz0Var.getClass();
                if (((bk) xz0Var.c) != null) {
                    f27 f27Var = wz9Var.a;
                    synchronized (f27Var) {
                        ((je3) f27Var.d).c.z(xz0Var);
                        xz0 xz0Var3 = xz0Var;
                        while (xz0Var3 != null) {
                            bk bkVar = (bk) xz0Var3.c;
                            bkVar.getClass();
                            f27Var.g0(bkVar);
                            xz0Var3 = (xz0) xz0Var3.d;
                            if (xz0Var3 == null || ((bk) xz0Var3.c) == null) {
                                xz0Var3 = null;
                            }
                        }
                    }
                    xz0Var.c = null;
                    xz0Var.d = null;
                }
                xz0 xz0Var4 = new xz0(xz0Var2.b, i2);
                xz0Var2.d = xz0Var4;
                if (wz9Var.g == xz0Var2.b) {
                    xz0Var2 = xz0Var4;
                }
                wz9Var.f = xz0Var2;
                if (wz9Var.e == xz0Var) {
                    wz9Var.e = xz0Var4;
                    return;
                }
                return;
            }
        }
        wz9Var.a(wz9Var.d);
        xz0 xz0Var5 = new xz0(wz9Var.g, i2);
        wz9Var.d = xz0Var5;
        wz9Var.e = xz0Var5;
        wz9Var.f = xz0Var5;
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

    public or4 q(or4 or4Var) {
        if (this.I != 0 && or4Var.y != Long.MAX_VALUE) {
            nr4 a = or4Var.a();
            a.x = or4Var.y + this.I;
            return new or4(a);
        }
        return or4Var;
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

    public final synchronized or4 y() {
        or4 or4Var;
        if (this.B) {
            or4Var = null;
        } else {
            or4Var = this.E;
        }
        return or4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

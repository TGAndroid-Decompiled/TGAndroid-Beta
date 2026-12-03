package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class hy9 implements u7c {
    public boolean C;
    public cr4 D;
    public cr4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final dy9 a;
    public final qt3 d;
    public final nt3 e;
    public gy9 f;
    public cr4 g;
    public kt3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final se1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public t7c[] o = new t7c[1000];
    public final wp c = new wp(new cx9((byte) 14));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public hy9(n17 n17Var, qt3 qt3Var, nt3 nt3Var) {
        this.d = qt3Var;
        this.e = nt3Var;
        this.a = new dy9(n17Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        cr4 cr4Var;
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
                if (((fy9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((cr4Var = this.E) == null || cr4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        kt3 kt3Var = this.h;
        if (kt3Var != null && kt3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        kt3 kt3Var = this.h;
        if (kt3Var != null && kt3Var.e() == 1) {
            jt3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(cr4 cr4Var, dm4 dm4Var) {
        it3 it3Var;
        boolean z;
        cr4 cr4Var2;
        cr4 cr4Var3 = this.g;
        if (cr4Var3 == null) {
            z = true;
            it3Var = null;
        } else {
            it3Var = cr4Var3.x;
            z = false;
        }
        this.g = cr4Var;
        it3 it3Var2 = cr4Var.x;
        qt3 qt3Var = this.d;
        if (qt3Var != null) {
            int x = qt3Var.x(cr4Var);
            br4 a = cr4Var.a();
            a.W = x;
            cr4Var2 = new cr4(a);
        } else {
            cr4Var2 = cr4Var;
        }
        dm4Var.c = cr4Var2;
        dm4Var.b = this.h;
        if (qt3Var != null) {
            if (z || !Objects.equals(it3Var, it3Var2)) {
                kt3 kt3Var = this.h;
                nt3 nt3Var = this.e;
                kt3 c = qt3Var.c(nt3Var, cr4Var);
                this.h = c;
                dm4Var.b = c;
                if (kt3Var != null) {
                    kt3Var.c(nt3Var);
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

    public final int F(dm4 dm4Var, rb3 rb3Var, int i, boolean z) {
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
        se1 se1Var = this.b;
        synchronized (this) {
            rb3Var.d = false;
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
                    cr4 cr4Var = ((fy9) this.c.l(v)).a;
                    if (!z2 && cr4Var == this.g) {
                        int w = w(this.s);
                        if (!B(w)) {
                            rb3Var.d = true;
                            i2 = -3;
                        } else {
                            rb3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                rb3Var.addFlag(536870912);
                            }
                            rb3Var.e = this.n[w];
                            se1Var.a = this.l[w];
                            se1Var.b = this.k[w];
                            se1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(cr4Var, dm4Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                cr4 cr4Var2 = this.E;
                if (cr4Var2 == null || (!z2 && cr4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(cr4Var2, dm4Var);
                }
            } else {
                rb3Var.setFlags(4);
                rb3Var.e = Long.MIN_VALUE;
                i2 = -4;
            }
        }
        if (i2 == -4 && !rb3Var.isEndOfStream()) {
            if ((i & 1) != 0) {
                z6 = true;
            }
            if ((i & 4) == 0) {
                dy9 dy9Var = this.a;
                se1 se1Var2 = this.b;
                if (z6) {
                    dy9.f(dy9Var.e, rb3Var, se1Var2, dy9Var.c);
                } else {
                    dy9Var.e = dy9.f(dy9Var.e, rb3Var, se1Var2, dy9Var.c);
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
        dy9 dy9Var = this.a;
        rz0 rz0Var = dy9Var.d;
        if (((uj) rz0Var.c) != null) {
            n17 n17Var = dy9Var.a;
            synchronized (n17Var) {
                ((de3) n17Var.d).c.z(rz0Var);
                rz0 rz0Var2 = rz0Var;
                while (rz0Var2 != null) {
                    uj ujVar = (uj) rz0Var2.c;
                    ujVar.getClass();
                    n17Var.i0(ujVar);
                    rz0Var2 = (rz0) rz0Var2.d;
                    if (rz0Var2 == null || ((uj) rz0Var2.c) == null) {
                        rz0Var2 = null;
                    }
                }
            }
            rz0Var.c = null;
            rz0Var.d = null;
        }
        rz0 rz0Var3 = dy9Var.d;
        int i = dy9Var.b;
        if (((uj) rz0Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        v2f.p(z2);
        rz0Var3.a = 0L;
        rz0Var3.b = i;
        rz0 rz0Var4 = dy9Var.d;
        dy9Var.e = rz0Var4;
        dy9Var.f = rz0Var4;
        dy9Var.g = 0L;
        dy9Var.a.B0();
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
        wp wpVar = this.c;
        SparseArray sparseArray = (SparseArray) wpVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((cx9) wpVar.d).accept(sparseArray.valueAt(i2));
        }
        wpVar.b = -1;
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
        dy9 dy9Var = this.a;
        dy9Var.e = dy9Var.d;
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
        hy9 hy9Var;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        hy9 hy9Var2;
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
                        hy9Var = this;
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
                        hy9Var2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        hy9Var2 = this;
                        j3 = j;
                        p = hy9Var2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    hy9Var2.t = j3;
                    hy9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                hy9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            hy9Var = this;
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
                v2f.f(z);
                this.s += i;
            }
        }
        z = false;
        v2f.f(z);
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
            cr4 cr4Var = this.E;
            if (i4 < ((cr4Var == null || (r6 = cr4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.t7c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy9.a(long, int, int, int, t7c):void");
    }

    @Override
    public final void b(c38 c38Var, int i, int i2) {
        while (i > 0) {
            dy9 dy9Var = this.a;
            int c = dy9Var.c(i);
            rz0 rz0Var = dy9Var.f;
            uj ujVar = (uj) rz0Var.c;
            c38Var.k(((int) (dy9Var.g - rz0Var.a)) + ujVar.b, c, ujVar.a);
            i -= c;
            long j = dy9Var.g + c;
            dy9Var.g = j;
            rz0 rz0Var2 = dy9Var.f;
            if (j == rz0Var2.b) {
                dy9Var.f = (rz0) rz0Var2.d;
            }
        }
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        dy9 dy9Var = this.a;
        int c = dy9Var.c(i);
        rz0 rz0Var = dy9Var.f;
        uj ujVar = (uj) rz0Var.c;
        int read = y83Var.read(ujVar.a, ((int) (dy9Var.g - rz0Var.a)) + ujVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = dy9Var.g + read;
        dy9Var.g = j;
        rz0 rz0Var2 = dy9Var.f;
        if (j == rz0Var2.b) {
            dy9Var.f = (rz0) rz0Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, c38 c38Var) {
        ttb.b(this, c38Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(cr4 cr4Var) {
        boolean z;
        String str;
        boolean z2;
        cr4 q = q(cr4Var);
        boolean z3 = false;
        this.C = false;
        this.D = cr4Var;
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
                    if (((fy9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((fy9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (ik7.h(str) != 1 && ik7.a(str, str2)) {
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
                if (ik7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        gy9 gy9Var = this.f;
        if (gy9Var != null && z3) {
            gy9Var.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.t7c r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy9.h(long, int, long, int, t7c):void");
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
        wp wpVar = this.c;
        SparseArray sparseArray = (SparseArray) wpVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((cx9) wpVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = wpVar.b;
            if (i9 > 0) {
                wpVar.b = i9 - 1;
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
        hy9 hy9Var;
        long j2;
        dy9 dy9Var = this.a;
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
                                    hy9Var = this;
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
                    hy9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        dy9Var.b(j2);
    }

    public final void l() {
        long j;
        dy9 dy9Var = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        dy9Var.b(j);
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
        v2f.f(z);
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
        v2f.f(z);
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
        wp wpVar = this.c;
        SparseArray sparseArray = (SparseArray) wpVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((cx9) wpVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(wpVar.b, sparseArray.size() - 1);
        }
        wpVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        rz0 rz0Var;
        dy9 dy9Var = this.a;
        long n = n(i);
        int i2 = dy9Var.b;
        if (n <= dy9Var.g) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        dy9Var.g = n;
        if (n != 0) {
            rz0 rz0Var2 = dy9Var.d;
            if (n != rz0Var2.a) {
                while (true) {
                    int i3 = (dy9Var.g > rz0Var2.b ? 1 : (dy9Var.g == rz0Var2.b ? 0 : -1));
                    rz0Var = (rz0) rz0Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    rz0Var2 = rz0Var;
                }
                rz0Var.getClass();
                if (((uj) rz0Var.c) != null) {
                    n17 n17Var = dy9Var.a;
                    synchronized (n17Var) {
                        ((de3) n17Var.d).c.z(rz0Var);
                        rz0 rz0Var3 = rz0Var;
                        while (rz0Var3 != null) {
                            uj ujVar = (uj) rz0Var3.c;
                            ujVar.getClass();
                            n17Var.i0(ujVar);
                            rz0Var3 = (rz0) rz0Var3.d;
                            if (rz0Var3 == null || ((uj) rz0Var3.c) == null) {
                                rz0Var3 = null;
                            }
                        }
                    }
                    rz0Var.c = null;
                    rz0Var.d = null;
                }
                rz0 rz0Var4 = new rz0(rz0Var2.b, i2);
                rz0Var2.d = rz0Var4;
                if (dy9Var.g == rz0Var2.b) {
                    rz0Var2 = rz0Var4;
                }
                dy9Var.f = rz0Var2;
                if (dy9Var.e == rz0Var) {
                    dy9Var.e = rz0Var4;
                    return;
                }
                return;
            }
        }
        dy9Var.a(dy9Var.d);
        rz0 rz0Var5 = new rz0(dy9Var.g, i2);
        dy9Var.d = rz0Var5;
        dy9Var.e = rz0Var5;
        dy9Var.f = rz0Var5;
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

    public cr4 q(cr4 cr4Var) {
        if (this.I != 0 && cr4Var.y != Long.MAX_VALUE) {
            br4 a = cr4Var.a();
            a.x = cr4Var.y + this.I;
            return new cr4(a);
        }
        return cr4Var;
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

    public final synchronized cr4 y() {
        cr4 cr4Var;
        if (this.B) {
            cr4Var = null;
        } else {
            cr4Var = this.E;
        }
        return cr4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class iy9 implements v7c {
    public boolean C;
    public er4 D;
    public er4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final ey9 a;
    public final rt3 d;
    public final ot3 e;
    public hy9 f;
    public er4 g;
    public lt3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final te1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public u7c[] o = new u7c[1000];
    public final xp c = new xp(new dx9((byte) 14));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public iy9(p17 p17Var, rt3 rt3Var, ot3 ot3Var) {
        this.d = rt3Var;
        this.e = ot3Var;
        this.a = new ey9(p17Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        er4 er4Var;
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
                if (((gy9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((er4Var = this.E) == null || er4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        lt3 lt3Var = this.h;
        if (lt3Var != null && lt3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        lt3 lt3Var = this.h;
        if (lt3Var != null && lt3Var.e() == 1) {
            kt3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(er4 er4Var, em4 em4Var) {
        jt3 jt3Var;
        boolean z;
        er4 er4Var2;
        er4 er4Var3 = this.g;
        if (er4Var3 == null) {
            z = true;
            jt3Var = null;
        } else {
            jt3Var = er4Var3.x;
            z = false;
        }
        this.g = er4Var;
        jt3 jt3Var2 = er4Var.x;
        rt3 rt3Var = this.d;
        if (rt3Var != null) {
            int x = rt3Var.x(er4Var);
            dr4 a = er4Var.a();
            a.W = x;
            er4Var2 = new er4(a);
        } else {
            er4Var2 = er4Var;
        }
        em4Var.c = er4Var2;
        em4Var.b = this.h;
        if (rt3Var != null) {
            if (z || !Objects.equals(jt3Var, jt3Var2)) {
                lt3 lt3Var = this.h;
                ot3 ot3Var = this.e;
                lt3 c = rt3Var.c(ot3Var, er4Var);
                this.h = c;
                em4Var.b = c;
                if (lt3Var != null) {
                    lt3Var.c(ot3Var);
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

    public final int F(em4 em4Var, sb3 sb3Var, int i, boolean z) {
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
        te1 te1Var = this.b;
        synchronized (this) {
            sb3Var.d = false;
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
                    er4 er4Var = ((gy9) this.c.l(v)).a;
                    if (!z2 && er4Var == this.g) {
                        int w = w(this.s);
                        if (!B(w)) {
                            sb3Var.d = true;
                            i2 = -3;
                        } else {
                            sb3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                sb3Var.addFlag(536870912);
                            }
                            sb3Var.e = this.n[w];
                            te1Var.a = this.l[w];
                            te1Var.b = this.k[w];
                            te1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(er4Var, em4Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                er4 er4Var2 = this.E;
                if (er4Var2 == null || (!z2 && er4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(er4Var2, em4Var);
                }
            } else {
                sb3Var.setFlags(4);
                sb3Var.e = Long.MIN_VALUE;
                i2 = -4;
            }
        }
        if (i2 == -4 && !sb3Var.isEndOfStream()) {
            if ((i & 1) != 0) {
                z6 = true;
            }
            if ((i & 4) == 0) {
                ey9 ey9Var = this.a;
                te1 te1Var2 = this.b;
                if (z6) {
                    ey9.f(ey9Var.e, sb3Var, te1Var2, ey9Var.c);
                } else {
                    ey9Var.e = ey9.f(ey9Var.e, sb3Var, te1Var2, ey9Var.c);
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
        ey9 ey9Var = this.a;
        sz0 sz0Var = ey9Var.d;
        if (((vj) sz0Var.c) != null) {
            p17 p17Var = ey9Var.a;
            synchronized (p17Var) {
                ((ee3) p17Var.d).c.z(sz0Var);
                sz0 sz0Var2 = sz0Var;
                while (sz0Var2 != null) {
                    vj vjVar = (vj) sz0Var2.c;
                    vjVar.getClass();
                    p17Var.i0(vjVar);
                    sz0Var2 = (sz0) sz0Var2.d;
                    if (sz0Var2 == null || ((vj) sz0Var2.c) == null) {
                        sz0Var2 = null;
                    }
                }
            }
            sz0Var.c = null;
            sz0Var.d = null;
        }
        sz0 sz0Var3 = ey9Var.d;
        int i = ey9Var.b;
        if (((vj) sz0Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        v2f.p(z2);
        sz0Var3.a = 0L;
        sz0Var3.b = i;
        sz0 sz0Var4 = ey9Var.d;
        ey9Var.e = sz0Var4;
        ey9Var.f = sz0Var4;
        ey9Var.g = 0L;
        ey9Var.a.B0();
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
        xp xpVar = this.c;
        SparseArray sparseArray = (SparseArray) xpVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((dx9) xpVar.d).accept(sparseArray.valueAt(i2));
        }
        xpVar.b = -1;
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
        ey9 ey9Var = this.a;
        ey9Var.e = ey9Var.d;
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
        iy9 iy9Var;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        iy9 iy9Var2;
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
                        iy9Var = this;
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
                        iy9Var2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        iy9Var2 = this;
                        j3 = j;
                        p = iy9Var2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    iy9Var2.t = j3;
                    iy9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                iy9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            iy9Var = this;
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
            er4 er4Var = this.E;
            if (i4 < ((er4Var == null || (r6 = er4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.u7c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy9.a(long, int, int, int, u7c):void");
    }

    @Override
    public final void b(d38 d38Var, int i, int i2) {
        while (i > 0) {
            ey9 ey9Var = this.a;
            int c = ey9Var.c(i);
            sz0 sz0Var = ey9Var.f;
            vj vjVar = (vj) sz0Var.c;
            d38Var.k(((int) (ey9Var.g - sz0Var.a)) + vjVar.b, c, vjVar.a);
            i -= c;
            long j = ey9Var.g + c;
            ey9Var.g = j;
            sz0 sz0Var2 = ey9Var.f;
            if (j == sz0Var2.b) {
                ey9Var.f = (sz0) sz0Var2.d;
            }
        }
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        ey9 ey9Var = this.a;
        int c = ey9Var.c(i);
        sz0 sz0Var = ey9Var.f;
        vj vjVar = (vj) sz0Var.c;
        int read = z83Var.read(vjVar.a, ((int) (ey9Var.g - sz0Var.a)) + vjVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = ey9Var.g + read;
        ey9Var.g = j;
        sz0 sz0Var2 = ey9Var.f;
        if (j == sz0Var2.b) {
            ey9Var.f = (sz0) sz0Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, d38 d38Var) {
        zzb.b(this, d38Var, i);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override
    public final void g(er4 er4Var) {
        boolean z;
        String str;
        boolean z2;
        er4 q = q(er4Var);
        boolean z3 = false;
        this.C = false;
        this.D = er4Var;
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
                    if (((gy9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((gy9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (jk7.h(str) != 1 && jk7.a(str, str2)) {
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
                if (jk7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        hy9 hy9Var = this.f;
        if (hy9Var != null && z3) {
            hy9Var.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.u7c r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy9.h(long, int, long, int, u7c):void");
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
        xp xpVar = this.c;
        SparseArray sparseArray = (SparseArray) xpVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((dx9) xpVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = xpVar.b;
            if (i9 > 0) {
                xpVar.b = i9 - 1;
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
        iy9 iy9Var;
        long j2;
        ey9 ey9Var = this.a;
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
                                    iy9Var = this;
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
                    iy9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        ey9Var.b(j2);
    }

    public final void l() {
        long j;
        ey9 ey9Var = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        ey9Var.b(j);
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
        xp xpVar = this.c;
        SparseArray sparseArray = (SparseArray) xpVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((dx9) xpVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(xpVar.b, sparseArray.size() - 1);
        }
        xpVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        sz0 sz0Var;
        ey9 ey9Var = this.a;
        long n = n(i);
        int i2 = ey9Var.b;
        if (n <= ey9Var.g) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        ey9Var.g = n;
        if (n != 0) {
            sz0 sz0Var2 = ey9Var.d;
            if (n != sz0Var2.a) {
                while (true) {
                    int i3 = (ey9Var.g > sz0Var2.b ? 1 : (ey9Var.g == sz0Var2.b ? 0 : -1));
                    sz0Var = (sz0) sz0Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    sz0Var2 = sz0Var;
                }
                sz0Var.getClass();
                if (((vj) sz0Var.c) != null) {
                    p17 p17Var = ey9Var.a;
                    synchronized (p17Var) {
                        ((ee3) p17Var.d).c.z(sz0Var);
                        sz0 sz0Var3 = sz0Var;
                        while (sz0Var3 != null) {
                            vj vjVar = (vj) sz0Var3.c;
                            vjVar.getClass();
                            p17Var.i0(vjVar);
                            sz0Var3 = (sz0) sz0Var3.d;
                            if (sz0Var3 == null || ((vj) sz0Var3.c) == null) {
                                sz0Var3 = null;
                            }
                        }
                    }
                    sz0Var.c = null;
                    sz0Var.d = null;
                }
                sz0 sz0Var4 = new sz0(sz0Var2.b, i2);
                sz0Var2.d = sz0Var4;
                if (ey9Var.g == sz0Var2.b) {
                    sz0Var2 = sz0Var4;
                }
                ey9Var.f = sz0Var2;
                if (ey9Var.e == sz0Var) {
                    ey9Var.e = sz0Var4;
                    return;
                }
                return;
            }
        }
        ey9Var.a(ey9Var.d);
        sz0 sz0Var5 = new sz0(ey9Var.g, i2);
        ey9Var.d = sz0Var5;
        ey9Var.e = sz0Var5;
        ey9Var.f = sz0Var5;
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

    public er4 q(er4 er4Var) {
        if (this.I != 0 && er4Var.y != Long.MAX_VALUE) {
            dr4 a = er4Var.a();
            a.x = er4Var.y + this.I;
            return new er4(a);
        }
        return er4Var;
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

    public final synchronized er4 y() {
        er4 er4Var;
        if (this.B) {
            er4Var = null;
        } else {
            er4Var = this.E;
        }
        return er4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

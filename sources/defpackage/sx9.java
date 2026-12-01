package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class sx9 implements c7c {
    public boolean C;
    public jq4 D;
    public jq4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final ox9 a;
    public final ws3 d;
    public final ts3 e;
    public rx9 f;
    public jq4 g;
    public qs3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final ge1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public b7c[] o = new b7c[1000];
    public final jp c = new jp(new ew9((byte) 15));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public sx9(u07 u07Var, ws3 ws3Var, ts3 ts3Var) {
        this.d = ws3Var;
        this.e = ts3Var;
        this.a = new ox9(u07Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        jq4 jq4Var;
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
                if (((qx9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((jq4Var = this.E) == null || jq4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        qs3 qs3Var = this.h;
        if (qs3Var != null && qs3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        qs3 qs3Var = this.h;
        if (qs3Var != null && qs3Var.e() == 1) {
            ps3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(jq4 jq4Var, jl4 jl4Var) {
        os3 os3Var;
        boolean z;
        jq4 jq4Var2;
        jq4 jq4Var3 = this.g;
        if (jq4Var3 == null) {
            z = true;
            os3Var = null;
        } else {
            os3Var = jq4Var3.x;
            z = false;
        }
        this.g = jq4Var;
        os3 os3Var2 = jq4Var.x;
        ws3 ws3Var = this.d;
        if (ws3Var != null) {
            int x = ws3Var.x(jq4Var);
            iq4 a = jq4Var.a();
            a.W = x;
            jq4Var2 = new jq4(a);
        } else {
            jq4Var2 = jq4Var;
        }
        jl4Var.c = jq4Var2;
        jl4Var.b = this.h;
        if (ws3Var != null) {
            if (z || !Objects.equals(os3Var, os3Var2)) {
                qs3 qs3Var = this.h;
                ts3 ts3Var = this.e;
                qs3 c = ws3Var.c(ts3Var, jq4Var);
                this.h = c;
                jl4Var.b = c;
                if (qs3Var != null) {
                    qs3Var.c(ts3Var);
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

    public final int F(jl4 jl4Var, ya3 ya3Var, int i, boolean z) {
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
        ge1 ge1Var = this.b;
        synchronized (this) {
            ya3Var.d = false;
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
                    jq4 jq4Var = ((qx9) this.c.l(v)).a;
                    if (!z2 && jq4Var == this.g) {
                        int w = w(this.s);
                        if (!B(w)) {
                            ya3Var.d = true;
                            i2 = -3;
                        } else {
                            ya3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ya3Var.addFlag(536870912);
                            }
                            ya3Var.e = this.n[w];
                            ge1Var.a = this.l[w];
                            ge1Var.b = this.k[w];
                            ge1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(jq4Var, jl4Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                jq4 jq4Var2 = this.E;
                if (jq4Var2 == null || (!z2 && jq4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(jq4Var2, jl4Var);
                }
            } else {
                ya3Var.setFlags(4);
                ya3Var.e = Long.MIN_VALUE;
                i2 = -4;
            }
        }
        if (i2 == -4 && !ya3Var.isEndOfStream()) {
            if ((i & 1) != 0) {
                z6 = true;
            }
            if ((i & 4) == 0) {
                ox9 ox9Var = this.a;
                ge1 ge1Var2 = this.b;
                if (z6) {
                    ox9.f(ox9Var.e, ya3Var, ge1Var2, ox9Var.c);
                } else {
                    ox9Var.e = ox9.f(ox9Var.e, ya3Var, ge1Var2, ox9Var.c);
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
        ox9 ox9Var = this.a;
        fz0 fz0Var = ox9Var.d;
        if (((mj) fz0Var.c) != null) {
            u07 u07Var = ox9Var.a;
            synchronized (u07Var) {
                ((kd3) u07Var.d).c.z(fz0Var);
                fz0 fz0Var2 = fz0Var;
                while (fz0Var2 != null) {
                    mj mjVar = (mj) fz0Var2.c;
                    mjVar.getClass();
                    u07Var.h0(mjVar);
                    fz0Var2 = (fz0) fz0Var2.d;
                    if (fz0Var2 == null || ((mj) fz0Var2.c) == null) {
                        fz0Var2 = null;
                    }
                }
            }
            fz0Var.c = null;
            fz0Var.d = null;
        }
        fz0 fz0Var3 = ox9Var.d;
        int i = ox9Var.b;
        if (((mj) fz0Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        y1f.p(z2);
        fz0Var3.a = 0L;
        fz0Var3.b = i;
        fz0 fz0Var4 = ox9Var.d;
        ox9Var.e = fz0Var4;
        ox9Var.f = fz0Var4;
        ox9Var.g = 0L;
        ox9Var.a.A0();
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
        jp jpVar = this.c;
        SparseArray sparseArray = (SparseArray) jpVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((ew9) jpVar.d).accept(sparseArray.valueAt(i2));
        }
        jpVar.b = -1;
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
        ox9 ox9Var = this.a;
        ox9Var.e = ox9Var.d;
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
        sx9 sx9Var;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        sx9 sx9Var2;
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
                        sx9Var = this;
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
                        sx9Var2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        sx9Var2 = this;
                        j3 = j;
                        p = sx9Var2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    sx9Var2.t = j3;
                    sx9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                sx9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            sx9Var = this;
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
                y1f.f(z);
                this.s += i;
            }
        }
        z = false;
        y1f.f(z);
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
            jq4 jq4Var = this.E;
            if (i4 < ((jq4Var == null || (r6 = jq4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.b7c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx9.a(long, int, int, int, b7c):void");
    }

    @Override
    public final void b(n28 n28Var, int i, int i2) {
        while (i > 0) {
            ox9 ox9Var = this.a;
            int c = ox9Var.c(i);
            fz0 fz0Var = ox9Var.f;
            mj mjVar = (mj) fz0Var.c;
            n28Var.k(((int) (ox9Var.g - fz0Var.a)) + mjVar.b, c, mjVar.a);
            i -= c;
            long j = ox9Var.g + c;
            ox9Var.g = j;
            fz0 fz0Var2 = ox9Var.f;
            if (j == fz0Var2.b) {
                ox9Var.f = (fz0) fz0Var2.d;
            }
        }
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        ox9 ox9Var = this.a;
        int c = ox9Var.c(i);
        fz0 fz0Var = ox9Var.f;
        mj mjVar = (mj) fz0Var.c;
        int read = f83Var.read(mjVar.a, ((int) (ox9Var.g - fz0Var.a)) + mjVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = ox9Var.g + read;
        ox9Var.g = j;
        fz0 fz0Var2 = ox9Var.f;
        if (j == fz0Var2.b) {
            ox9Var.f = (fz0) fz0Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, n28 n28Var) {
        psb.b(this, n28Var, i);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void g(jq4 jq4Var) {
        boolean z;
        String str;
        boolean z2;
        jq4 q = q(jq4Var);
        boolean z3 = false;
        this.C = false;
        this.D = jq4Var;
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
                    if (((qx9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((qx9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (pj7.h(str) != 1 && pj7.a(str, str2)) {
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
                if (pj7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        rx9 rx9Var = this.f;
        if (rx9Var != null && z3) {
            rx9Var.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.b7c r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx9.h(long, int, long, int, b7c):void");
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
        jp jpVar = this.c;
        SparseArray sparseArray = (SparseArray) jpVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((ew9) jpVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = jpVar.b;
            if (i9 > 0) {
                jpVar.b = i9 - 1;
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
        sx9 sx9Var;
        long j2;
        ox9 ox9Var = this.a;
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
                                    sx9Var = this;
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
                    sx9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        ox9Var.b(j2);
    }

    public final void l() {
        long j;
        ox9 ox9Var = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        ox9Var.b(j);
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
        y1f.f(z);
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
        y1f.f(z);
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
        jp jpVar = this.c;
        SparseArray sparseArray = (SparseArray) jpVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((ew9) jpVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(jpVar.b, sparseArray.size() - 1);
        }
        jpVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        fz0 fz0Var;
        ox9 ox9Var = this.a;
        long n = n(i);
        int i2 = ox9Var.b;
        if (n <= ox9Var.g) {
            z = true;
        } else {
            z = false;
        }
        y1f.f(z);
        ox9Var.g = n;
        if (n != 0) {
            fz0 fz0Var2 = ox9Var.d;
            if (n != fz0Var2.a) {
                while (true) {
                    int i3 = (ox9Var.g > fz0Var2.b ? 1 : (ox9Var.g == fz0Var2.b ? 0 : -1));
                    fz0Var = (fz0) fz0Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    fz0Var2 = fz0Var;
                }
                fz0Var.getClass();
                if (((mj) fz0Var.c) != null) {
                    u07 u07Var = ox9Var.a;
                    synchronized (u07Var) {
                        ((kd3) u07Var.d).c.z(fz0Var);
                        fz0 fz0Var3 = fz0Var;
                        while (fz0Var3 != null) {
                            mj mjVar = (mj) fz0Var3.c;
                            mjVar.getClass();
                            u07Var.h0(mjVar);
                            fz0Var3 = (fz0) fz0Var3.d;
                            if (fz0Var3 == null || ((mj) fz0Var3.c) == null) {
                                fz0Var3 = null;
                            }
                        }
                    }
                    fz0Var.c = null;
                    fz0Var.d = null;
                }
                fz0 fz0Var4 = new fz0(fz0Var2.b, i2);
                fz0Var2.d = fz0Var4;
                if (ox9Var.g == fz0Var2.b) {
                    fz0Var2 = fz0Var4;
                }
                ox9Var.f = fz0Var2;
                if (ox9Var.e == fz0Var) {
                    ox9Var.e = fz0Var4;
                    return;
                }
                return;
            }
        }
        ox9Var.a(ox9Var.d);
        fz0 fz0Var5 = new fz0(ox9Var.g, i2);
        ox9Var.d = fz0Var5;
        ox9Var.e = fz0Var5;
        ox9Var.f = fz0Var5;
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

    public jq4 q(jq4 jq4Var) {
        if (this.I != 0 && jq4Var.y != Long.MAX_VALUE) {
            iq4 a = jq4Var.a();
            a.x = jq4Var.y + this.I;
            return new jq4(a);
        }
        return jq4Var;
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

    public final synchronized jq4 y() {
        jq4 jq4Var;
        if (this.B) {
            jq4Var = null;
        } else {
            jq4Var = this.E;
        }
        return jq4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

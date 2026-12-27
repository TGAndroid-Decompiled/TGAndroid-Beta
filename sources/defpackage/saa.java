package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class saa implements z5e {
    public boolean C;
    public cx4 D;
    public cx4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final naa a;
    public final fy3 d;
    public final cy3 e;
    public raa f;
    public cx4 g;
    public zx3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final qg1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public y5e[] o = new y5e[1000];
    public final jr c = new jr(new jv9((byte) 24));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public saa(t63 t63Var, fy3 fy3Var, cy3 cy3Var) {
        this.d = fy3Var;
        this.e = cy3Var;
        this.a = new naa(t63Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        cx4 cx4Var;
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
                if (((qaa) this.c.m(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((cx4Var = this.E) == null || cx4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        zx3 zx3Var = this.h;
        if (zx3Var != null && zx3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        zx3 zx3Var = this.h;
        if (zx3Var != null && zx3Var.e() == 1) {
            yx3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(cx4 cx4Var, ti4 ti4Var) {
        xx3 xx3Var;
        boolean z;
        cx4 cx4Var2;
        cx4 cx4Var3 = this.g;
        if (cx4Var3 == null) {
            z = true;
            xx3Var = null;
        } else {
            xx3Var = cx4Var3.x;
            z = false;
        }
        this.g = cx4Var;
        xx3 xx3Var2 = cx4Var.x;
        fy3 fy3Var = this.d;
        if (fy3Var != null) {
            int C0 = fy3Var.C0(cx4Var);
            bx4 a = cx4Var.a();
            a.W = C0;
            cx4Var2 = new cx4(a);
        } else {
            cx4Var2 = cx4Var;
        }
        ti4Var.c = cx4Var2;
        ti4Var.b = this.h;
        if (fy3Var != null) {
            if (z || !Objects.equals(xx3Var, xx3Var2)) {
                zx3 zx3Var = this.h;
                cy3 cy3Var = this.e;
                zx3 f = fy3Var.f(cy3Var, cx4Var);
                this.h = f;
                ti4Var.b = f;
                if (zx3Var != null) {
                    zx3Var.c(cy3Var);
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

    public final int F(ti4 ti4Var, te3 te3Var, int i, boolean z) {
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
        qg1 qg1Var = this.b;
        synchronized (this) {
            te3Var.d = false;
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
                    cx4 cx4Var = ((qaa) this.c.m(v)).a;
                    if (!z2 && cx4Var == this.g) {
                        int w = w(this.s);
                        if (!B(w)) {
                            te3Var.d = true;
                            i2 = -3;
                        } else {
                            te3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                te3Var.addFlag(536870912);
                            }
                            te3Var.e = this.n[w];
                            qg1Var.a = this.l[w];
                            qg1Var.b = this.k[w];
                            qg1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(cx4Var, ti4Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                cx4 cx4Var2 = this.E;
                if (cx4Var2 == null || (!z2 && cx4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(cx4Var2, ti4Var);
                }
            } else {
                te3Var.setFlags(4);
                te3Var.e = Long.MIN_VALUE;
                i2 = -4;
            }
        }
        if (i2 == -4 && !te3Var.isEndOfStream()) {
            if ((i & 1) != 0) {
                z6 = true;
            }
            if ((i & 4) == 0) {
                naa naaVar = this.a;
                qg1 qg1Var2 = this.b;
                if (z6) {
                    naa.f(naaVar.e, te3Var, qg1Var2, naaVar.c);
                } else {
                    naaVar.e = naa.f(naaVar.e, te3Var, qg1Var2, naaVar.c);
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
        naa naaVar = this.a;
        k11 k11Var = naaVar.d;
        if (((gl) k11Var.c) != null) {
            t63 t63Var = naaVar.a;
            synchronized (t63Var) {
                ((qh3) t63Var.d).c.z(k11Var);
                k11 k11Var2 = k11Var;
                while (k11Var2 != null) {
                    gl glVar = (gl) k11Var2.c;
                    glVar.getClass();
                    t63Var.z(glVar);
                    k11Var2 = (k11) k11Var2.d;
                    if (k11Var2 == null || ((gl) k11Var2.c) == null) {
                        k11Var2 = null;
                    }
                }
            }
            k11Var.c = null;
            k11Var.d = null;
        }
        k11 k11Var3 = naaVar.d;
        int i = naaVar.b;
        if (((gl) k11Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        i4h.q(z2);
        k11Var3.a = 0L;
        k11Var3.b = i;
        k11 k11Var4 = naaVar.d;
        naaVar.e = k11Var4;
        naaVar.f = k11Var4;
        naaVar.g = 0L;
        naaVar.a.B();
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
        jr jrVar = this.c;
        SparseArray sparseArray = (SparseArray) jrVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((jv9) jrVar.d).accept(sparseArray.valueAt(i2));
        }
        jrVar.b = -1;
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
        naa naaVar = this.a;
        naaVar.e = naaVar.d;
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
        saa saaVar;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        saa saaVar2;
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
                        saaVar = this;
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
                        saaVar2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        saaVar2 = this;
                        j3 = j;
                        p = saaVar2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    saaVar2.t = j3;
                    saaVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                saaVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            saaVar = this;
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
                i4h.f(z);
                this.s += i;
            }
        }
        z = false;
        i4h.f(z);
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
            cx4 cx4Var = this.E;
            if (i4 < ((cx4Var == null || (r6 = cx4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.y5e r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.saa.a(long, int, int, int, y5e):void");
    }

    @Override
    public final void b(te8 te8Var, int i, int i2) {
        while (i > 0) {
            naa naaVar = this.a;
            int c = naaVar.c(i);
            k11 k11Var = naaVar.f;
            gl glVar = (gl) k11Var.c;
            te8Var.k(((int) (naaVar.g - k11Var.a)) + glVar.b, c, glVar.a);
            i -= c;
            long j = naaVar.g + c;
            naaVar.g = j;
            k11 k11Var2 = naaVar.f;
            if (j == k11Var2.b) {
                naaVar.f = (k11) k11Var2.d;
            }
        }
    }

    @Override
    public final int c(wb3 wb3Var, int i, boolean z) {
        naa naaVar = this.a;
        int c = naaVar.c(i);
        k11 k11Var = naaVar.f;
        gl glVar = (gl) k11Var.c;
        int read = wb3Var.read(glVar.a, ((int) (naaVar.g - k11Var.a)) + glVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = naaVar.g + read;
        naaVar.g = j;
        k11 k11Var2 = naaVar.f;
        if (j == k11Var2.b) {
            naaVar.f = (k11) k11Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, te8 te8Var) {
        ayb.e(this, te8Var, i);
    }

    @Override
    public final int f(wb3 wb3Var, int i, boolean z) {
        return c(wb3Var, i, z);
    }

    @Override
    public final void g(cx4 cx4Var) {
        boolean z;
        String str;
        boolean z2;
        cx4 q = q(cx4Var);
        boolean z3 = false;
        this.C = false;
        this.D = cx4Var;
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
                    if (((qaa) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((qaa) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (vt7.h(str) != 1 && vt7.a(str, str2)) {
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
                if (vt7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        raa raaVar = this.f;
        if (raaVar != null && z3) {
            raaVar.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.y5e r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.saa.h(long, int, long, int, y5e):void");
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
        jr jrVar = this.c;
        SparseArray sparseArray = (SparseArray) jrVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((jv9) jrVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = jrVar.b;
            if (i9 > 0) {
                jrVar.b = i9 - 1;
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
        saa saaVar;
        long j2;
        naa naaVar = this.a;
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
                                    saaVar = this;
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
                    saaVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        naaVar.b(j2);
    }

    public final void l() {
        long j;
        naa naaVar = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        naaVar.b(j);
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
        i4h.f(z);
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
        i4h.f(z);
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
        jr jrVar = this.c;
        SparseArray sparseArray = (SparseArray) jrVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((jv9) jrVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(jrVar.b, sparseArray.size() - 1);
        }
        jrVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        k11 k11Var;
        naa naaVar = this.a;
        long n = n(i);
        int i2 = naaVar.b;
        if (n <= naaVar.g) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        naaVar.g = n;
        if (n != 0) {
            k11 k11Var2 = naaVar.d;
            if (n != k11Var2.a) {
                while (true) {
                    int i3 = (naaVar.g > k11Var2.b ? 1 : (naaVar.g == k11Var2.b ? 0 : -1));
                    k11Var = (k11) k11Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    k11Var2 = k11Var;
                }
                k11Var.getClass();
                if (((gl) k11Var.c) != null) {
                    t63 t63Var = naaVar.a;
                    synchronized (t63Var) {
                        ((qh3) t63Var.d).c.z(k11Var);
                        k11 k11Var3 = k11Var;
                        while (k11Var3 != null) {
                            gl glVar = (gl) k11Var3.c;
                            glVar.getClass();
                            t63Var.z(glVar);
                            k11Var3 = (k11) k11Var3.d;
                            if (k11Var3 == null || ((gl) k11Var3.c) == null) {
                                k11Var3 = null;
                            }
                        }
                    }
                    k11Var.c = null;
                    k11Var.d = null;
                }
                k11 k11Var4 = new k11(k11Var2.b, i2);
                k11Var2.d = k11Var4;
                if (naaVar.g == k11Var2.b) {
                    k11Var2 = k11Var4;
                }
                naaVar.f = k11Var2;
                if (naaVar.e == k11Var) {
                    naaVar.e = k11Var4;
                    return;
                }
                return;
            }
        }
        naaVar.a(naaVar.d);
        k11 k11Var5 = new k11(naaVar.g, i2);
        naaVar.d = k11Var5;
        naaVar.e = k11Var5;
        naaVar.f = k11Var5;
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

    public cx4 q(cx4 cx4Var) {
        if (this.I != 0 && cx4Var.y != Long.MAX_VALUE) {
            bx4 a = cx4Var.a();
            a.x = cx4Var.y + this.I;
            return new cx4(a);
        }
        return cx4Var;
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

    public final synchronized cx4 y() {
        cx4 cx4Var;
        if (this.B) {
            cx4Var = null;
        } else {
            cx4Var = this.E;
        }
        return cx4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

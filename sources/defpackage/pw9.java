package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class pw9 implements v5c {
    public boolean C;
    public np4 D;
    public np4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final lw9 a;
    public final cs3 d;
    public final zr3 e;
    public ow9 f;
    public np4 g;
    public wr3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final td1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public u5c[] o = new u5c[1000];
    public final kp c = new kp(new bv9((byte) 15));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public pw9(wz6 wz6Var, cs3 cs3Var, zr3 zr3Var) {
        this.d = cs3Var;
        this.e = zr3Var;
        this.a = new lw9(wz6Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        np4 np4Var;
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
                if (((nw9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((np4Var = this.E) == null || np4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        wr3 wr3Var = this.h;
        if (wr3Var != null && wr3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        wr3 wr3Var = this.h;
        if (wr3Var != null && wr3Var.e() == 1) {
            vr3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(np4 np4Var, ao4 ao4Var) {
        ur3 ur3Var;
        boolean z;
        np4 np4Var2;
        np4 np4Var3 = this.g;
        if (np4Var3 == null) {
            z = true;
            ur3Var = null;
        } else {
            ur3Var = np4Var3.x;
            z = false;
        }
        this.g = np4Var;
        ur3 ur3Var2 = np4Var.x;
        cs3 cs3Var = this.d;
        if (cs3Var != null) {
            int x = cs3Var.x(np4Var);
            mp4 a = np4Var.a();
            a.W = x;
            np4Var2 = new np4(a);
        } else {
            np4Var2 = np4Var;
        }
        ao4Var.c = np4Var2;
        ao4Var.b = this.h;
        if (cs3Var != null) {
            if (z || !Objects.equals(ur3Var, ur3Var2)) {
                wr3 wr3Var = this.h;
                zr3 zr3Var = this.e;
                wr3 c = cs3Var.c(zr3Var, np4Var);
                this.h = c;
                ao4Var.b = c;
                if (wr3Var != null) {
                    wr3Var.c(zr3Var);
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

    public final int F(ao4 ao4Var, ea3 ea3Var, int i, boolean z) {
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
        td1 td1Var = this.b;
        synchronized (this) {
            ea3Var.d = false;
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
                    np4 np4Var = ((nw9) this.c.l(v)).a;
                    if (!z2 && np4Var == this.g) {
                        int w = w(this.s);
                        if (!B(w)) {
                            ea3Var.d = true;
                            i2 = -3;
                        } else {
                            ea3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ea3Var.addFlag(536870912);
                            }
                            ea3Var.e = this.n[w];
                            td1Var.a = this.l[w];
                            td1Var.b = this.k[w];
                            td1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(np4Var, ao4Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                np4 np4Var2 = this.E;
                if (np4Var2 == null || (!z2 && np4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(np4Var2, ao4Var);
                }
            } else {
                ea3Var.setFlags(4);
                ea3Var.e = Long.MIN_VALUE;
                i2 = -4;
            }
        }
        if (i2 == -4 && !ea3Var.isEndOfStream()) {
            if ((i & 1) != 0) {
                z6 = true;
            }
            if ((i & 4) == 0) {
                lw9 lw9Var = this.a;
                td1 td1Var2 = this.b;
                if (z6) {
                    lw9.f(lw9Var.e, ea3Var, td1Var2, lw9Var.c);
                } else {
                    lw9Var.e = lw9.f(lw9Var.e, ea3Var, td1Var2, lw9Var.c);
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
        lw9 lw9Var = this.a;
        uy0 uy0Var = lw9Var.d;
        if (((nj) uy0Var.c) != null) {
            wz6 wz6Var = lw9Var.a;
            synchronized (wz6Var) {
                ((qc3) wz6Var.d).c.z(uy0Var);
                uy0 uy0Var2 = uy0Var;
                while (uy0Var2 != null) {
                    nj njVar = (nj) uy0Var2.c;
                    njVar.getClass();
                    wz6Var.d0(njVar);
                    uy0Var2 = (uy0) uy0Var2.d;
                    if (uy0Var2 == null || ((nj) uy0Var2.c) == null) {
                        uy0Var2 = null;
                    }
                }
            }
            uy0Var.c = null;
            uy0Var.d = null;
        }
        uy0 uy0Var3 = lw9Var.d;
        int i = lw9Var.b;
        if (((nj) uy0Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        u0f.p(z2);
        uy0Var3.a = 0L;
        uy0Var3.b = i;
        uy0 uy0Var4 = lw9Var.d;
        lw9Var.e = uy0Var4;
        lw9Var.f = uy0Var4;
        lw9Var.g = 0L;
        lw9Var.a.w0();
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
        kp kpVar = this.c;
        SparseArray sparseArray = (SparseArray) kpVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((bv9) kpVar.d).accept(sparseArray.valueAt(i2));
        }
        kpVar.b = -1;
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
        lw9 lw9Var = this.a;
        lw9Var.e = lw9Var.d;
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
        pw9 pw9Var;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        pw9 pw9Var2;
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
                        pw9Var = this;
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
                        pw9Var2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        pw9Var2 = this;
                        j3 = j;
                        p = pw9Var2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    pw9Var2.t = j3;
                    pw9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                pw9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            pw9Var = this;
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
                u0f.f(z);
                this.s += i;
            }
        }
        z = false;
        u0f.f(z);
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
            np4 np4Var = this.E;
            if (i4 < ((np4Var == null || (r6 = np4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.u5c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw9.a(long, int, int, int, u5c):void");
    }

    @Override
    public final void b(i18 i18Var, int i, int i2) {
        while (i > 0) {
            lw9 lw9Var = this.a;
            int c = lw9Var.c(i);
            uy0 uy0Var = lw9Var.f;
            nj njVar = (nj) uy0Var.c;
            i18Var.k(((int) (lw9Var.g - uy0Var.a)) + njVar.b, c, njVar.a);
            i -= c;
            long j = lw9Var.g + c;
            lw9Var.g = j;
            uy0 uy0Var2 = lw9Var.f;
            if (j == uy0Var2.b) {
                lw9Var.f = (uy0) uy0Var2.d;
            }
        }
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        lw9 lw9Var = this.a;
        int c = lw9Var.c(i);
        uy0 uy0Var = lw9Var.f;
        nj njVar = (nj) uy0Var.c;
        int read = l73Var.read(njVar.a, ((int) (lw9Var.g - uy0Var.a)) + njVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = lw9Var.g + read;
        lw9Var.g = j;
        uy0 uy0Var2 = lw9Var.f;
        if (j == uy0Var2.b) {
            lw9Var.f = (uy0) uy0Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, i18 i18Var) {
        irb.b(this, i18Var, i);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void g(np4 np4Var) {
        boolean z;
        String str;
        boolean z2;
        np4 q = q(np4Var);
        boolean z3 = false;
        this.C = false;
        this.D = np4Var;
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
                    if (((nw9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((nw9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (oi7.h(str) != 1 && oi7.a(str, str2)) {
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
                if (oi7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        ow9 ow9Var = this.f;
        if (ow9Var != null && z3) {
            ow9Var.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.u5c r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw9.h(long, int, long, int, u5c):void");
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
        kp kpVar = this.c;
        SparseArray sparseArray = (SparseArray) kpVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((bv9) kpVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = kpVar.b;
            if (i9 > 0) {
                kpVar.b = i9 - 1;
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
        pw9 pw9Var;
        long j2;
        lw9 lw9Var = this.a;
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
                                    pw9Var = this;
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
                    pw9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        lw9Var.b(j2);
    }

    public final void l() {
        long j;
        lw9 lw9Var = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        lw9Var.b(j);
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
        u0f.f(z);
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
        u0f.f(z);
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
        kp kpVar = this.c;
        SparseArray sparseArray = (SparseArray) kpVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((bv9) kpVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(kpVar.b, sparseArray.size() - 1);
        }
        kpVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        uy0 uy0Var;
        lw9 lw9Var = this.a;
        long n = n(i);
        int i2 = lw9Var.b;
        if (n <= lw9Var.g) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        lw9Var.g = n;
        if (n != 0) {
            uy0 uy0Var2 = lw9Var.d;
            if (n != uy0Var2.a) {
                while (true) {
                    int i3 = (lw9Var.g > uy0Var2.b ? 1 : (lw9Var.g == uy0Var2.b ? 0 : -1));
                    uy0Var = (uy0) uy0Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    uy0Var2 = uy0Var;
                }
                uy0Var.getClass();
                if (((nj) uy0Var.c) != null) {
                    wz6 wz6Var = lw9Var.a;
                    synchronized (wz6Var) {
                        ((qc3) wz6Var.d).c.z(uy0Var);
                        uy0 uy0Var3 = uy0Var;
                        while (uy0Var3 != null) {
                            nj njVar = (nj) uy0Var3.c;
                            njVar.getClass();
                            wz6Var.d0(njVar);
                            uy0Var3 = (uy0) uy0Var3.d;
                            if (uy0Var3 == null || ((nj) uy0Var3.c) == null) {
                                uy0Var3 = null;
                            }
                        }
                    }
                    uy0Var.c = null;
                    uy0Var.d = null;
                }
                uy0 uy0Var4 = new uy0(uy0Var2.b, i2);
                uy0Var2.d = uy0Var4;
                if (lw9Var.g == uy0Var2.b) {
                    uy0Var2 = uy0Var4;
                }
                lw9Var.f = uy0Var2;
                if (lw9Var.e == uy0Var) {
                    lw9Var.e = uy0Var4;
                    return;
                }
                return;
            }
        }
        lw9Var.a(lw9Var.d);
        uy0 uy0Var5 = new uy0(lw9Var.g, i2);
        lw9Var.d = uy0Var5;
        lw9Var.e = uy0Var5;
        lw9Var.f = uy0Var5;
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

    public np4 q(np4 np4Var) {
        if (this.I != 0 && np4Var.y != Long.MAX_VALUE) {
            mp4 a = np4Var.a();
            a.x = np4Var.y + this.I;
            return new np4(a);
        }
        return np4Var;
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

    public final synchronized np4 y() {
        np4 np4Var;
        if (this.B) {
            np4Var = null;
        } else {
            np4Var = this.E;
        }
        return np4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

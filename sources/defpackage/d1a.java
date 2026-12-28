package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class d1a implements axe {
    public boolean C;
    public dt4 D;
    public dt4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final y0a a;
    public final ev3 d;
    public final bv3 e;
    public c1a f;
    public dt4 g;
    public yu3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final hf1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public zwe[] o = new zwe[1000];
    public final wq c = new wq(new dm9((byte) 24));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public d1a(bl2 bl2Var, ev3 ev3Var, bv3 bv3Var) {
        this.d = ev3Var;
        this.e = bv3Var;
        this.a = new y0a(bl2Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        dt4 dt4Var;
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
                if (((b1a) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((dt4Var = this.E) == null || dt4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        yu3 yu3Var = this.h;
        if (yu3Var != null && yu3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        yu3 yu3Var = this.h;
        if (yu3Var != null && yu3Var.e() == 1) {
            xu3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(dt4 dt4Var, dy3 dy3Var) {
        wu3 wu3Var;
        boolean z;
        dt4 dt4Var2;
        dt4 dt4Var3 = this.g;
        if (dt4Var3 == null) {
            z = true;
            wu3Var = null;
        } else {
            wu3Var = dt4Var3.x;
            z = false;
        }
        this.g = dt4Var;
        wu3 wu3Var2 = dt4Var.x;
        ev3 ev3Var = this.d;
        if (ev3Var != null) {
            int v = ev3Var.v(dt4Var);
            ct4 a = dt4Var.a();
            a.W = v;
            dt4Var2 = new dt4(a);
        } else {
            dt4Var2 = dt4Var;
        }
        dy3Var.c = dt4Var2;
        dy3Var.b = this.h;
        if (ev3Var != null) {
            if (z || !Objects.equals(wu3Var, wu3Var2)) {
                yu3 yu3Var = this.h;
                bv3 bv3Var = this.e;
                yu3 b = ev3Var.b(bv3Var, dt4Var);
                this.h = b;
                dy3Var.b = b;
                if (yu3Var != null) {
                    yu3Var.c(bv3Var);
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

    public final int F(dy3 dy3Var, wb3 wb3Var, int i, boolean z) {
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
        hf1 hf1Var = this.b;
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
                    dt4 dt4Var = ((b1a) this.c.l(v)).a;
                    if (!z2 && dt4Var == this.g) {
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
                            hf1Var.a = this.l[w];
                            hf1Var.b = this.k[w];
                            hf1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(dt4Var, dy3Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                dt4 dt4Var2 = this.E;
                if (dt4Var2 == null || (!z2 && dt4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(dt4Var2, dy3Var);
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
                y0a y0aVar = this.a;
                hf1 hf1Var2 = this.b;
                if (z6) {
                    y0a.f(y0aVar.e, wb3Var, hf1Var2, y0aVar.c);
                } else {
                    y0aVar.e = y0a.f(y0aVar.e, wb3Var, hf1Var2, y0aVar.c);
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
        y0a y0aVar = this.a;
        j01 j01Var = y0aVar.d;
        if (((tk) j01Var.c) != null) {
            bl2 bl2Var = y0aVar.a;
            synchronized (bl2Var) {
                ((ve3) bl2Var.d).c.z(j01Var);
                j01 j01Var2 = j01Var;
                while (j01Var2 != null) {
                    tk tkVar = (tk) j01Var2.c;
                    tkVar.getClass();
                    bl2Var.G(tkVar);
                    j01Var2 = (j01) j01Var2.d;
                    if (j01Var2 == null || ((tk) j01Var2.c) == null) {
                        j01Var2 = null;
                    }
                }
            }
            j01Var.c = null;
            j01Var.d = null;
        }
        j01 j01Var3 = y0aVar.d;
        int i = y0aVar.b;
        if (((tk) j01Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        evh.q(z2);
        j01Var3.a = 0L;
        j01Var3.b = i;
        j01 j01Var4 = y0aVar.d;
        y0aVar.e = j01Var4;
        y0aVar.f = j01Var4;
        y0aVar.g = 0L;
        y0aVar.a.J();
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
        wq wqVar = this.c;
        SparseArray sparseArray = (SparseArray) wqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((dm9) wqVar.d).accept(sparseArray.valueAt(i2));
        }
        wqVar.b = -1;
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
        y0a y0aVar = this.a;
        y0aVar.e = y0aVar.d;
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
        d1a d1aVar;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        d1a d1aVar2;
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
                        d1aVar = this;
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
                        d1aVar2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        d1aVar2 = this;
                        j3 = j;
                        p = d1aVar2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    d1aVar2.t = j3;
                    d1aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                d1aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            d1aVar = this;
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
                evh.f(z);
                this.s += i;
            }
        }
        z = false;
        evh.f(z);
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
            dt4 dt4Var = this.E;
            if (i4 < ((dt4Var == null || (r6 = dt4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.zwe r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d1a.a(long, int, int, int, zwe):void");
    }

    @Override
    public final void b(z68 z68Var, int i, int i2) {
        while (i > 0) {
            y0a y0aVar = this.a;
            int c = y0aVar.c(i);
            j01 j01Var = y0aVar.f;
            tk tkVar = (tk) j01Var.c;
            z68Var.k(((int) (y0aVar.g - j01Var.a)) + tkVar.b, c, tkVar.a);
            i -= c;
            long j = y0aVar.g + c;
            y0aVar.g = j;
            j01 j01Var2 = y0aVar.f;
            if (j == j01Var2.b) {
                y0aVar.f = (j01) j01Var2.d;
            }
        }
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        y0a y0aVar = this.a;
        int c = y0aVar.c(i);
        j01 j01Var = y0aVar.f;
        tk tkVar = (tk) j01Var.c;
        int read = z83Var.read(tkVar.a, ((int) (y0aVar.g - j01Var.a)) + tkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = y0aVar.g + read;
        y0aVar.g = j;
        j01 j01Var2 = y0aVar.f;
        if (j == j01Var2.b) {
            y0aVar.f = (j01) j01Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, z68 z68Var) {
        emb.f(this, z68Var, i);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override
    public final void g(dt4 dt4Var) {
        boolean z;
        String str;
        boolean z2;
        dt4 q = q(dt4Var);
        boolean z3 = false;
        this.C = false;
        this.D = dt4Var;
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
                    if (((b1a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((b1a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (sm7.h(str) != 1 && sm7.a(str, str2)) {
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
                if (sm7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        c1a c1aVar = this.f;
        if (c1aVar != null && z3) {
            c1aVar.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.zwe r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d1a.h(long, int, long, int, zwe):void");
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
        wq wqVar = this.c;
        SparseArray sparseArray = (SparseArray) wqVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((dm9) wqVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = wqVar.b;
            if (i9 > 0) {
                wqVar.b = i9 - 1;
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
        d1a d1aVar;
        long j2;
        y0a y0aVar = this.a;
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
                                    d1aVar = this;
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
                    d1aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        y0aVar.b(j2);
    }

    public final void l() {
        long j;
        y0a y0aVar = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        y0aVar.b(j);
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
        evh.f(z);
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
        evh.f(z);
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
        wq wqVar = this.c;
        SparseArray sparseArray = (SparseArray) wqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((dm9) wqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(wqVar.b, sparseArray.size() - 1);
        }
        wqVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        j01 j01Var;
        y0a y0aVar = this.a;
        long n = n(i);
        int i2 = y0aVar.b;
        if (n <= y0aVar.g) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        y0aVar.g = n;
        if (n != 0) {
            j01 j01Var2 = y0aVar.d;
            if (n != j01Var2.a) {
                while (true) {
                    int i3 = (y0aVar.g > j01Var2.b ? 1 : (y0aVar.g == j01Var2.b ? 0 : -1));
                    j01Var = (j01) j01Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    j01Var2 = j01Var;
                }
                j01Var.getClass();
                if (((tk) j01Var.c) != null) {
                    bl2 bl2Var = y0aVar.a;
                    synchronized (bl2Var) {
                        ((ve3) bl2Var.d).c.z(j01Var);
                        j01 j01Var3 = j01Var;
                        while (j01Var3 != null) {
                            tk tkVar = (tk) j01Var3.c;
                            tkVar.getClass();
                            bl2Var.G(tkVar);
                            j01Var3 = (j01) j01Var3.d;
                            if (j01Var3 == null || ((tk) j01Var3.c) == null) {
                                j01Var3 = null;
                            }
                        }
                    }
                    j01Var.c = null;
                    j01Var.d = null;
                }
                j01 j01Var4 = new j01(j01Var2.b, i2);
                j01Var2.d = j01Var4;
                if (y0aVar.g == j01Var2.b) {
                    j01Var2 = j01Var4;
                }
                y0aVar.f = j01Var2;
                if (y0aVar.e == j01Var) {
                    y0aVar.e = j01Var4;
                    return;
                }
                return;
            }
        }
        y0aVar.a(y0aVar.d);
        j01 j01Var5 = new j01(y0aVar.g, i2);
        y0aVar.d = j01Var5;
        y0aVar.e = j01Var5;
        y0aVar.f = j01Var5;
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

    public dt4 q(dt4 dt4Var) {
        if (this.I != 0 && dt4Var.y != Long.MAX_VALUE) {
            ct4 a = dt4Var.a();
            a.x = dt4Var.y + this.I;
            return new dt4(a);
        }
        return dt4Var;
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

    public final synchronized dt4 y() {
        dt4 dt4Var;
        if (this.B) {
            dt4Var = null;
        } else {
            dt4Var = this.E;
        }
        return dt4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

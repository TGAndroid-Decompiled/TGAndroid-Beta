package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class m9a implements rkc {
    public boolean C;
    public ew4 D;
    public ew4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final h9a a;
    public final dx3 d;
    public final ax3 e;
    public l9a f;
    public ew4 g;
    public xw3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final xf1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public qkc[] o = new qkc[1000];
    public final lq c = new lq(new xt9((byte) 24));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public m9a(re3 re3Var, dx3 dx3Var, ax3 ax3Var) {
        this.d = dx3Var;
        this.e = ax3Var;
        this.a = new h9a(re3Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        ew4 ew4Var;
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
                if (((k9a) this.c.m(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((ew4Var = this.E) == null || ew4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        xw3 xw3Var = this.h;
        if (xw3Var != null && xw3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        xw3 xw3Var = this.h;
        if (xw3Var != null && xw3Var.e() == 1) {
            ww3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(ew4 ew4Var, bb4 bb4Var) {
        vw3 vw3Var;
        boolean z;
        ew4 ew4Var2;
        ew4 ew4Var3 = this.g;
        if (ew4Var3 == null) {
            z = true;
            vw3Var = null;
        } else {
            vw3Var = ew4Var3.x;
            z = false;
        }
        this.g = ew4Var;
        vw3 vw3Var2 = ew4Var.x;
        dx3 dx3Var = this.d;
        if (dx3Var != null) {
            int X0 = dx3Var.X0(ew4Var);
            dw4 a = ew4Var.a();
            a.W = X0;
            ew4Var2 = new ew4(a);
        } else {
            ew4Var2 = ew4Var;
        }
        bb4Var.c = ew4Var2;
        bb4Var.b = this.h;
        if (dx3Var != null) {
            if (z || !Objects.equals(vw3Var, vw3Var2)) {
                xw3 xw3Var = this.h;
                ax3 ax3Var = this.e;
                xw3 f = dx3Var.f(ax3Var, ew4Var);
                this.h = f;
                bb4Var.b = f;
                if (xw3Var != null) {
                    xw3Var.c(ax3Var);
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

    public final int F(bb4 bb4Var, xd3 xd3Var, int i, boolean z) {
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
        xf1 xf1Var = this.b;
        synchronized (this) {
            xd3Var.d = false;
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
                    ew4 ew4Var = ((k9a) this.c.m(v)).a;
                    if (!z2 && ew4Var == this.g) {
                        int w = w(this.s);
                        if (!B(w)) {
                            xd3Var.d = true;
                            i2 = -3;
                        } else {
                            xd3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                xd3Var.addFlag(536870912);
                            }
                            xd3Var.e = this.n[w];
                            xf1Var.a = this.l[w];
                            xf1Var.b = this.k[w];
                            xf1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(ew4Var, bb4Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                ew4 ew4Var2 = this.E;
                if (ew4Var2 == null || (!z2 && ew4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(ew4Var2, bb4Var);
                }
            } else {
                xd3Var.setFlags(4);
                xd3Var.e = Long.MIN_VALUE;
                i2 = -4;
            }
        }
        if (i2 == -4 && !xd3Var.isEndOfStream()) {
            if ((i & 1) != 0) {
                z6 = true;
            }
            if ((i & 4) == 0) {
                h9a h9aVar = this.a;
                xf1 xf1Var2 = this.b;
                if (z6) {
                    h9a.f(h9aVar.e, xd3Var, xf1Var2, h9aVar.c);
                } else {
                    h9aVar.e = h9a.f(h9aVar.e, xd3Var, xf1Var2, h9aVar.c);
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
        h9a h9aVar = this.a;
        q01 q01Var = h9aVar.d;
        if (((ik) q01Var.c) != null) {
            re3 re3Var = h9aVar.a;
            synchronized (re3Var) {
                ((ug3) re3Var.d).c.z(q01Var);
                q01 q01Var2 = q01Var;
                while (q01Var2 != null) {
                    ik ikVar = (ik) q01Var2.c;
                    ikVar.getClass();
                    re3Var.B(ikVar);
                    q01Var2 = (q01) q01Var2.d;
                    if (q01Var2 == null || ((ik) q01Var2.c) == null) {
                        q01Var2 = null;
                    }
                }
            }
            q01Var.c = null;
            q01Var.d = null;
        }
        q01 q01Var3 = h9aVar.d;
        int i = h9aVar.b;
        if (((ik) q01Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        nif.q(z2);
        q01Var3.a = 0L;
        q01Var3.b = i;
        q01 q01Var4 = h9aVar.d;
        h9aVar.e = q01Var4;
        h9aVar.f = q01Var4;
        h9aVar.g = 0L;
        h9aVar.a.D();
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
        lq lqVar = this.c;
        SparseArray sparseArray = (SparseArray) lqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((xt9) lqVar.d).accept(sparseArray.valueAt(i2));
        }
        lqVar.b = -1;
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
        h9a h9aVar = this.a;
        h9aVar.e = h9aVar.d;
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
        m9a m9aVar;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        m9a m9aVar2;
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
                        m9aVar = this;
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
                        m9aVar2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        m9aVar2 = this;
                        j3 = j;
                        p = m9aVar2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    m9aVar2.t = j3;
                    m9aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                m9aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            m9aVar = this;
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
                nif.f(z);
                this.s += i;
            }
        }
        z = false;
        nif.f(z);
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
            ew4 ew4Var = this.E;
            if (i4 < ((ew4Var == null || (r6 = ew4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.qkc r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m9a.a(long, int, int, int, qkc):void");
    }

    @Override
    public final void b(jd8 jd8Var, int i, int i2) {
        while (i > 0) {
            h9a h9aVar = this.a;
            int c = h9aVar.c(i);
            q01 q01Var = h9aVar.f;
            ik ikVar = (ik) q01Var.c;
            jd8Var.k(((int) (h9aVar.g - q01Var.a)) + ikVar.b, c, ikVar.a);
            i -= c;
            long j = h9aVar.g + c;
            h9aVar.g = j;
            q01 q01Var2 = h9aVar.f;
            if (j == q01Var2.b) {
                h9aVar.f = (q01) q01Var2.d;
            }
        }
    }

    @Override
    public final int c(ab3 ab3Var, int i, boolean z) {
        h9a h9aVar = this.a;
        int c = h9aVar.c(i);
        q01 q01Var = h9aVar.f;
        ik ikVar = (ik) q01Var.c;
        int read = ab3Var.read(ikVar.a, ((int) (h9aVar.g - q01Var.a)) + ikVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = h9aVar.g + read;
        h9aVar.g = j;
        q01 q01Var2 = h9aVar.f;
        if (j == q01Var2.b) {
            h9aVar.f = (q01) q01Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, jd8 jd8Var) {
        cyb.d(this, jd8Var, i);
    }

    @Override
    public final int f(ab3 ab3Var, int i, boolean z) {
        return c(ab3Var, i, z);
    }

    @Override
    public final void g(ew4 ew4Var) {
        boolean z;
        String str;
        boolean z2;
        ew4 q = q(ew4Var);
        boolean z3 = false;
        this.C = false;
        this.D = ew4Var;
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
                    if (((k9a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((k9a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (ns7.h(str) != 1 && ns7.a(str, str2)) {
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
                if (ns7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        l9a l9aVar = this.f;
        if (l9aVar != null && z3) {
            l9aVar.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.qkc r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m9a.h(long, int, long, int, qkc):void");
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
        lq lqVar = this.c;
        SparseArray sparseArray = (SparseArray) lqVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((xt9) lqVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = lqVar.b;
            if (i9 > 0) {
                lqVar.b = i9 - 1;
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
        m9a m9aVar;
        long j2;
        h9a h9aVar = this.a;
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
                                    m9aVar = this;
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
                    m9aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        h9aVar.b(j2);
    }

    public final void l() {
        long j;
        h9a h9aVar = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        h9aVar.b(j);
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
        nif.f(z);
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
        nif.f(z);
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
        lq lqVar = this.c;
        SparseArray sparseArray = (SparseArray) lqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((xt9) lqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(lqVar.b, sparseArray.size() - 1);
        }
        lqVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        q01 q01Var;
        h9a h9aVar = this.a;
        long n = n(i);
        int i2 = h9aVar.b;
        if (n <= h9aVar.g) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        h9aVar.g = n;
        if (n != 0) {
            q01 q01Var2 = h9aVar.d;
            if (n != q01Var2.a) {
                while (true) {
                    int i3 = (h9aVar.g > q01Var2.b ? 1 : (h9aVar.g == q01Var2.b ? 0 : -1));
                    q01Var = (q01) q01Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    q01Var2 = q01Var;
                }
                q01Var.getClass();
                if (((ik) q01Var.c) != null) {
                    re3 re3Var = h9aVar.a;
                    synchronized (re3Var) {
                        ((ug3) re3Var.d).c.z(q01Var);
                        q01 q01Var3 = q01Var;
                        while (q01Var3 != null) {
                            ik ikVar = (ik) q01Var3.c;
                            ikVar.getClass();
                            re3Var.B(ikVar);
                            q01Var3 = (q01) q01Var3.d;
                            if (q01Var3 == null || ((ik) q01Var3.c) == null) {
                                q01Var3 = null;
                            }
                        }
                    }
                    q01Var.c = null;
                    q01Var.d = null;
                }
                q01 q01Var4 = new q01(q01Var2.b, i2);
                q01Var2.d = q01Var4;
                if (h9aVar.g == q01Var2.b) {
                    q01Var2 = q01Var4;
                }
                h9aVar.f = q01Var2;
                if (h9aVar.e == q01Var) {
                    h9aVar.e = q01Var4;
                    return;
                }
                return;
            }
        }
        h9aVar.a(h9aVar.d);
        q01 q01Var5 = new q01(h9aVar.g, i2);
        h9aVar.d = q01Var5;
        h9aVar.e = q01Var5;
        h9aVar.f = q01Var5;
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

    public ew4 q(ew4 ew4Var) {
        if (this.I != 0 && ew4Var.y != Long.MAX_VALUE) {
            dw4 a = ew4Var.a();
            a.x = ew4Var.y + this.I;
            return new ew4(a);
        }
        return ew4Var;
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

    public final synchronized ew4 y() {
        ew4 ew4Var;
        if (this.B) {
            ew4Var = null;
        } else {
            ew4Var = this.E;
        }
        return ew4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
public class aba implements vmc {
    public boolean C;
    public ix4 D;
    public ix4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final vaa a;
    public final ly3 d;
    public final iy3 e;
    public zaa f;
    public ix4 g;
    public fy3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final wg1 b = new Object();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public umc[] o = new umc[1000];
    public final lr c = new lr(new ov9((byte) 24));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public aba(b73 b73Var, ly3 ly3Var, iy3 iy3Var) {
        this.d = ly3Var;
        this.e = iy3Var;
        this.a = new vaa(b73Var);
    }

    public final synchronized boolean A(boolean z) {
        boolean z2;
        ix4 ix4Var;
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
                if (((yaa) this.c.m(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((ix4Var = this.E) == null || ix4Var == this.g)) {
            z4 = false;
        }
        return z4;
    }

    public final boolean B(int i) {
        fy3 fy3Var = this.h;
        if (fy3Var != null && fy3Var.e() != 4) {
            if ((this.m[i] & 1073741824) != 0 || !this.h.b()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void C() {
        fy3 fy3Var = this.h;
        if (fy3Var != null && fy3Var.e() == 1) {
            ey3 g = this.h.g();
            g.getClass();
            throw g;
        }
    }

    public final void D(ix4 ix4Var, aj4 aj4Var) {
        dy3 dy3Var;
        boolean z;
        ix4 ix4Var2;
        ix4 ix4Var3 = this.g;
        if (ix4Var3 == null) {
            z = true;
            dy3Var = null;
        } else {
            dy3Var = ix4Var3.x;
            z = false;
        }
        this.g = ix4Var;
        dy3 dy3Var2 = ix4Var.x;
        ly3 ly3Var = this.d;
        if (ly3Var != null) {
            int E0 = ly3Var.E0(ix4Var);
            hx4 a = ix4Var.a();
            a.W = E0;
            ix4Var2 = new ix4(a);
        } else {
            ix4Var2 = ix4Var;
        }
        aj4Var.c = ix4Var2;
        aj4Var.b = this.h;
        if (ly3Var != null) {
            if (z || !Objects.equals(dy3Var, dy3Var2)) {
                fy3 fy3Var = this.h;
                iy3 iy3Var = this.e;
                fy3 g = ly3Var.g(iy3Var, ix4Var);
                this.h = g;
                aj4Var.b = g;
                if (fy3Var != null) {
                    fy3Var.c(iy3Var);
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

    public final int F(aj4 aj4Var, bf3 bf3Var, int i, boolean z) {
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
        wg1 wg1Var = this.b;
        synchronized (this) {
            bf3Var.d = false;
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
                    ix4 ix4Var = ((yaa) this.c.m(v)).a;
                    if (!z2 && ix4Var == this.g) {
                        int w = w(this.s);
                        if (!B(w)) {
                            bf3Var.d = true;
                            i2 = -3;
                        } else {
                            bf3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                bf3Var.addFlag(536870912);
                            }
                            bf3Var.e = this.n[w];
                            wg1Var.a = this.l[w];
                            wg1Var.b = this.k[w];
                            wg1Var.c = this.o[w];
                            i2 = -4;
                        }
                    } else {
                        D(ix4Var, aj4Var);
                    }
                }
            }
            if (!z && !this.z && !z3) {
                ix4 ix4Var2 = this.E;
                if (ix4Var2 == null || (!z2 && ix4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(ix4Var2, aj4Var);
                }
            } else {
                bf3Var.setFlags(4);
                bf3Var.e = Long.MIN_VALUE;
                i2 = -4;
            }
        }
        if (i2 == -4 && !bf3Var.isEndOfStream()) {
            if ((i & 1) != 0) {
                z6 = true;
            }
            if ((i & 4) == 0) {
                vaa vaaVar = this.a;
                wg1 wg1Var2 = this.b;
                if (z6) {
                    vaa.f(vaaVar.e, bf3Var, wg1Var2, vaaVar.c);
                } else {
                    vaaVar.e = vaa.f(vaaVar.e, bf3Var, wg1Var2, vaaVar.c);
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
        vaa vaaVar = this.a;
        q11 q11Var = vaaVar.d;
        if (((il) q11Var.c) != null) {
            b73 b73Var = vaaVar.a;
            synchronized (b73Var) {
                ((yh3) b73Var.d).c.z(q11Var);
                q11 q11Var2 = q11Var;
                while (q11Var2 != null) {
                    il ilVar = (il) q11Var2.c;
                    ilVar.getClass();
                    b73Var.z(ilVar);
                    q11Var2 = (q11) q11Var2.d;
                    if (q11Var2 == null || ((il) q11Var2.c) == null) {
                        q11Var2 = null;
                    }
                }
            }
            q11Var.c = null;
            q11Var.d = null;
        }
        q11 q11Var3 = vaaVar.d;
        int i = vaaVar.b;
        if (((il) q11Var3.c) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        alf.q(z2);
        q11Var3.a = 0L;
        q11Var3.b = i;
        q11 q11Var4 = vaaVar.d;
        vaaVar.e = q11Var4;
        vaaVar.f = q11Var4;
        vaaVar.g = 0L;
        vaaVar.a.B();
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
        lr lrVar = this.c;
        SparseArray sparseArray = (SparseArray) lrVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((ov9) lrVar.d).accept(sparseArray.valueAt(i2));
        }
        lrVar.b = -1;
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
        vaa vaaVar = this.a;
        vaaVar.e = vaaVar.d;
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
        aba abaVar;
        Throwable th;
        int w;
        long j2;
        boolean z2;
        aba abaVar2;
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
                        abaVar = this;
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
                        abaVar2 = this;
                        p = i6;
                        j3 = j;
                    } else {
                        int i7 = i3 - i2;
                        abaVar2 = this;
                        j3 = j;
                        p = abaVar2.p(w, i7, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    abaVar2.t = j3;
                    abaVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                abaVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            abaVar = this;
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
                alf.f(z);
                this.s += i;
            }
        }
        z = false;
        alf.f(z);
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
            ix4 ix4Var = this.E;
            if (i4 < ((ix4Var == null || (r6 = ix4Var.v) == -1) ? 16 : 16) + 1 && !z && !z2) {
                return;
            }
            this.x = i3;
            this.y = -1;
        }
    }

    @Override
    public final void a(long r13, int r15, int r16, int r17, defpackage.umc r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aba.a(long, int, int, int, umc):void");
    }

    @Override
    public final void b(ye8 ye8Var, int i, int i2) {
        while (i > 0) {
            vaa vaaVar = this.a;
            int c = vaaVar.c(i);
            q11 q11Var = vaaVar.f;
            il ilVar = (il) q11Var.c;
            ye8Var.k(((int) (vaaVar.g - q11Var.a)) + ilVar.b, c, ilVar.a);
            i -= c;
            long j = vaaVar.g + c;
            vaaVar.g = j;
            q11 q11Var2 = vaaVar.f;
            if (j == q11Var2.b) {
                vaaVar.f = (q11) q11Var2.d;
            }
        }
    }

    @Override
    public final int c(ec3 ec3Var, int i, boolean z) {
        vaa vaaVar = this.a;
        int c = vaaVar.c(i);
        q11 q11Var = vaaVar.f;
        il ilVar = (il) q11Var.c;
        int read = ec3Var.read(ilVar.a, ((int) (vaaVar.g - q11Var.a)) + ilVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = vaaVar.g + read;
        vaaVar.g = j;
        q11 q11Var2 = vaaVar.f;
        if (j == q11Var2.b) {
            vaaVar.f = (q11) q11Var2.d;
        }
        return read;
    }

    @Override
    public final void e(int i, ye8 ye8Var) {
        xyb.e(this, ye8Var, i);
    }

    @Override
    public final int f(ec3 ec3Var, int i, boolean z) {
        return c(ec3Var, i, z);
    }

    @Override
    public final void g(ix4 ix4Var) {
        boolean z;
        String str;
        boolean z2;
        ix4 q = q(ix4Var);
        boolean z3 = false;
        this.C = false;
        this.D = ix4Var;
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
                    if (((yaa) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((yaa) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z4 = this.G;
                        str = q.t;
                        String str2 = q.l;
                        if (zt7.h(str) != 1 && zt7.a(str, str2)) {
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
                if (zt7.h(str) != 1) {
                }
                z2 = false;
                this.G = z42 & z2;
                this.H = false;
                z3 = true;
            }
        }
        zaa zaaVar = this.f;
        if (zaaVar != null && z3) {
            zaaVar.a();
        }
    }

    public final synchronized void h(long r9, int r11, long r12, int r14, defpackage.umc r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aba.h(long, int, long, int, umc):void");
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
        lr lrVar = this.c;
        SparseArray sparseArray = (SparseArray) lrVar.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((ov9) lrVar.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = lrVar.b;
            if (i9 > 0) {
                lrVar.b = i9 - 1;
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
        aba abaVar;
        long j2;
        vaa vaaVar = this.a;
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
                                    abaVar = this;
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
                    abaVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        vaaVar.b(j2);
    }

    public final void l() {
        long j;
        vaa vaaVar = this.a;
        synchronized (this) {
            int i = this.p;
            if (i == 0) {
                j = -1;
            } else {
                j = j(i);
            }
        }
        vaaVar.b(j);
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
        alf.f(z);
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
        alf.f(z);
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
        lr lrVar = this.c;
        SparseArray sparseArray = (SparseArray) lrVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((ov9) lrVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i4 = Math.min(lrVar.b, sparseArray.size() - 1);
        }
        lrVar.b = i4;
        int i6 = this.p;
        if (i6 != 0) {
            return this.k[w(i6 - 1)] + this.l[w];
        }
        return 0L;
    }

    public final void o(int i) {
        boolean z;
        q11 q11Var;
        vaa vaaVar = this.a;
        long n = n(i);
        int i2 = vaaVar.b;
        if (n <= vaaVar.g) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        vaaVar.g = n;
        if (n != 0) {
            q11 q11Var2 = vaaVar.d;
            if (n != q11Var2.a) {
                while (true) {
                    int i3 = (vaaVar.g > q11Var2.b ? 1 : (vaaVar.g == q11Var2.b ? 0 : -1));
                    q11Var = (q11) q11Var2.d;
                    if (i3 <= 0) {
                        break;
                    }
                    q11Var2 = q11Var;
                }
                q11Var.getClass();
                if (((il) q11Var.c) != null) {
                    b73 b73Var = vaaVar.a;
                    synchronized (b73Var) {
                        ((yh3) b73Var.d).c.z(q11Var);
                        q11 q11Var3 = q11Var;
                        while (q11Var3 != null) {
                            il ilVar = (il) q11Var3.c;
                            ilVar.getClass();
                            b73Var.z(ilVar);
                            q11Var3 = (q11) q11Var3.d;
                            if (q11Var3 == null || ((il) q11Var3.c) == null) {
                                q11Var3 = null;
                            }
                        }
                    }
                    q11Var.c = null;
                    q11Var.d = null;
                }
                q11 q11Var4 = new q11(q11Var2.b, i2);
                q11Var2.d = q11Var4;
                if (vaaVar.g == q11Var2.b) {
                    q11Var2 = q11Var4;
                }
                vaaVar.f = q11Var2;
                if (vaaVar.e == q11Var) {
                    vaaVar.e = q11Var4;
                    return;
                }
                return;
            }
        }
        vaaVar.a(vaaVar.d);
        q11 q11Var5 = new q11(vaaVar.g, i2);
        vaaVar.d = q11Var5;
        vaaVar.e = q11Var5;
        vaaVar.f = q11Var5;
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

    public ix4 q(ix4 ix4Var) {
        if (this.I != 0 && ix4Var.y != Long.MAX_VALUE) {
            hx4 a = ix4Var.a();
            a.x = ix4Var.y + this.I;
            return new ix4(a);
        }
        return ix4Var;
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

    public final synchronized ix4 y() {
        ix4 ix4Var;
        if (this.B) {
            ix4Var = null;
        } else {
            ix4Var = this.E;
        }
        return ix4Var;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override
    public final void d(long j) {
    }
}

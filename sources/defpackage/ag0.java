package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class ag0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public ag0(nm2 nm2Var) {
        this.c = 0;
        Charset charset = lv5.a;
        this.d = nm2Var;
        nm2Var.b = this;
    }

    public static void F(int i) {
        if ((i & 3) == 0) {
            return;
        }
        throw new IOException("Failed to parse the message.");
    }

    public static void G(int i) {
        if ((i & 7) == 0) {
            return;
        }
        throw new IOException("Failed to parse the message.");
    }

    public final void A(int i) {
        if (((nm2) this.d).b() == i) {
            return;
        }
        throw xv5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw xv5.b();
    }

    public final synchronized void C(int i) {
        boolean z;
        if (i < this.a) {
            z = true;
        } else {
            z = false;
        }
        this.a = i;
        if (z) {
            E();
        }
    }

    public final boolean D() {
        int i;
        nm2 nm2Var = (nm2) this.d;
        if (!nm2Var.c() && (i = this.a) != this.b) {
            return nm2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, hic.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((vj[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized vj a() {
        vj vjVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            vjVar = ((vj[]) this.d)[i3];
            vjVar.getClass();
            ((vj[]) this.d)[this.c] = null;
        } else {
            vj vjVar2 = new vj(0, new byte[65536]);
            vj[] vjVarArr = (vj[]) this.d;
            if (i > vjVarArr.length) {
                this.d = (vj[]) Arrays.copyOf(vjVarArr, vjVarArr.length << 1);
            }
            vjVar = vjVar2;
        }
        return vjVar;
    }

    public final bg0 b() {
        return ((bg0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((nm2) this.d).u();
            this.a = i;
        }
        if (i != 0 && i != this.b) {
            return i >>> 3;
        }
        return Integer.MAX_VALUE;
    }

    public final byte[][] d(int i, int i2) {
        int i3 = this.b * i2;
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, i3, this.c * i);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            byte[] bArr2 = ((bg0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, pz9 pz9Var, x94 x94Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            pz9Var.h(obj, this, x94Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, pz9 pz9Var, x94 x94Var) {
        nm2 nm2Var = (nm2) this.d;
        int v = nm2Var.v();
        if (nm2Var.a < 100) {
            int e = nm2Var.e(v);
            nm2Var.a++;
            pz9Var.h(obj, this, x94Var);
            nm2Var.a(0);
            nm2Var.a--;
            nm2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = nm2Var.b() + nm2Var.v();
                do {
                    kv5Var.add(Boolean.valueOf(nm2Var.f()));
                } while (nm2Var.b() < b);
                A(b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Boolean.valueOf(nm2Var.f()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final m61 h() {
        B(2);
        return ((nm2) this.d).g();
    }

    public final void i(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                kv5Var.add(h());
                if (nm2Var.c()) {
                    return;
                }
                u = nm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw xv5.b();
    }

    public final void j(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = nm2Var.v();
                G(v);
                int b = nm2Var.b() + v;
                do {
                    kv5Var.add(Double.valueOf(nm2Var.h()));
                } while (nm2Var.b() < b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Double.valueOf(nm2Var.h()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = nm2Var.b() + nm2Var.v();
                do {
                    kv5Var.add(Integer.valueOf(nm2Var.i()));
                } while (nm2Var.b() < b);
                A(b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Integer.valueOf(nm2Var.i()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(s9d s9dVar, Class cls, x94 x94Var) {
        nm2 nm2Var = (nm2) this.d;
        switch (s9dVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(nm2Var.h());
            case 1:
                B(5);
                return Float.valueOf(nm2Var.l());
            case 2:
                B(0);
                return Long.valueOf(nm2Var.n());
            case 3:
                B(0);
                return Long.valueOf(nm2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(nm2Var.m());
            case 5:
                B(1);
                return Long.valueOf(nm2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(nm2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(nm2Var.f());
            case 8:
                B(2);
                return nm2Var.t();
            case 9:
            default:
                pf6.i("unsupported field type.");
                return null;
            case 10:
                B(2);
                pz9 a = y19.c.a(cls);
                tx4 a2 = a.a();
                f(a2, a, x94Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(nm2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(nm2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(nm2Var.o());
            case 15:
                B(1);
                return Long.valueOf(nm2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(nm2Var.q());
            case 17:
                B(0);
                return Long.valueOf(nm2Var.r());
        }
    }

    public final void m(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    kv5Var.add(Integer.valueOf(nm2Var.j()));
                    if (!nm2Var.c()) {
                        u = nm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw xv5.b();
        }
        int v = nm2Var.v();
        F(v);
        int b = nm2Var.b() + v;
        do {
            kv5Var.add(Integer.valueOf(nm2Var.j()));
        } while (nm2Var.b() < b);
    }

    public final void n(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = nm2Var.v();
                G(v);
                int b = nm2Var.b() + v;
                do {
                    kv5Var.add(Long.valueOf(nm2Var.k()));
                } while (nm2Var.b() < b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Long.valueOf(nm2Var.k()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    kv5Var.add(Float.valueOf(nm2Var.l()));
                    if (!nm2Var.c()) {
                        u = nm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw xv5.b();
        }
        int v = nm2Var.v();
        F(v);
        int b = nm2Var.b() + v;
        do {
            kv5Var.add(Float.valueOf(nm2Var.l()));
        } while (nm2Var.b() < b);
    }

    public final void p(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = nm2Var.b() + nm2Var.v();
                do {
                    kv5Var.add(Integer.valueOf(nm2Var.m()));
                } while (nm2Var.b() < b);
                A(b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Integer.valueOf(nm2Var.m()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = nm2Var.b() + nm2Var.v();
                do {
                    kv5Var.add(Long.valueOf(nm2Var.n()));
                } while (nm2Var.b() < b);
                A(b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Long.valueOf(nm2Var.n()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    kv5Var.add(Integer.valueOf(nm2Var.o()));
                    if (!nm2Var.c()) {
                        u = nm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw xv5.b();
        }
        int v = nm2Var.v();
        F(v);
        int b = nm2Var.b() + v;
        do {
            kv5Var.add(Integer.valueOf(nm2Var.o()));
        } while (nm2Var.b() < b);
    }

    public final void s(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = nm2Var.v();
                G(v);
                int b = nm2Var.b() + v;
                do {
                    kv5Var.add(Long.valueOf(nm2Var.p()));
                } while (nm2Var.b() < b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Long.valueOf(nm2Var.p()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = nm2Var.b() + nm2Var.v();
                do {
                    kv5Var.add(Integer.valueOf(nm2Var.q()));
                } while (nm2Var.b() < b);
                A(b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Integer.valueOf(nm2Var.q()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = nm2Var.b() + nm2Var.v();
                do {
                    kv5Var.add(Long.valueOf(nm2Var.r()));
                } while (nm2Var.b() < b);
                A(b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Long.valueOf(nm2Var.r()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(kv5 kv5Var, boolean z) {
        String s;
        int u;
        nm2 nm2Var = (nm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = nm2Var.t();
                } else {
                    B(2);
                    s = nm2Var.s();
                }
                kv5Var.add(s);
                if (nm2Var.c()) {
                    return;
                }
                u = nm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw xv5.b();
    }

    public final void w(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = nm2Var.b() + nm2Var.v();
                do {
                    kv5Var.add(Integer.valueOf(nm2Var.v()));
                } while (nm2Var.b() < b);
                A(b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Integer.valueOf(nm2Var.v()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(kv5 kv5Var) {
        int u;
        nm2 nm2Var = (nm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = nm2Var.b() + nm2Var.v();
                do {
                    kv5Var.add(Long.valueOf(nm2Var.w()));
                } while (nm2Var.b() < b);
                A(b);
                return;
            }
            throw xv5.b();
        }
        do {
            kv5Var.add(Long.valueOf(nm2Var.w()));
            if (nm2Var.c()) {
                return;
            }
            u = nm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(vj vjVar) {
        int i = this.c;
        this.c = i + 1;
        ((vj[]) this.d)[i] = vjVar;
        this.b--;
    }

    public final synchronized void z(sz0 sz0Var) {
        while (sz0Var != null) {
            int i = this.c;
            this.c = i + 1;
            vj vjVar = (vj) sz0Var.c;
            vjVar.getClass();
            ((vj[]) this.d)[i] = vjVar;
            this.b--;
            sz0Var = (sz0) sz0Var.d;
            if (sz0Var == null || ((vj) sz0Var.c) == null) {
                sz0Var = null;
            }
        }
    }

    public ag0() {
        this.c = 0;
        this.d = new vj[100];
    }
}

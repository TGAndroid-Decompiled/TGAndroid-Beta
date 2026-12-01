package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class mf0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public mf0(yl2 yl2Var) {
        this.c = 0;
        Charset charset = qu5.a;
        this.d = yl2Var;
        yl2Var.b = this;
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
        if (((yl2) this.d).b() == i) {
            return;
        }
        throw cv5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw cv5.b();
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
        yl2 yl2Var = (yl2) this.d;
        if (!yl2Var.c() && (i = this.a) != this.b) {
            return yl2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, jhc.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((mj[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized mj a() {
        mj mjVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            mjVar = ((mj[]) this.d)[i3];
            mjVar.getClass();
            ((mj[]) this.d)[this.c] = null;
        } else {
            mj mjVar2 = new mj(0, new byte[65536]);
            mj[] mjVarArr = (mj[]) this.d;
            if (i > mjVarArr.length) {
                this.d = (mj[]) Arrays.copyOf(mjVarArr, mjVarArr.length << 1);
            }
            mjVar = mjVar2;
        }
        return mjVar;
    }

    public final nf0 b() {
        return ((nf0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((yl2) this.d).u();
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
            byte[] bArr2 = ((nf0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, yy9 yy9Var, c94 c94Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            yy9Var.h(obj, this, c94Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, yy9 yy9Var, c94 c94Var) {
        yl2 yl2Var = (yl2) this.d;
        int v = yl2Var.v();
        if (yl2Var.a < 100) {
            int e = yl2Var.e(v);
            yl2Var.a++;
            yy9Var.h(obj, this, c94Var);
            yl2Var.a(0);
            yl2Var.a--;
            yl2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = yl2Var.b() + yl2Var.v();
                do {
                    pu5Var.add(Boolean.valueOf(yl2Var.f()));
                } while (yl2Var.b() < b);
                A(b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Boolean.valueOf(yl2Var.f()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final z51 h() {
        B(2);
        return ((yl2) this.d).g();
    }

    public final void i(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        if ((this.a & 7) == 2) {
            do {
                pu5Var.add(h());
                if (yl2Var.c()) {
                    return;
                }
                u = yl2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw cv5.b();
    }

    public final void j(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = yl2Var.v();
                G(v);
                int b = yl2Var.b() + v;
                do {
                    pu5Var.add(Double.valueOf(yl2Var.h()));
                } while (yl2Var.b() < b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Double.valueOf(yl2Var.h()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = yl2Var.b() + yl2Var.v();
                do {
                    pu5Var.add(Integer.valueOf(yl2Var.i()));
                } while (yl2Var.b() < b);
                A(b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Integer.valueOf(yl2Var.i()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(t8d t8dVar, Class cls, c94 c94Var) {
        yl2 yl2Var = (yl2) this.d;
        switch (t8dVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(yl2Var.h());
            case 1:
                B(5);
                return Float.valueOf(yl2Var.l());
            case 2:
                B(0);
                return Long.valueOf(yl2Var.n());
            case 3:
                B(0);
                return Long.valueOf(yl2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(yl2Var.m());
            case 5:
                B(1);
                return Long.valueOf(yl2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(yl2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(yl2Var.f());
            case 8:
                B(2);
                return yl2Var.t();
            case 9:
            default:
                ue6.j("unsupported field type.");
                return null;
            case 10:
                B(2);
                yy9 a = g19.c.a(cls);
                yw4 a2 = a.a();
                f(a2, a, c94Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(yl2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(yl2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(yl2Var.o());
            case 15:
                B(1);
                return Long.valueOf(yl2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(yl2Var.q());
            case 17:
                B(0);
                return Long.valueOf(yl2Var.r());
        }
    }

    public final void m(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    pu5Var.add(Integer.valueOf(yl2Var.j()));
                    if (!yl2Var.c()) {
                        u = yl2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw cv5.b();
        }
        int v = yl2Var.v();
        F(v);
        int b = yl2Var.b() + v;
        do {
            pu5Var.add(Integer.valueOf(yl2Var.j()));
        } while (yl2Var.b() < b);
    }

    public final void n(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = yl2Var.v();
                G(v);
                int b = yl2Var.b() + v;
                do {
                    pu5Var.add(Long.valueOf(yl2Var.k()));
                } while (yl2Var.b() < b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Long.valueOf(yl2Var.k()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    pu5Var.add(Float.valueOf(yl2Var.l()));
                    if (!yl2Var.c()) {
                        u = yl2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw cv5.b();
        }
        int v = yl2Var.v();
        F(v);
        int b = yl2Var.b() + v;
        do {
            pu5Var.add(Float.valueOf(yl2Var.l()));
        } while (yl2Var.b() < b);
    }

    public final void p(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = yl2Var.b() + yl2Var.v();
                do {
                    pu5Var.add(Integer.valueOf(yl2Var.m()));
                } while (yl2Var.b() < b);
                A(b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Integer.valueOf(yl2Var.m()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = yl2Var.b() + yl2Var.v();
                do {
                    pu5Var.add(Long.valueOf(yl2Var.n()));
                } while (yl2Var.b() < b);
                A(b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Long.valueOf(yl2Var.n()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    pu5Var.add(Integer.valueOf(yl2Var.o()));
                    if (!yl2Var.c()) {
                        u = yl2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw cv5.b();
        }
        int v = yl2Var.v();
        F(v);
        int b = yl2Var.b() + v;
        do {
            pu5Var.add(Integer.valueOf(yl2Var.o()));
        } while (yl2Var.b() < b);
    }

    public final void s(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = yl2Var.v();
                G(v);
                int b = yl2Var.b() + v;
                do {
                    pu5Var.add(Long.valueOf(yl2Var.p()));
                } while (yl2Var.b() < b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Long.valueOf(yl2Var.p()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = yl2Var.b() + yl2Var.v();
                do {
                    pu5Var.add(Integer.valueOf(yl2Var.q()));
                } while (yl2Var.b() < b);
                A(b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Integer.valueOf(yl2Var.q()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = yl2Var.b() + yl2Var.v();
                do {
                    pu5Var.add(Long.valueOf(yl2Var.r()));
                } while (yl2Var.b() < b);
                A(b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Long.valueOf(yl2Var.r()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(pu5 pu5Var, boolean z) {
        String s;
        int u;
        yl2 yl2Var = (yl2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = yl2Var.t();
                } else {
                    B(2);
                    s = yl2Var.s();
                }
                pu5Var.add(s);
                if (yl2Var.c()) {
                    return;
                }
                u = yl2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw cv5.b();
    }

    public final void w(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = yl2Var.b() + yl2Var.v();
                do {
                    pu5Var.add(Integer.valueOf(yl2Var.v()));
                } while (yl2Var.b() < b);
                A(b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Integer.valueOf(yl2Var.v()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(pu5 pu5Var) {
        int u;
        yl2 yl2Var = (yl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = yl2Var.b() + yl2Var.v();
                do {
                    pu5Var.add(Long.valueOf(yl2Var.w()));
                } while (yl2Var.b() < b);
                A(b);
                return;
            }
            throw cv5.b();
        }
        do {
            pu5Var.add(Long.valueOf(yl2Var.w()));
            if (yl2Var.c()) {
                return;
            }
            u = yl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(mj mjVar) {
        int i = this.c;
        this.c = i + 1;
        ((mj[]) this.d)[i] = mjVar;
        this.b--;
    }

    public final synchronized void z(fz0 fz0Var) {
        while (fz0Var != null) {
            int i = this.c;
            this.c = i + 1;
            mj mjVar = (mj) fz0Var.c;
            mjVar.getClass();
            ((mj[]) this.d)[i] = mjVar;
            this.b--;
            fz0Var = (fz0) fz0Var.d;
            if (fz0Var == null || ((mj) fz0Var.c) == null) {
                fz0Var = null;
            }
        }
    }

    public mf0() {
        this.c = 0;
        this.d = new mj[100];
    }
}

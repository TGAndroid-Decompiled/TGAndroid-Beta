package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class cf0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public cf0(el2 el2Var) {
        this.c = 0;
        Charset charset = ps5.a;
        this.d = el2Var;
        el2Var.b = this;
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
        if (((el2) this.d).b() == i) {
            return;
        }
        throw bt5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw bt5.b();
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
        el2 el2Var = (el2) this.d;
        if (!el2Var.c() && (i = this.a) != this.b) {
            return el2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, xec.g(this.a, 65536) - this.b);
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

    public final df0 b() {
        return ((df0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((el2) this.d).u();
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
            byte[] bArr2 = ((df0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, ow9 ow9Var, e84 e84Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            ow9Var.i(obj, this, e84Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, ow9 ow9Var, e84 e84Var) {
        el2 el2Var = (el2) this.d;
        int v = el2Var.v();
        if (el2Var.a < 100) {
            int e = el2Var.e(v);
            el2Var.a++;
            ow9Var.i(obj, this, e84Var);
            el2Var.a(0);
            el2Var.a--;
            el2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = el2Var.b() + el2Var.v();
                do {
                    os5Var.add(Boolean.valueOf(el2Var.f()));
                } while (el2Var.b() < b);
                A(b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Boolean.valueOf(el2Var.f()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final o51 h() {
        B(2);
        return ((el2) this.d).g();
    }

    public final void i(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        if ((this.a & 7) == 2) {
            do {
                os5Var.add(h());
                if (el2Var.c()) {
                    return;
                }
                u = el2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw bt5.b();
    }

    public final void j(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = el2Var.v();
                G(v);
                int b = el2Var.b() + v;
                do {
                    os5Var.add(Double.valueOf(el2Var.h()));
                } while (el2Var.b() < b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Double.valueOf(el2Var.h()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = el2Var.b() + el2Var.v();
                do {
                    os5Var.add(Integer.valueOf(el2Var.i()));
                } while (el2Var.b() < b);
                A(b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Integer.valueOf(el2Var.i()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(x5d x5dVar, Class cls, e84 e84Var) {
        el2 el2Var = (el2) this.d;
        switch (x5dVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(el2Var.h());
            case 1:
                B(5);
                return Float.valueOf(el2Var.l());
            case 2:
                B(0);
                return Long.valueOf(el2Var.n());
            case 3:
                B(0);
                return Long.valueOf(el2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(el2Var.m());
            case 5:
                B(1);
                return Long.valueOf(el2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(el2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(el2Var.f());
            case 8:
                B(2);
                return el2Var.t();
            case 9:
            default:
                kr5.i("unsupported field type.");
                return null;
            case 10:
                B(2);
                ow9 a = uy8.c.a(cls);
                gv4 a2 = a.a();
                f(a2, a, e84Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(el2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(el2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(el2Var.o());
            case 15:
                B(1);
                return Long.valueOf(el2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(el2Var.q());
            case 17:
                B(0);
                return Long.valueOf(el2Var.r());
        }
    }

    public final void m(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    os5Var.add(Integer.valueOf(el2Var.j()));
                    if (!el2Var.c()) {
                        u = el2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw bt5.b();
        }
        int v = el2Var.v();
        F(v);
        int b = el2Var.b() + v;
        do {
            os5Var.add(Integer.valueOf(el2Var.j()));
        } while (el2Var.b() < b);
    }

    public final void n(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = el2Var.v();
                G(v);
                int b = el2Var.b() + v;
                do {
                    os5Var.add(Long.valueOf(el2Var.k()));
                } while (el2Var.b() < b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Long.valueOf(el2Var.k()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    os5Var.add(Float.valueOf(el2Var.l()));
                    if (!el2Var.c()) {
                        u = el2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw bt5.b();
        }
        int v = el2Var.v();
        F(v);
        int b = el2Var.b() + v;
        do {
            os5Var.add(Float.valueOf(el2Var.l()));
        } while (el2Var.b() < b);
    }

    public final void p(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = el2Var.b() + el2Var.v();
                do {
                    os5Var.add(Integer.valueOf(el2Var.m()));
                } while (el2Var.b() < b);
                A(b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Integer.valueOf(el2Var.m()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = el2Var.b() + el2Var.v();
                do {
                    os5Var.add(Long.valueOf(el2Var.n()));
                } while (el2Var.b() < b);
                A(b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Long.valueOf(el2Var.n()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    os5Var.add(Integer.valueOf(el2Var.o()));
                    if (!el2Var.c()) {
                        u = el2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw bt5.b();
        }
        int v = el2Var.v();
        F(v);
        int b = el2Var.b() + v;
        do {
            os5Var.add(Integer.valueOf(el2Var.o()));
        } while (el2Var.b() < b);
    }

    public final void s(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = el2Var.v();
                G(v);
                int b = el2Var.b() + v;
                do {
                    os5Var.add(Long.valueOf(el2Var.p()));
                } while (el2Var.b() < b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Long.valueOf(el2Var.p()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = el2Var.b() + el2Var.v();
                do {
                    os5Var.add(Integer.valueOf(el2Var.q()));
                } while (el2Var.b() < b);
                A(b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Integer.valueOf(el2Var.q()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = el2Var.b() + el2Var.v();
                do {
                    os5Var.add(Long.valueOf(el2Var.r()));
                } while (el2Var.b() < b);
                A(b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Long.valueOf(el2Var.r()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(os5 os5Var, boolean z) {
        String s;
        int u;
        el2 el2Var = (el2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = el2Var.t();
                } else {
                    B(2);
                    s = el2Var.s();
                }
                os5Var.add(s);
                if (el2Var.c()) {
                    return;
                }
                u = el2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw bt5.b();
    }

    public final void w(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = el2Var.b() + el2Var.v();
                do {
                    os5Var.add(Integer.valueOf(el2Var.v()));
                } while (el2Var.b() < b);
                A(b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Integer.valueOf(el2Var.v()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(os5 os5Var) {
        int u;
        el2 el2Var = (el2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = el2Var.b() + el2Var.v();
                do {
                    os5Var.add(Long.valueOf(el2Var.w()));
                } while (el2Var.b() < b);
                A(b);
                return;
            }
            throw bt5.b();
        }
        do {
            os5Var.add(Long.valueOf(el2Var.w()));
            if (el2Var.c()) {
                return;
            }
            u = el2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(mj mjVar) {
        int i = this.c;
        this.c = i + 1;
        ((mj[]) this.d)[i] = mjVar;
        this.b--;
    }

    public final synchronized void z(uy0 uy0Var) {
        while (uy0Var != null) {
            int i = this.c;
            this.c = i + 1;
            mj mjVar = (mj) uy0Var.c;
            mjVar.getClass();
            ((mj[]) this.d)[i] = mjVar;
            this.b--;
            uy0Var = (uy0) uy0Var.d;
            if (uy0Var == null || ((mj) uy0Var.c) == null) {
                uy0Var = null;
            }
        }
    }

    public cf0() {
        this.c = 0;
        this.d = new mj[100];
    }
}

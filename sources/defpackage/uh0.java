package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class uh0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public uh0(ep2 ep2Var) {
        this.c = 0;
        Charset charset = d46.a;
        this.d = ep2Var;
        ep2Var.b = this;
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
        if (((ep2) this.d).b() == i) {
            return;
        }
        throw r46.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw r46.b();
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
        ep2 ep2Var = (ep2) this.d;
        if (!ep2Var.c() && (i = this.a) != this.b) {
            return ep2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, ghe.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((gl[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized gl a() {
        gl glVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            glVar = ((gl[]) this.d)[i3];
            glVar.getClass();
            ((gl[]) this.d)[this.c] = null;
        } else {
            gl glVar2 = new gl(0, new byte[65536]);
            gl[] glVarArr = (gl[]) this.d;
            if (i > glVarArr.length) {
                this.d = (gl[]) Arrays.copyOf(glVarArr, glVarArr.length << 1);
            }
            glVar = glVar2;
        }
        return glVar;
    }

    public final vh0 b() {
        return ((vh0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((ep2) this.d).u();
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
            byte[] bArr2 = ((vh0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, bca bcaVar, bf4 bf4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            bcaVar.i(obj, this, bf4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, bca bcaVar, bf4 bf4Var) {
        ep2 ep2Var = (ep2) this.d;
        int v = ep2Var.v();
        if (ep2Var.a < 100) {
            int e = ep2Var.e(v);
            ep2Var.a++;
            bcaVar.i(obj, this, bf4Var);
            ep2Var.a(0);
            ep2Var.a--;
            ep2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ep2Var.b() + ep2Var.v();
                do {
                    c46Var.add(Boolean.valueOf(ep2Var.f()));
                } while (ep2Var.b() < b);
                A(b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Boolean.valueOf(ep2Var.f()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final k81 h() {
        B(2);
        return ((ep2) this.d).g();
    }

    public final void i(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        if ((this.a & 7) == 2) {
            do {
                c46Var.add(h());
                if (ep2Var.c()) {
                    return;
                }
                u = ep2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw r46.b();
    }

    public final void j(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = ep2Var.v();
                G(v);
                int b = ep2Var.b() + v;
                do {
                    c46Var.add(Double.valueOf(ep2Var.h()));
                } while (ep2Var.b() < b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Double.valueOf(ep2Var.h()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ep2Var.b() + ep2Var.v();
                do {
                    c46Var.add(Integer.valueOf(ep2Var.i()));
                } while (ep2Var.b() < b);
                A(b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Integer.valueOf(ep2Var.i()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(jaf jafVar, Class cls, bf4 bf4Var) {
        ep2 ep2Var = (ep2) this.d;
        switch (jafVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(ep2Var.h());
            case 1:
                B(5);
                return Float.valueOf(ep2Var.l());
            case 2:
                B(0);
                return Long.valueOf(ep2Var.n());
            case 3:
                B(0);
                return Long.valueOf(ep2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(ep2Var.m());
            case 5:
                B(1);
                return Long.valueOf(ep2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(ep2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(ep2Var.f());
            case 8:
                B(2);
                return ep2Var.t();
            case 9:
            default:
                po6.j("unsupported field type.");
                return null;
            case 10:
                B(2);
                bca a = ce9.c.a(cls);
                c45 a2 = a.a();
                f(a2, a, bf4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(ep2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(ep2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(ep2Var.o());
            case 15:
                B(1);
                return Long.valueOf(ep2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(ep2Var.q());
            case 17:
                B(0);
                return Long.valueOf(ep2Var.r());
        }
    }

    public final void m(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    c46Var.add(Integer.valueOf(ep2Var.j()));
                    if (!ep2Var.c()) {
                        u = ep2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw r46.b();
        }
        int v = ep2Var.v();
        F(v);
        int b = ep2Var.b() + v;
        do {
            c46Var.add(Integer.valueOf(ep2Var.j()));
        } while (ep2Var.b() < b);
    }

    public final void n(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = ep2Var.v();
                G(v);
                int b = ep2Var.b() + v;
                do {
                    c46Var.add(Long.valueOf(ep2Var.k()));
                } while (ep2Var.b() < b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Long.valueOf(ep2Var.k()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    c46Var.add(Float.valueOf(ep2Var.l()));
                    if (!ep2Var.c()) {
                        u = ep2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw r46.b();
        }
        int v = ep2Var.v();
        F(v);
        int b = ep2Var.b() + v;
        do {
            c46Var.add(Float.valueOf(ep2Var.l()));
        } while (ep2Var.b() < b);
    }

    public final void p(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ep2Var.b() + ep2Var.v();
                do {
                    c46Var.add(Integer.valueOf(ep2Var.m()));
                } while (ep2Var.b() < b);
                A(b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Integer.valueOf(ep2Var.m()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ep2Var.b() + ep2Var.v();
                do {
                    c46Var.add(Long.valueOf(ep2Var.n()));
                } while (ep2Var.b() < b);
                A(b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Long.valueOf(ep2Var.n()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    c46Var.add(Integer.valueOf(ep2Var.o()));
                    if (!ep2Var.c()) {
                        u = ep2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw r46.b();
        }
        int v = ep2Var.v();
        F(v);
        int b = ep2Var.b() + v;
        do {
            c46Var.add(Integer.valueOf(ep2Var.o()));
        } while (ep2Var.b() < b);
    }

    public final void s(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = ep2Var.v();
                G(v);
                int b = ep2Var.b() + v;
                do {
                    c46Var.add(Long.valueOf(ep2Var.p()));
                } while (ep2Var.b() < b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Long.valueOf(ep2Var.p()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ep2Var.b() + ep2Var.v();
                do {
                    c46Var.add(Integer.valueOf(ep2Var.q()));
                } while (ep2Var.b() < b);
                A(b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Integer.valueOf(ep2Var.q()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ep2Var.b() + ep2Var.v();
                do {
                    c46Var.add(Long.valueOf(ep2Var.r()));
                } while (ep2Var.b() < b);
                A(b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Long.valueOf(ep2Var.r()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(c46 c46Var, boolean z) {
        String s;
        int u;
        ep2 ep2Var = (ep2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = ep2Var.t();
                } else {
                    B(2);
                    s = ep2Var.s();
                }
                c46Var.add(s);
                if (ep2Var.c()) {
                    return;
                }
                u = ep2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw r46.b();
    }

    public final void w(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ep2Var.b() + ep2Var.v();
                do {
                    c46Var.add(Integer.valueOf(ep2Var.v()));
                } while (ep2Var.b() < b);
                A(b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Integer.valueOf(ep2Var.v()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(c46 c46Var) {
        int u;
        ep2 ep2Var = (ep2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = ep2Var.b() + ep2Var.v();
                do {
                    c46Var.add(Long.valueOf(ep2Var.w()));
                } while (ep2Var.b() < b);
                A(b);
                return;
            }
            throw r46.b();
        }
        do {
            c46Var.add(Long.valueOf(ep2Var.w()));
            if (ep2Var.c()) {
                return;
            }
            u = ep2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(gl glVar) {
        int i = this.c;
        this.c = i + 1;
        ((gl[]) this.d)[i] = glVar;
        this.b--;
    }

    public final synchronized void z(k11 k11Var) {
        while (k11Var != null) {
            int i = this.c;
            this.c = i + 1;
            gl glVar = (gl) k11Var.c;
            glVar.getClass();
            ((gl[]) this.d)[i] = glVar;
            this.b--;
            k11Var = (k11) k11Var.d;
            if (k11Var == null || ((gl) k11Var.c) == null) {
                k11Var = null;
            }
        }
    }

    public uh0() {
        this.c = 0;
        this.d = new gl[100];
    }
}

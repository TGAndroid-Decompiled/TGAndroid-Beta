package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class fg0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public fg0(qm2 qm2Var) {
        this.c = 0;
        Charset charset = yv5.a;
        this.d = qm2Var;
        qm2Var.b = this;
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
        if (((qm2) this.d).b() == i) {
            return;
        }
        throw kw5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw kw5.b();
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
        qm2 qm2Var = (qm2) this.d;
        if (!qm2Var.c() && (i = this.a) != this.b) {
            return qm2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, dkc.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((bk[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized bk a() {
        bk bkVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            bkVar = ((bk[]) this.d)[i3];
            bkVar.getClass();
            ((bk[]) this.d)[this.c] = null;
        } else {
            bk bkVar2 = new bk(0, new byte[65536]);
            bk[] bkVarArr = (bk[]) this.d;
            if (i > bkVarArr.length) {
                this.d = (bk[]) Arrays.copyOf(bkVarArr, bkVarArr.length << 1);
            }
            bkVar = bkVar2;
        }
        return bkVar;
    }

    public final gg0 b() {
        return ((gg0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((qm2) this.d).u();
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
            byte[] bArr2 = ((gg0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, h1a h1aVar, aa4 aa4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            h1aVar.i(obj, this, aa4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, h1a h1aVar, aa4 aa4Var) {
        qm2 qm2Var = (qm2) this.d;
        int v = qm2Var.v();
        if (qm2Var.a < 100) {
            int e = qm2Var.e(v);
            qm2Var.a++;
            h1aVar.i(obj, this, aa4Var);
            qm2Var.a(0);
            qm2Var.a--;
            qm2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    xv5Var.add(Boolean.valueOf(qm2Var.f()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Boolean.valueOf(qm2Var.f()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final r61 h() {
        B(2);
        return ((qm2) this.d).g();
    }

    public final void i(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                xv5Var.add(h());
                if (qm2Var.c()) {
                    return;
                }
                u = qm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw kw5.b();
    }

    public final void j(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = qm2Var.v();
                G(v);
                int b = qm2Var.b() + v;
                do {
                    xv5Var.add(Double.valueOf(qm2Var.h()));
                } while (qm2Var.b() < b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Double.valueOf(qm2Var.h()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    xv5Var.add(Integer.valueOf(qm2Var.i()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Integer.valueOf(qm2Var.i()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(nbd nbdVar, Class cls, aa4 aa4Var) {
        qm2 qm2Var = (qm2) this.d;
        switch (nbdVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(qm2Var.h());
            case 1:
                B(5);
                return Float.valueOf(qm2Var.l());
            case 2:
                B(0);
                return Long.valueOf(qm2Var.n());
            case 3:
                B(0);
                return Long.valueOf(qm2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(qm2Var.m());
            case 5:
                B(1);
                return Long.valueOf(qm2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(qm2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(qm2Var.f());
            case 8:
                B(2);
                return qm2Var.t();
            case 9:
            default:
                eg6.i("unsupported field type.");
                return null;
            case 10:
                B(2);
                h1a a = o39.c.a(cls);
                hy4 a2 = a.a();
                f(a2, a, aa4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(qm2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(qm2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(qm2Var.o());
            case 15:
                B(1);
                return Long.valueOf(qm2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(qm2Var.q());
            case 17:
                B(0);
                return Long.valueOf(qm2Var.r());
        }
    }

    public final void m(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    xv5Var.add(Integer.valueOf(qm2Var.j()));
                    if (!qm2Var.c()) {
                        u = qm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw kw5.b();
        }
        int v = qm2Var.v();
        F(v);
        int b = qm2Var.b() + v;
        do {
            xv5Var.add(Integer.valueOf(qm2Var.j()));
        } while (qm2Var.b() < b);
    }

    public final void n(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = qm2Var.v();
                G(v);
                int b = qm2Var.b() + v;
                do {
                    xv5Var.add(Long.valueOf(qm2Var.k()));
                } while (qm2Var.b() < b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Long.valueOf(qm2Var.k()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    xv5Var.add(Float.valueOf(qm2Var.l()));
                    if (!qm2Var.c()) {
                        u = qm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw kw5.b();
        }
        int v = qm2Var.v();
        F(v);
        int b = qm2Var.b() + v;
        do {
            xv5Var.add(Float.valueOf(qm2Var.l()));
        } while (qm2Var.b() < b);
    }

    public final void p(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    xv5Var.add(Integer.valueOf(qm2Var.m()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Integer.valueOf(qm2Var.m()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    xv5Var.add(Long.valueOf(qm2Var.n()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Long.valueOf(qm2Var.n()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    xv5Var.add(Integer.valueOf(qm2Var.o()));
                    if (!qm2Var.c()) {
                        u = qm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw kw5.b();
        }
        int v = qm2Var.v();
        F(v);
        int b = qm2Var.b() + v;
        do {
            xv5Var.add(Integer.valueOf(qm2Var.o()));
        } while (qm2Var.b() < b);
    }

    public final void s(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = qm2Var.v();
                G(v);
                int b = qm2Var.b() + v;
                do {
                    xv5Var.add(Long.valueOf(qm2Var.p()));
                } while (qm2Var.b() < b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Long.valueOf(qm2Var.p()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    xv5Var.add(Integer.valueOf(qm2Var.q()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Integer.valueOf(qm2Var.q()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    xv5Var.add(Long.valueOf(qm2Var.r()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Long.valueOf(qm2Var.r()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(xv5 xv5Var, boolean z) {
        String s;
        int u;
        qm2 qm2Var = (qm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = qm2Var.t();
                } else {
                    B(2);
                    s = qm2Var.s();
                }
                xv5Var.add(s);
                if (qm2Var.c()) {
                    return;
                }
                u = qm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw kw5.b();
    }

    public final void w(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    xv5Var.add(Integer.valueOf(qm2Var.v()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Integer.valueOf(qm2Var.v()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(xv5 xv5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    xv5Var.add(Long.valueOf(qm2Var.w()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw kw5.b();
        }
        do {
            xv5Var.add(Long.valueOf(qm2Var.w()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(bk bkVar) {
        int i = this.c;
        this.c = i + 1;
        ((bk[]) this.d)[i] = bkVar;
        this.b--;
    }

    public final synchronized void z(xz0 xz0Var) {
        while (xz0Var != null) {
            int i = this.c;
            this.c = i + 1;
            bk bkVar = (bk) xz0Var.c;
            bkVar.getClass();
            ((bk[]) this.d)[i] = bkVar;
            this.b--;
            xz0Var = (xz0) xz0Var.d;
            if (xz0Var == null || ((bk) xz0Var.c) == null) {
                xz0Var = null;
            }
        }
    }

    public fg0() {
        this.c = 0;
        this.d = new bk[100];
    }
}

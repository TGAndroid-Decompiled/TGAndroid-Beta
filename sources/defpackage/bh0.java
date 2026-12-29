package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class bh0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public bh0(qm2 qm2Var) {
        this.c = 0;
        Charset charset = qy5.a;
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
        throw ez5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw ez5.b();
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
        int max = Math.max(0, lbf.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((tk[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized tk a() {
        tk tkVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            tkVar = ((tk[]) this.d)[i3];
            tkVar.getClass();
            ((tk[]) this.d)[this.c] = null;
        } else {
            tk tkVar2 = new tk(0, new byte[65536]);
            tk[] tkVarArr = (tk[]) this.d;
            if (i > tkVarArr.length) {
                this.d = (tk[]) Arrays.copyOf(tkVarArr, tkVarArr.length << 1);
            }
            tkVar = tkVar2;
        }
        return tkVar;
    }

    public final ch0 b() {
        return ((ch0[]) this.d)[this.a];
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
            byte[] bArr2 = ((ch0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, e4a e4aVar, nb4 nb4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            e4aVar.i(obj, this, nb4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, e4a e4aVar, nb4 nb4Var) {
        qm2 qm2Var = (qm2) this.d;
        int v = qm2Var.v();
        if (qm2Var.a < 100) {
            int e = qm2Var.e(v);
            qm2Var.a++;
            e4aVar.i(obj, this, nb4Var);
            qm2Var.a(0);
            qm2Var.a--;
            qm2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    py5Var.add(Boolean.valueOf(qm2Var.f()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Boolean.valueOf(qm2Var.f()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final h71 h() {
        B(2);
        return ((qm2) this.d).g();
    }

    public final void i(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                py5Var.add(h());
                if (qm2Var.c()) {
                    return;
                }
                u = qm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw ez5.b();
    }

    public final void j(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = qm2Var.v();
                G(v);
                int b = qm2Var.b() + v;
                do {
                    py5Var.add(Double.valueOf(qm2Var.h()));
                } while (qm2Var.b() < b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Double.valueOf(qm2Var.h()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    py5Var.add(Integer.valueOf(qm2Var.i()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Integer.valueOf(qm2Var.i()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(o4g o4gVar, Class cls, nb4 nb4Var) {
        qm2 qm2Var = (qm2) this.d;
        switch (o4gVar.ordinal()) {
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
                ej6.j("unsupported field type.");
                return null;
            case 10:
                B(2);
                e4a a = x69.c.a(cls);
                c05 a2 = a.a();
                f(a2, a, nb4Var);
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

    public final void m(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    py5Var.add(Integer.valueOf(qm2Var.j()));
                    if (!qm2Var.c()) {
                        u = qm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw ez5.b();
        }
        int v = qm2Var.v();
        F(v);
        int b = qm2Var.b() + v;
        do {
            py5Var.add(Integer.valueOf(qm2Var.j()));
        } while (qm2Var.b() < b);
    }

    public final void n(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = qm2Var.v();
                G(v);
                int b = qm2Var.b() + v;
                do {
                    py5Var.add(Long.valueOf(qm2Var.k()));
                } while (qm2Var.b() < b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Long.valueOf(qm2Var.k()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    py5Var.add(Float.valueOf(qm2Var.l()));
                    if (!qm2Var.c()) {
                        u = qm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw ez5.b();
        }
        int v = qm2Var.v();
        F(v);
        int b = qm2Var.b() + v;
        do {
            py5Var.add(Float.valueOf(qm2Var.l()));
        } while (qm2Var.b() < b);
    }

    public final void p(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    py5Var.add(Integer.valueOf(qm2Var.m()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Integer.valueOf(qm2Var.m()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    py5Var.add(Long.valueOf(qm2Var.n()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Long.valueOf(qm2Var.n()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    py5Var.add(Integer.valueOf(qm2Var.o()));
                    if (!qm2Var.c()) {
                        u = qm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw ez5.b();
        }
        int v = qm2Var.v();
        F(v);
        int b = qm2Var.b() + v;
        do {
            py5Var.add(Integer.valueOf(qm2Var.o()));
        } while (qm2Var.b() < b);
    }

    public final void s(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = qm2Var.v();
                G(v);
                int b = qm2Var.b() + v;
                do {
                    py5Var.add(Long.valueOf(qm2Var.p()));
                } while (qm2Var.b() < b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Long.valueOf(qm2Var.p()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    py5Var.add(Integer.valueOf(qm2Var.q()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Integer.valueOf(qm2Var.q()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    py5Var.add(Long.valueOf(qm2Var.r()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Long.valueOf(qm2Var.r()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(py5 py5Var, boolean z) {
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
                py5Var.add(s);
                if (qm2Var.c()) {
                    return;
                }
                u = qm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw ez5.b();
    }

    public final void w(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    py5Var.add(Integer.valueOf(qm2Var.v()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Integer.valueOf(qm2Var.v()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(py5 py5Var) {
        int u;
        qm2 qm2Var = (qm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = qm2Var.b() + qm2Var.v();
                do {
                    py5Var.add(Long.valueOf(qm2Var.w()));
                } while (qm2Var.b() < b);
                A(b);
                return;
            }
            throw ez5.b();
        }
        do {
            py5Var.add(Long.valueOf(qm2Var.w()));
            if (qm2Var.c()) {
                return;
            }
            u = qm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(tk tkVar) {
        int i = this.c;
        this.c = i + 1;
        ((tk[]) this.d)[i] = tkVar;
        this.b--;
    }

    public final synchronized void z(j01 j01Var) {
        while (j01Var != null) {
            int i = this.c;
            this.c = i + 1;
            tk tkVar = (tk) j01Var.c;
            tkVar.getClass();
            ((tk[]) this.d)[i] = tkVar;
            this.b--;
            j01Var = (j01) j01Var.d;
            if (j01Var == null || ((tk) j01Var.c) == null) {
                j01Var = null;
            }
        }
    }

    public bh0() {
        this.c = 0;
        this.d = new tk[100];
    }
}

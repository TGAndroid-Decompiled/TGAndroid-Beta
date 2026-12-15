package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class lg0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public lg0(hn2 hn2Var) {
        this.c = 0;
        Charset charset = zx5.a;
        this.d = hn2Var;
        hn2Var.b = this;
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
        if (((hn2) this.d).b() == i) {
            return;
        }
        throw my5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw my5.b();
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
        hn2 hn2Var = (hn2) this.d;
        if (!hn2Var.c() && (i = this.a) != this.b) {
            return hn2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, pmc.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((hk[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized hk a() {
        hk hkVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            hkVar = ((hk[]) this.d)[i3];
            hkVar.getClass();
            ((hk[]) this.d)[this.c] = null;
        } else {
            hk hkVar2 = new hk(0, new byte[65536]);
            hk[] hkVarArr = (hk[]) this.d;
            if (i > hkVarArr.length) {
                this.d = (hk[]) Arrays.copyOf(hkVarArr, hkVarArr.length << 1);
            }
            hkVar = hkVar2;
        }
        return hkVar;
    }

    public final mg0 b() {
        return ((mg0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((hn2) this.d).u();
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
            byte[] bArr2 = ((mg0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, d3a d3aVar, ua4 ua4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            d3aVar.h(obj, this, ua4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, d3a d3aVar, ua4 ua4Var) {
        hn2 hn2Var = (hn2) this.d;
        int v = hn2Var.v();
        if (hn2Var.a < 100) {
            int e = hn2Var.e(v);
            hn2Var.a++;
            d3aVar.h(obj, this, ua4Var);
            hn2Var.a(0);
            hn2Var.a--;
            hn2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = hn2Var.b() + hn2Var.v();
                do {
                    yx5Var.add(Boolean.valueOf(hn2Var.f()));
                } while (hn2Var.b() < b);
                A(b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Boolean.valueOf(hn2Var.f()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final z61 h() {
        B(2);
        return ((hn2) this.d).g();
    }

    public final void i(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        if ((this.a & 7) == 2) {
            do {
                yx5Var.add(h());
                if (hn2Var.c()) {
                    return;
                }
                u = hn2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw my5.b();
    }

    public final void j(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = hn2Var.v();
                G(v);
                int b = hn2Var.b() + v;
                do {
                    yx5Var.add(Double.valueOf(hn2Var.h()));
                } while (hn2Var.b() < b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Double.valueOf(hn2Var.h()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = hn2Var.b() + hn2Var.v();
                do {
                    yx5Var.add(Integer.valueOf(hn2Var.i()));
                } while (hn2Var.b() < b);
                A(b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Integer.valueOf(hn2Var.i()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(ced cedVar, Class cls, ua4 ua4Var) {
        hn2 hn2Var = (hn2) this.d;
        switch (cedVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(hn2Var.h());
            case 1:
                B(5);
                return Float.valueOf(hn2Var.l());
            case 2:
                B(0);
                return Long.valueOf(hn2Var.n());
            case 3:
                B(0);
                return Long.valueOf(hn2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(hn2Var.m());
            case 5:
                B(1);
                return Long.valueOf(hn2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(hn2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(hn2Var.f());
            case 8:
                B(2);
                return hn2Var.t();
            case 9:
            default:
                hi6.j("unsupported field type.");
                return null;
            case 10:
                B(2);
                d3a a = u59.c.a(cls);
                az4 a2 = a.a();
                f(a2, a, ua4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(hn2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(hn2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(hn2Var.o());
            case 15:
                B(1);
                return Long.valueOf(hn2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(hn2Var.q());
            case 17:
                B(0);
                return Long.valueOf(hn2Var.r());
        }
    }

    public final void m(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    yx5Var.add(Integer.valueOf(hn2Var.j()));
                    if (!hn2Var.c()) {
                        u = hn2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw my5.b();
        }
        int v = hn2Var.v();
        F(v);
        int b = hn2Var.b() + v;
        do {
            yx5Var.add(Integer.valueOf(hn2Var.j()));
        } while (hn2Var.b() < b);
    }

    public final void n(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = hn2Var.v();
                G(v);
                int b = hn2Var.b() + v;
                do {
                    yx5Var.add(Long.valueOf(hn2Var.k()));
                } while (hn2Var.b() < b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Long.valueOf(hn2Var.k()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    yx5Var.add(Float.valueOf(hn2Var.l()));
                    if (!hn2Var.c()) {
                        u = hn2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw my5.b();
        }
        int v = hn2Var.v();
        F(v);
        int b = hn2Var.b() + v;
        do {
            yx5Var.add(Float.valueOf(hn2Var.l()));
        } while (hn2Var.b() < b);
    }

    public final void p(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = hn2Var.b() + hn2Var.v();
                do {
                    yx5Var.add(Integer.valueOf(hn2Var.m()));
                } while (hn2Var.b() < b);
                A(b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Integer.valueOf(hn2Var.m()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = hn2Var.b() + hn2Var.v();
                do {
                    yx5Var.add(Long.valueOf(hn2Var.n()));
                } while (hn2Var.b() < b);
                A(b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Long.valueOf(hn2Var.n()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    yx5Var.add(Integer.valueOf(hn2Var.o()));
                    if (!hn2Var.c()) {
                        u = hn2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw my5.b();
        }
        int v = hn2Var.v();
        F(v);
        int b = hn2Var.b() + v;
        do {
            yx5Var.add(Integer.valueOf(hn2Var.o()));
        } while (hn2Var.b() < b);
    }

    public final void s(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = hn2Var.v();
                G(v);
                int b = hn2Var.b() + v;
                do {
                    yx5Var.add(Long.valueOf(hn2Var.p()));
                } while (hn2Var.b() < b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Long.valueOf(hn2Var.p()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = hn2Var.b() + hn2Var.v();
                do {
                    yx5Var.add(Integer.valueOf(hn2Var.q()));
                } while (hn2Var.b() < b);
                A(b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Integer.valueOf(hn2Var.q()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = hn2Var.b() + hn2Var.v();
                do {
                    yx5Var.add(Long.valueOf(hn2Var.r()));
                } while (hn2Var.b() < b);
                A(b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Long.valueOf(hn2Var.r()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(yx5 yx5Var, boolean z) {
        String s;
        int u;
        hn2 hn2Var = (hn2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = hn2Var.t();
                } else {
                    B(2);
                    s = hn2Var.s();
                }
                yx5Var.add(s);
                if (hn2Var.c()) {
                    return;
                }
                u = hn2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw my5.b();
    }

    public final void w(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = hn2Var.b() + hn2Var.v();
                do {
                    yx5Var.add(Integer.valueOf(hn2Var.v()));
                } while (hn2Var.b() < b);
                A(b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Integer.valueOf(hn2Var.v()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(yx5 yx5Var) {
        int u;
        hn2 hn2Var = (hn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = hn2Var.b() + hn2Var.v();
                do {
                    yx5Var.add(Long.valueOf(hn2Var.w()));
                } while (hn2Var.b() < b);
                A(b);
                return;
            }
            throw my5.b();
        }
        do {
            yx5Var.add(Long.valueOf(hn2Var.w()));
            if (hn2Var.c()) {
                return;
            }
            u = hn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(hk hkVar) {
        int i = this.c;
        this.c = i + 1;
        ((hk[]) this.d)[i] = hkVar;
        this.b--;
    }

    public final synchronized void z(c01 c01Var) {
        while (c01Var != null) {
            int i = this.c;
            this.c = i + 1;
            hk hkVar = (hk) c01Var.c;
            hkVar.getClass();
            ((hk[]) this.d)[i] = hkVar;
            this.b--;
            c01Var = (c01) c01Var.d;
            if (c01Var == null || ((hk) c01Var.c) == null) {
                c01Var = null;
            }
        }
    }

    public lg0() {
        this.c = 0;
        this.d = new hk[100];
    }
}

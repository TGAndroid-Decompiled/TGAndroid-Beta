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

    public cf0(fl2 fl2Var) {
        this.c = 0;
        Charset charset = st5.a;
        this.d = fl2Var;
        fl2Var.b = this;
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
        if (((fl2) this.d).b() == i) {
            return;
        }
        throw eu5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw eu5.b();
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
        fl2 fl2Var = (fl2) this.d;
        if (!fl2Var.c() && (i = this.a) != this.b) {
            return fl2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, egc.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((nj[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized nj a() {
        nj njVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            njVar = ((nj[]) this.d)[i3];
            njVar.getClass();
            ((nj[]) this.d)[this.c] = null;
        } else {
            nj njVar2 = new nj(0, new byte[65536]);
            nj[] njVarArr = (nj[]) this.d;
            if (i > njVarArr.length) {
                this.d = (nj[]) Arrays.copyOf(njVarArr, njVarArr.length << 1);
            }
            njVar = njVar2;
        }
        return njVar;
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
            i = ((fl2) this.d).u();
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

    public final void e(Object obj, wx9 wx9Var, g84 g84Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            wx9Var.i(obj, this, g84Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, wx9 wx9Var, g84 g84Var) {
        fl2 fl2Var = (fl2) this.d;
        int v = fl2Var.v();
        if (fl2Var.a < 100) {
            int e = fl2Var.e(v);
            fl2Var.a++;
            wx9Var.i(obj, this, g84Var);
            fl2Var.a(0);
            fl2Var.a--;
            fl2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fl2Var.b() + fl2Var.v();
                do {
                    rt5Var.add(Boolean.valueOf(fl2Var.f()));
                } while (fl2Var.b() < b);
                A(b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Boolean.valueOf(fl2Var.f()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final o51 h() {
        B(2);
        return ((fl2) this.d).g();
    }

    public final void i(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        if ((this.a & 7) == 2) {
            do {
                rt5Var.add(h());
                if (fl2Var.c()) {
                    return;
                }
                u = fl2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw eu5.b();
    }

    public final void j(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = fl2Var.v();
                G(v);
                int b = fl2Var.b() + v;
                do {
                    rt5Var.add(Double.valueOf(fl2Var.h()));
                } while (fl2Var.b() < b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Double.valueOf(fl2Var.h()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fl2Var.b() + fl2Var.v();
                do {
                    rt5Var.add(Integer.valueOf(fl2Var.i()));
                } while (fl2Var.b() < b);
                A(b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Integer.valueOf(fl2Var.i()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(p7d p7dVar, Class cls, g84 g84Var) {
        fl2 fl2Var = (fl2) this.d;
        switch (p7dVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(fl2Var.h());
            case 1:
                B(5);
                return Float.valueOf(fl2Var.l());
            case 2:
                B(0);
                return Long.valueOf(fl2Var.n());
            case 3:
                B(0);
                return Long.valueOf(fl2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(fl2Var.m());
            case 5:
                B(1);
                return Long.valueOf(fl2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(fl2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(fl2Var.f());
            case 8:
                B(2);
                return fl2Var.t();
            case 9:
            default:
                wd6.i("unsupported field type.");
                return null;
            case 10:
                B(2);
                wx9 a = d09.c.a(cls);
                bw4 a2 = a.a();
                f(a2, a, g84Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(fl2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(fl2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(fl2Var.o());
            case 15:
                B(1);
                return Long.valueOf(fl2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(fl2Var.q());
            case 17:
                B(0);
                return Long.valueOf(fl2Var.r());
        }
    }

    public final void m(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    rt5Var.add(Integer.valueOf(fl2Var.j()));
                    if (!fl2Var.c()) {
                        u = fl2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw eu5.b();
        }
        int v = fl2Var.v();
        F(v);
        int b = fl2Var.b() + v;
        do {
            rt5Var.add(Integer.valueOf(fl2Var.j()));
        } while (fl2Var.b() < b);
    }

    public final void n(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = fl2Var.v();
                G(v);
                int b = fl2Var.b() + v;
                do {
                    rt5Var.add(Long.valueOf(fl2Var.k()));
                } while (fl2Var.b() < b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Long.valueOf(fl2Var.k()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    rt5Var.add(Float.valueOf(fl2Var.l()));
                    if (!fl2Var.c()) {
                        u = fl2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw eu5.b();
        }
        int v = fl2Var.v();
        F(v);
        int b = fl2Var.b() + v;
        do {
            rt5Var.add(Float.valueOf(fl2Var.l()));
        } while (fl2Var.b() < b);
    }

    public final void p(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fl2Var.b() + fl2Var.v();
                do {
                    rt5Var.add(Integer.valueOf(fl2Var.m()));
                } while (fl2Var.b() < b);
                A(b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Integer.valueOf(fl2Var.m()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fl2Var.b() + fl2Var.v();
                do {
                    rt5Var.add(Long.valueOf(fl2Var.n()));
                } while (fl2Var.b() < b);
                A(b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Long.valueOf(fl2Var.n()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    rt5Var.add(Integer.valueOf(fl2Var.o()));
                    if (!fl2Var.c()) {
                        u = fl2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw eu5.b();
        }
        int v = fl2Var.v();
        F(v);
        int b = fl2Var.b() + v;
        do {
            rt5Var.add(Integer.valueOf(fl2Var.o()));
        } while (fl2Var.b() < b);
    }

    public final void s(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = fl2Var.v();
                G(v);
                int b = fl2Var.b() + v;
                do {
                    rt5Var.add(Long.valueOf(fl2Var.p()));
                } while (fl2Var.b() < b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Long.valueOf(fl2Var.p()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fl2Var.b() + fl2Var.v();
                do {
                    rt5Var.add(Integer.valueOf(fl2Var.q()));
                } while (fl2Var.b() < b);
                A(b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Integer.valueOf(fl2Var.q()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fl2Var.b() + fl2Var.v();
                do {
                    rt5Var.add(Long.valueOf(fl2Var.r()));
                } while (fl2Var.b() < b);
                A(b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Long.valueOf(fl2Var.r()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(rt5 rt5Var, boolean z) {
        String s;
        int u;
        fl2 fl2Var = (fl2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = fl2Var.t();
                } else {
                    B(2);
                    s = fl2Var.s();
                }
                rt5Var.add(s);
                if (fl2Var.c()) {
                    return;
                }
                u = fl2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw eu5.b();
    }

    public final void w(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fl2Var.b() + fl2Var.v();
                do {
                    rt5Var.add(Integer.valueOf(fl2Var.v()));
                } while (fl2Var.b() < b);
                A(b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Integer.valueOf(fl2Var.v()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(rt5 rt5Var) {
        int u;
        fl2 fl2Var = (fl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fl2Var.b() + fl2Var.v();
                do {
                    rt5Var.add(Long.valueOf(fl2Var.w()));
                } while (fl2Var.b() < b);
                A(b);
                return;
            }
            throw eu5.b();
        }
        do {
            rt5Var.add(Long.valueOf(fl2Var.w()));
            if (fl2Var.c()) {
                return;
            }
            u = fl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(nj njVar) {
        int i = this.c;
        this.c = i + 1;
        ((nj[]) this.d)[i] = njVar;
        this.b--;
    }

    public final synchronized void z(uy0 uy0Var) {
        while (uy0Var != null) {
            int i = this.c;
            this.c = i + 1;
            nj njVar = (nj) uy0Var.c;
            njVar.getClass();
            ((nj[]) this.d)[i] = njVar;
            this.b--;
            uy0Var = (uy0) uy0Var.d;
            if (uy0Var == null || ((nj) uy0Var.c) == null) {
                uy0Var = null;
            }
        }
    }

    public cf0() {
        this.c = 0;
        this.d = new nj[100];
    }
}

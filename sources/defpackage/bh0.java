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

    public bh0(pm2 pm2Var) {
        this.c = 0;
        Charset charset = py5.a;
        this.d = pm2Var;
        pm2Var.b = this;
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
        if (((pm2) this.d).b() == i) {
            return;
        }
        throw dz5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw dz5.b();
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
        pm2 pm2Var = (pm2) this.d;
        if (!pm2Var.c() && (i = this.a) != this.b) {
            return pm2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, t7f.g(this.a, 65536) - this.b);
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
            i = ((pm2) this.d).u();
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

    public final void e(Object obj, j2a j2aVar, mb4 mb4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            j2aVar.i(obj, this, mb4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, j2a j2aVar, mb4 mb4Var) {
        pm2 pm2Var = (pm2) this.d;
        int v = pm2Var.v();
        if (pm2Var.a < 100) {
            int e = pm2Var.e(v);
            pm2Var.a++;
            j2aVar.i(obj, this, mb4Var);
            pm2Var.a(0);
            pm2Var.a--;
            pm2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = pm2Var.b() + pm2Var.v();
                do {
                    oy5Var.add(Boolean.valueOf(pm2Var.f()));
                } while (pm2Var.b() < b);
                A(b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Boolean.valueOf(pm2Var.f()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final g71 h() {
        B(2);
        return ((pm2) this.d).g();
    }

    public final void i(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                oy5Var.add(h());
                if (pm2Var.c()) {
                    return;
                }
                u = pm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw dz5.b();
    }

    public final void j(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = pm2Var.v();
                G(v);
                int b = pm2Var.b() + v;
                do {
                    oy5Var.add(Double.valueOf(pm2Var.h()));
                } while (pm2Var.b() < b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Double.valueOf(pm2Var.h()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = pm2Var.b() + pm2Var.v();
                do {
                    oy5Var.add(Integer.valueOf(pm2Var.i()));
                } while (pm2Var.b() < b);
                A(b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Integer.valueOf(pm2Var.i()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(t0g t0gVar, Class cls, mb4 mb4Var) {
        pm2 pm2Var = (pm2) this.d;
        switch (t0gVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(pm2Var.h());
            case 1:
                B(5);
                return Float.valueOf(pm2Var.l());
            case 2:
                B(0);
                return Long.valueOf(pm2Var.n());
            case 3:
                B(0);
                return Long.valueOf(pm2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(pm2Var.m());
            case 5:
                B(1);
                return Long.valueOf(pm2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(pm2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(pm2Var.f());
            case 8:
                B(2);
                return pm2Var.t();
            case 9:
            default:
                ji6.l("unsupported field type.");
                return null;
            case 10:
                B(2);
                j2a a = f59.c.a(cls);
                b05 a2 = a.a();
                f(a2, a, mb4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(pm2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(pm2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(pm2Var.o());
            case 15:
                B(1);
                return Long.valueOf(pm2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(pm2Var.q());
            case 17:
                B(0);
                return Long.valueOf(pm2Var.r());
        }
    }

    public final void m(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    oy5Var.add(Integer.valueOf(pm2Var.j()));
                    if (!pm2Var.c()) {
                        u = pm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw dz5.b();
        }
        int v = pm2Var.v();
        F(v);
        int b = pm2Var.b() + v;
        do {
            oy5Var.add(Integer.valueOf(pm2Var.j()));
        } while (pm2Var.b() < b);
    }

    public final void n(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = pm2Var.v();
                G(v);
                int b = pm2Var.b() + v;
                do {
                    oy5Var.add(Long.valueOf(pm2Var.k()));
                } while (pm2Var.b() < b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Long.valueOf(pm2Var.k()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    oy5Var.add(Float.valueOf(pm2Var.l()));
                    if (!pm2Var.c()) {
                        u = pm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw dz5.b();
        }
        int v = pm2Var.v();
        F(v);
        int b = pm2Var.b() + v;
        do {
            oy5Var.add(Float.valueOf(pm2Var.l()));
        } while (pm2Var.b() < b);
    }

    public final void p(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = pm2Var.b() + pm2Var.v();
                do {
                    oy5Var.add(Integer.valueOf(pm2Var.m()));
                } while (pm2Var.b() < b);
                A(b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Integer.valueOf(pm2Var.m()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = pm2Var.b() + pm2Var.v();
                do {
                    oy5Var.add(Long.valueOf(pm2Var.n()));
                } while (pm2Var.b() < b);
                A(b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Long.valueOf(pm2Var.n()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    oy5Var.add(Integer.valueOf(pm2Var.o()));
                    if (!pm2Var.c()) {
                        u = pm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw dz5.b();
        }
        int v = pm2Var.v();
        F(v);
        int b = pm2Var.b() + v;
        do {
            oy5Var.add(Integer.valueOf(pm2Var.o()));
        } while (pm2Var.b() < b);
    }

    public final void s(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = pm2Var.v();
                G(v);
                int b = pm2Var.b() + v;
                do {
                    oy5Var.add(Long.valueOf(pm2Var.p()));
                } while (pm2Var.b() < b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Long.valueOf(pm2Var.p()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = pm2Var.b() + pm2Var.v();
                do {
                    oy5Var.add(Integer.valueOf(pm2Var.q()));
                } while (pm2Var.b() < b);
                A(b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Integer.valueOf(pm2Var.q()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = pm2Var.b() + pm2Var.v();
                do {
                    oy5Var.add(Long.valueOf(pm2Var.r()));
                } while (pm2Var.b() < b);
                A(b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Long.valueOf(pm2Var.r()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(oy5 oy5Var, boolean z) {
        String s;
        int u;
        pm2 pm2Var = (pm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = pm2Var.t();
                } else {
                    B(2);
                    s = pm2Var.s();
                }
                oy5Var.add(s);
                if (pm2Var.c()) {
                    return;
                }
                u = pm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw dz5.b();
    }

    public final void w(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = pm2Var.b() + pm2Var.v();
                do {
                    oy5Var.add(Integer.valueOf(pm2Var.v()));
                } while (pm2Var.b() < b);
                A(b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Integer.valueOf(pm2Var.v()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(oy5 oy5Var) {
        int u;
        pm2 pm2Var = (pm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = pm2Var.b() + pm2Var.v();
                do {
                    oy5Var.add(Long.valueOf(pm2Var.w()));
                } while (pm2Var.b() < b);
                A(b);
                return;
            }
            throw dz5.b();
        }
        do {
            oy5Var.add(Long.valueOf(pm2Var.w()));
            if (pm2Var.c()) {
                return;
            }
            u = pm2Var.u();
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

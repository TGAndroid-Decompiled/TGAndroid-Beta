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

    public lg0(fn2 fn2Var) {
        this.c = 0;
        Charset charset = my5.a;
        this.d = fn2Var;
        fn2Var.b = this;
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
        if (((fn2) this.d).b() == i) {
            return;
        }
        throw zy5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw zy5.b();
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
        fn2 fn2Var = (fn2) this.d;
        if (!fn2Var.c() && (i = this.a) != this.b) {
            return fn2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, spc.g(this.a, 65536) - this.b);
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
            i = ((fn2) this.d).u();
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

    public final void e(Object obj, z4a z4aVar, ra4 ra4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            z4aVar.i(obj, this, ra4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, z4a z4aVar, ra4 ra4Var) {
        fn2 fn2Var = (fn2) this.d;
        int v = fn2Var.v();
        if (fn2Var.a < 100) {
            int e = fn2Var.e(v);
            fn2Var.a++;
            z4aVar.i(obj, this, ra4Var);
            fn2Var.a(0);
            fn2Var.a--;
            fn2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fn2Var.b() + fn2Var.v();
                do {
                    ly5Var.add(Boolean.valueOf(fn2Var.f()));
                } while (fn2Var.b() < b);
                A(b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Boolean.valueOf(fn2Var.f()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final w61 h() {
        B(2);
        return ((fn2) this.d).g();
    }

    public final void i(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        if ((this.a & 7) == 2) {
            do {
                ly5Var.add(h());
                if (fn2Var.c()) {
                    return;
                }
                u = fn2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw zy5.b();
    }

    public final void j(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = fn2Var.v();
                G(v);
                int b = fn2Var.b() + v;
                do {
                    ly5Var.add(Double.valueOf(fn2Var.h()));
                } while (fn2Var.b() < b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Double.valueOf(fn2Var.h()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fn2Var.b() + fn2Var.v();
                do {
                    ly5Var.add(Integer.valueOf(fn2Var.i()));
                } while (fn2Var.b() < b);
                A(b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Integer.valueOf(fn2Var.i()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(ohd ohdVar, Class cls, ra4 ra4Var) {
        fn2 fn2Var = (fn2) this.d;
        switch (ohdVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(fn2Var.h());
            case 1:
                B(5);
                return Float.valueOf(fn2Var.l());
            case 2:
                B(0);
                return Long.valueOf(fn2Var.n());
            case 3:
                B(0);
                return Long.valueOf(fn2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(fn2Var.m());
            case 5:
                B(1);
                return Long.valueOf(fn2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(fn2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(fn2Var.f());
            case 8:
                B(2);
                return fn2Var.t();
            case 9:
            default:
                vi6.i("unsupported field type.");
                return null;
            case 10:
                B(2);
                z4a a = q79.c.a(cls);
                gz4 a2 = a.a();
                f(a2, a, ra4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(fn2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(fn2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(fn2Var.o());
            case 15:
                B(1);
                return Long.valueOf(fn2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(fn2Var.q());
            case 17:
                B(0);
                return Long.valueOf(fn2Var.r());
        }
    }

    public final void m(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    ly5Var.add(Integer.valueOf(fn2Var.j()));
                    if (!fn2Var.c()) {
                        u = fn2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw zy5.b();
        }
        int v = fn2Var.v();
        F(v);
        int b = fn2Var.b() + v;
        do {
            ly5Var.add(Integer.valueOf(fn2Var.j()));
        } while (fn2Var.b() < b);
    }

    public final void n(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = fn2Var.v();
                G(v);
                int b = fn2Var.b() + v;
                do {
                    ly5Var.add(Long.valueOf(fn2Var.k()));
                } while (fn2Var.b() < b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Long.valueOf(fn2Var.k()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    ly5Var.add(Float.valueOf(fn2Var.l()));
                    if (!fn2Var.c()) {
                        u = fn2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw zy5.b();
        }
        int v = fn2Var.v();
        F(v);
        int b = fn2Var.b() + v;
        do {
            ly5Var.add(Float.valueOf(fn2Var.l()));
        } while (fn2Var.b() < b);
    }

    public final void p(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fn2Var.b() + fn2Var.v();
                do {
                    ly5Var.add(Integer.valueOf(fn2Var.m()));
                } while (fn2Var.b() < b);
                A(b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Integer.valueOf(fn2Var.m()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fn2Var.b() + fn2Var.v();
                do {
                    ly5Var.add(Long.valueOf(fn2Var.n()));
                } while (fn2Var.b() < b);
                A(b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Long.valueOf(fn2Var.n()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    ly5Var.add(Integer.valueOf(fn2Var.o()));
                    if (!fn2Var.c()) {
                        u = fn2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw zy5.b();
        }
        int v = fn2Var.v();
        F(v);
        int b = fn2Var.b() + v;
        do {
            ly5Var.add(Integer.valueOf(fn2Var.o()));
        } while (fn2Var.b() < b);
    }

    public final void s(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = fn2Var.v();
                G(v);
                int b = fn2Var.b() + v;
                do {
                    ly5Var.add(Long.valueOf(fn2Var.p()));
                } while (fn2Var.b() < b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Long.valueOf(fn2Var.p()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fn2Var.b() + fn2Var.v();
                do {
                    ly5Var.add(Integer.valueOf(fn2Var.q()));
                } while (fn2Var.b() < b);
                A(b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Integer.valueOf(fn2Var.q()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fn2Var.b() + fn2Var.v();
                do {
                    ly5Var.add(Long.valueOf(fn2Var.r()));
                } while (fn2Var.b() < b);
                A(b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Long.valueOf(fn2Var.r()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(ly5 ly5Var, boolean z) {
        String s;
        int u;
        fn2 fn2Var = (fn2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = fn2Var.t();
                } else {
                    B(2);
                    s = fn2Var.s();
                }
                ly5Var.add(s);
                if (fn2Var.c()) {
                    return;
                }
                u = fn2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw zy5.b();
    }

    public final void w(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fn2Var.b() + fn2Var.v();
                do {
                    ly5Var.add(Integer.valueOf(fn2Var.v()));
                } while (fn2Var.b() < b);
                A(b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Integer.valueOf(fn2Var.v()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(ly5 ly5Var) {
        int u;
        fn2 fn2Var = (fn2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = fn2Var.b() + fn2Var.v();
                do {
                    ly5Var.add(Long.valueOf(fn2Var.w()));
                } while (fn2Var.b() < b);
                A(b);
                return;
            }
            throw zy5.b();
        }
        do {
            ly5Var.add(Long.valueOf(fn2Var.w()));
            if (fn2Var.c()) {
                return;
            }
            u = fn2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(hk hkVar) {
        int i = this.c;
        this.c = i + 1;
        ((hk[]) this.d)[i] = hkVar;
        this.b--;
    }

    public final synchronized void z(yz0 yz0Var) {
        while (yz0Var != null) {
            int i = this.c;
            this.c = i + 1;
            hk hkVar = (hk) yz0Var.c;
            hkVar.getClass();
            ((hk[]) this.d)[i] = hkVar;
            this.b--;
            yz0Var = (yz0) yz0Var.d;
            if (yz0Var == null || ((hk) yz0Var.c) == null) {
                yz0Var = null;
            }
        }
    }

    public lg0() {
        this.c = 0;
        this.d = new hk[100];
    }
}

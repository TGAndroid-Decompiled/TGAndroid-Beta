package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class cg0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public cg0(cm2 cm2Var) {
        this.c = 0;
        Charset charset = kt5.a;
        this.d = cm2Var;
        cm2Var.b = this;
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
        if (((cm2) this.d).b() == i) {
            return;
        }
        throw wt5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw wt5.b();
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
        cm2 cm2Var = (cm2) this.d;
        if (!cm2Var.c() && (i = this.a) != this.b) {
            return cm2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, ifc.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((nk[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized nk a() {
        nk nkVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            nkVar = ((nk[]) this.d)[i3];
            nkVar.getClass();
            ((nk[]) this.d)[this.c] = null;
        } else {
            nk nkVar2 = new nk(0, new byte[65536]);
            nk[] nkVarArr = (nk[]) this.d;
            if (i > nkVarArr.length) {
                this.d = (nk[]) Arrays.copyOf(nkVarArr, nkVarArr.length << 1);
            }
            nkVar = nkVar2;
        }
        return nkVar;
    }

    public final dg0 b() {
        return ((dg0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((cm2) this.d).u();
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
            byte[] bArr2 = ((dg0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, yw9 yw9Var, y84 y84Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            yw9Var.i(obj, this, y84Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, yw9 yw9Var, y84 y84Var) {
        cm2 cm2Var = (cm2) this.d;
        int v = cm2Var.v();
        if (cm2Var.a < 100) {
            int e = cm2Var.e(v);
            cm2Var.a++;
            yw9Var.i(obj, this, y84Var);
            cm2Var.a(0);
            cm2Var.a--;
            cm2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = cm2Var.b() + cm2Var.v();
                do {
                    jt5Var.add(Boolean.valueOf(cm2Var.f()));
                } while (cm2Var.b() < b);
                A(b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Boolean.valueOf(cm2Var.f()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final n61 h() {
        B(2);
        return ((cm2) this.d).g();
    }

    public final void i(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                jt5Var.add(h());
                if (cm2Var.c()) {
                    return;
                }
                u = cm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw wt5.b();
    }

    public final void j(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = cm2Var.v();
                G(v);
                int b = cm2Var.b() + v;
                do {
                    jt5Var.add(Double.valueOf(cm2Var.h()));
                } while (cm2Var.b() < b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Double.valueOf(cm2Var.h()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = cm2Var.b() + cm2Var.v();
                do {
                    jt5Var.add(Integer.valueOf(cm2Var.i()));
                } while (cm2Var.b() < b);
                A(b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Integer.valueOf(cm2Var.i()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(i6d i6dVar, Class cls, y84 y84Var) {
        cm2 cm2Var = (cm2) this.d;
        switch (i6dVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(cm2Var.h());
            case 1:
                B(5);
                return Float.valueOf(cm2Var.l());
            case 2:
                B(0);
                return Long.valueOf(cm2Var.n());
            case 3:
                B(0);
                return Long.valueOf(cm2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(cm2Var.m());
            case 5:
                B(1);
                return Long.valueOf(cm2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(cm2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(cm2Var.f());
            case 8:
                B(2);
                return cm2Var.t();
            case 9:
            default:
                no5.i("unsupported field type.");
                return null;
            case 10:
                B(2);
                yw9 a = dz8.c.a(cls);
                bw4 a2 = a.a();
                f(a2, a, y84Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(cm2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(cm2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(cm2Var.o());
            case 15:
                B(1);
                return Long.valueOf(cm2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(cm2Var.q());
            case 17:
                B(0);
                return Long.valueOf(cm2Var.r());
        }
    }

    public final void m(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    jt5Var.add(Integer.valueOf(cm2Var.j()));
                    if (!cm2Var.c()) {
                        u = cm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw wt5.b();
        }
        int v = cm2Var.v();
        F(v);
        int b = cm2Var.b() + v;
        do {
            jt5Var.add(Integer.valueOf(cm2Var.j()));
        } while (cm2Var.b() < b);
    }

    public final void n(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = cm2Var.v();
                G(v);
                int b = cm2Var.b() + v;
                do {
                    jt5Var.add(Long.valueOf(cm2Var.k()));
                } while (cm2Var.b() < b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Long.valueOf(cm2Var.k()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    jt5Var.add(Float.valueOf(cm2Var.l()));
                    if (!cm2Var.c()) {
                        u = cm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw wt5.b();
        }
        int v = cm2Var.v();
        F(v);
        int b = cm2Var.b() + v;
        do {
            jt5Var.add(Float.valueOf(cm2Var.l()));
        } while (cm2Var.b() < b);
    }

    public final void p(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = cm2Var.b() + cm2Var.v();
                do {
                    jt5Var.add(Integer.valueOf(cm2Var.m()));
                } while (cm2Var.b() < b);
                A(b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Integer.valueOf(cm2Var.m()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = cm2Var.b() + cm2Var.v();
                do {
                    jt5Var.add(Long.valueOf(cm2Var.n()));
                } while (cm2Var.b() < b);
                A(b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Long.valueOf(cm2Var.n()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    jt5Var.add(Integer.valueOf(cm2Var.o()));
                    if (!cm2Var.c()) {
                        u = cm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw wt5.b();
        }
        int v = cm2Var.v();
        F(v);
        int b = cm2Var.b() + v;
        do {
            jt5Var.add(Integer.valueOf(cm2Var.o()));
        } while (cm2Var.b() < b);
    }

    public final void s(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = cm2Var.v();
                G(v);
                int b = cm2Var.b() + v;
                do {
                    jt5Var.add(Long.valueOf(cm2Var.p()));
                } while (cm2Var.b() < b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Long.valueOf(cm2Var.p()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = cm2Var.b() + cm2Var.v();
                do {
                    jt5Var.add(Integer.valueOf(cm2Var.q()));
                } while (cm2Var.b() < b);
                A(b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Integer.valueOf(cm2Var.q()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = cm2Var.b() + cm2Var.v();
                do {
                    jt5Var.add(Long.valueOf(cm2Var.r()));
                } while (cm2Var.b() < b);
                A(b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Long.valueOf(cm2Var.r()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(jt5 jt5Var, boolean z) {
        String s;
        int u;
        cm2 cm2Var = (cm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = cm2Var.t();
                } else {
                    B(2);
                    s = cm2Var.s();
                }
                jt5Var.add(s);
                if (cm2Var.c()) {
                    return;
                }
                u = cm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw wt5.b();
    }

    public final void w(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = cm2Var.b() + cm2Var.v();
                do {
                    jt5Var.add(Integer.valueOf(cm2Var.v()));
                } while (cm2Var.b() < b);
                A(b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Integer.valueOf(cm2Var.v()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(jt5 jt5Var) {
        int u;
        cm2 cm2Var = (cm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = cm2Var.b() + cm2Var.v();
                do {
                    jt5Var.add(Long.valueOf(cm2Var.w()));
                } while (cm2Var.b() < b);
                A(b);
                return;
            }
            throw wt5.b();
        }
        do {
            jt5Var.add(Long.valueOf(cm2Var.w()));
            if (cm2Var.c()) {
                return;
            }
            u = cm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(nk nkVar) {
        int i = this.c;
        this.c = i + 1;
        ((nk[]) this.d)[i] = nkVar;
        this.b--;
    }

    public final synchronized void z(tz0 tz0Var) {
        while (tz0Var != null) {
            int i = this.c;
            this.c = i + 1;
            nk nkVar = (nk) tz0Var.c;
            nkVar.getClass();
            ((nk[]) this.d)[i] = nkVar;
            this.b--;
            tz0Var = (tz0) tz0Var.d;
            if (tz0Var == null || ((nk) tz0Var.c) == null) {
                tz0Var = null;
            }
        }
    }

    public cg0() {
        this.c = 0;
        this.d = new nk[100];
    }
}

package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class vg0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public vg0(dl2 dl2Var) {
        this.c = 0;
        Charset charset = gv5.a;
        this.d = dl2Var;
        dl2Var.b = this;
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
        if (((dl2) this.d).b() == i) {
            return;
        }
        throw sv5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw sv5.b();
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
        dl2 dl2Var = (dl2) this.d;
        if (!dl2Var.c() && (i = this.a) != this.b) {
            return dl2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, pjf.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((vk[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized vk a() {
        vk vkVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            vkVar = ((vk[]) this.d)[i3];
            vkVar.getClass();
            ((vk[]) this.d)[this.c] = null;
        } else {
            vk vkVar2 = new vk(0, new byte[65536]);
            vk[] vkVarArr = (vk[]) this.d;
            if (i > vkVarArr.length) {
                this.d = (vk[]) Arrays.copyOf(vkVarArr, vkVarArr.length << 1);
            }
            vkVar = vkVar2;
        }
        return vkVar;
    }

    public final wg0 b() {
        return ((wg0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((dl2) this.d).u();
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
            byte[] bArr2 = ((wg0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, gy9 gy9Var, m94 m94Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            gy9Var.i(obj, this, m94Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, gy9 gy9Var, m94 m94Var) {
        dl2 dl2Var = (dl2) this.d;
        int v = dl2Var.v();
        if (dl2Var.a < 100) {
            int e = dl2Var.e(v);
            dl2Var.a++;
            gy9Var.i(obj, this, m94Var);
            dl2Var.a(0);
            dl2Var.a--;
            dl2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = dl2Var.b() + dl2Var.v();
                do {
                    fv5Var.add(Boolean.valueOf(dl2Var.f()));
                } while (dl2Var.b() < b);
                A(b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Boolean.valueOf(dl2Var.f()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final v61 h() {
        B(2);
        return ((dl2) this.d).g();
    }

    public final void i(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        if ((this.a & 7) == 2) {
            do {
                fv5Var.add(h());
                if (dl2Var.c()) {
                    return;
                }
                u = dl2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw sv5.b();
    }

    public final void j(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = dl2Var.v();
                G(v);
                int b = dl2Var.b() + v;
                do {
                    fv5Var.add(Double.valueOf(dl2Var.h()));
                } while (dl2Var.b() < b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Double.valueOf(dl2Var.h()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = dl2Var.b() + dl2Var.v();
                do {
                    fv5Var.add(Integer.valueOf(dl2Var.i()));
                } while (dl2Var.b() < b);
                A(b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Integer.valueOf(dl2Var.i()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(dcg dcgVar, Class cls, m94 m94Var) {
        dl2 dl2Var = (dl2) this.d;
        switch (dcgVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(dl2Var.h());
            case 1:
                B(5);
                return Float.valueOf(dl2Var.l());
            case 2:
                B(0);
                return Long.valueOf(dl2Var.n());
            case 3:
                B(0);
                return Long.valueOf(dl2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(dl2Var.m());
            case 5:
                B(1);
                return Long.valueOf(dl2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(dl2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(dl2Var.f());
            case 8:
                B(2);
                return dl2Var.t();
            case 9:
            default:
                qf6.j("unsupported field type.");
                return null;
            case 10:
                B(2);
                gy9 a = q19.c.a(cls);
                mx4 a2 = a.a();
                f(a2, a, m94Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(dl2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(dl2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(dl2Var.o());
            case 15:
                B(1);
                return Long.valueOf(dl2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(dl2Var.q());
            case 17:
                B(0);
                return Long.valueOf(dl2Var.r());
        }
    }

    public final void m(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    fv5Var.add(Integer.valueOf(dl2Var.j()));
                    if (!dl2Var.c()) {
                        u = dl2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw sv5.b();
        }
        int v = dl2Var.v();
        F(v);
        int b = dl2Var.b() + v;
        do {
            fv5Var.add(Integer.valueOf(dl2Var.j()));
        } while (dl2Var.b() < b);
    }

    public final void n(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = dl2Var.v();
                G(v);
                int b = dl2Var.b() + v;
                do {
                    fv5Var.add(Long.valueOf(dl2Var.k()));
                } while (dl2Var.b() < b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Long.valueOf(dl2Var.k()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    fv5Var.add(Float.valueOf(dl2Var.l()));
                    if (!dl2Var.c()) {
                        u = dl2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw sv5.b();
        }
        int v = dl2Var.v();
        F(v);
        int b = dl2Var.b() + v;
        do {
            fv5Var.add(Float.valueOf(dl2Var.l()));
        } while (dl2Var.b() < b);
    }

    public final void p(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = dl2Var.b() + dl2Var.v();
                do {
                    fv5Var.add(Integer.valueOf(dl2Var.m()));
                } while (dl2Var.b() < b);
                A(b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Integer.valueOf(dl2Var.m()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = dl2Var.b() + dl2Var.v();
                do {
                    fv5Var.add(Long.valueOf(dl2Var.n()));
                } while (dl2Var.b() < b);
                A(b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Long.valueOf(dl2Var.n()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    fv5Var.add(Integer.valueOf(dl2Var.o()));
                    if (!dl2Var.c()) {
                        u = dl2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw sv5.b();
        }
        int v = dl2Var.v();
        F(v);
        int b = dl2Var.b() + v;
        do {
            fv5Var.add(Integer.valueOf(dl2Var.o()));
        } while (dl2Var.b() < b);
    }

    public final void s(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = dl2Var.v();
                G(v);
                int b = dl2Var.b() + v;
                do {
                    fv5Var.add(Long.valueOf(dl2Var.p()));
                } while (dl2Var.b() < b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Long.valueOf(dl2Var.p()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = dl2Var.b() + dl2Var.v();
                do {
                    fv5Var.add(Integer.valueOf(dl2Var.q()));
                } while (dl2Var.b() < b);
                A(b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Integer.valueOf(dl2Var.q()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = dl2Var.b() + dl2Var.v();
                do {
                    fv5Var.add(Long.valueOf(dl2Var.r()));
                } while (dl2Var.b() < b);
                A(b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Long.valueOf(dl2Var.r()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(fv5 fv5Var, boolean z) {
        String s;
        int u;
        dl2 dl2Var = (dl2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = dl2Var.t();
                } else {
                    B(2);
                    s = dl2Var.s();
                }
                fv5Var.add(s);
                if (dl2Var.c()) {
                    return;
                }
                u = dl2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw sv5.b();
    }

    public final void w(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = dl2Var.b() + dl2Var.v();
                do {
                    fv5Var.add(Integer.valueOf(dl2Var.v()));
                } while (dl2Var.b() < b);
                A(b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Integer.valueOf(dl2Var.v()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(fv5 fv5Var) {
        int u;
        dl2 dl2Var = (dl2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = dl2Var.b() + dl2Var.v();
                do {
                    fv5Var.add(Long.valueOf(dl2Var.w()));
                } while (dl2Var.b() < b);
                A(b);
                return;
            }
            throw sv5.b();
        }
        do {
            fv5Var.add(Long.valueOf(dl2Var.w()));
            if (dl2Var.c()) {
                return;
            }
            u = dl2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(vk vkVar) {
        int i = this.c;
        this.c = i + 1;
        ((vk[]) this.d)[i] = vkVar;
        this.b--;
    }

    public final synchronized void z(yz0 yz0Var) {
        while (yz0Var != null) {
            int i = this.c;
            this.c = i + 1;
            vk vkVar = (vk) yz0Var.c;
            vkVar.getClass();
            ((vk[]) this.d)[i] = vkVar;
            this.b--;
            yz0Var = (yz0) yz0Var.d;
            if (yz0Var == null || ((vk) yz0Var.c) == null) {
                yz0Var = null;
            }
        }
    }

    public vg0() {
        this.c = 0;
        this.d = new vk[100];
    }
}

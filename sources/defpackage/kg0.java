package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class kg0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public kg0(vm2 vm2Var) {
        this.c = 0;
        Charset charset = cx5.a;
        this.d = vm2Var;
        vm2Var.b = this;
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
        if (((vm2) this.d).b() == i) {
            return;
        }
        throw px5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw px5.b();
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
        vm2 vm2Var = (vm2) this.d;
        if (!vm2Var.c() && (i = this.a) != this.b) {
            return vm2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, wkc.g(this.a, 65536) - this.b);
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

    public final lg0 b() {
        return ((lg0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((vm2) this.d).u();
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
            byte[] bArr2 = ((lg0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, c2a c2aVar, ea4 ea4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            c2aVar.i(obj, this, ea4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, c2a c2aVar, ea4 ea4Var) {
        vm2 vm2Var = (vm2) this.d;
        int v = vm2Var.v();
        if (vm2Var.a < 100) {
            int e = vm2Var.e(v);
            vm2Var.a++;
            c2aVar.i(obj, this, ea4Var);
            vm2Var.a(0);
            vm2Var.a--;
            vm2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = vm2Var.b() + vm2Var.v();
                do {
                    bx5Var.add(Boolean.valueOf(vm2Var.f()));
                } while (vm2Var.b() < b);
                A(b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Boolean.valueOf(vm2Var.f()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final w61 h() {
        B(2);
        return ((vm2) this.d).g();
    }

    public final void i(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                bx5Var.add(h());
                if (vm2Var.c()) {
                    return;
                }
                u = vm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw px5.b();
    }

    public final void j(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = vm2Var.v();
                G(v);
                int b = vm2Var.b() + v;
                do {
                    bx5Var.add(Double.valueOf(vm2Var.h()));
                } while (vm2Var.b() < b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Double.valueOf(vm2Var.h()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = vm2Var.b() + vm2Var.v();
                do {
                    bx5Var.add(Integer.valueOf(vm2Var.i()));
                } while (vm2Var.b() < b);
                A(b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Integer.valueOf(vm2Var.i()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(gcd gcdVar, Class cls, ea4 ea4Var) {
        vm2 vm2Var = (vm2) this.d;
        switch (gcdVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(vm2Var.h());
            case 1:
                B(5);
                return Float.valueOf(vm2Var.l());
            case 2:
                B(0);
                return Long.valueOf(vm2Var.n());
            case 3:
                B(0);
                return Long.valueOf(vm2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(vm2Var.m());
            case 5:
                B(1);
                return Long.valueOf(vm2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(vm2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(vm2Var.f());
            case 8:
                B(2);
                return vm2Var.t();
            case 9:
            default:
                jh6.j("unsupported field type.");
                return null;
            case 10:
                B(2);
                c2a a = z49.c.a(cls);
                ly4 a2 = a.a();
                f(a2, a, ea4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(vm2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(vm2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(vm2Var.o());
            case 15:
                B(1);
                return Long.valueOf(vm2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(vm2Var.q());
            case 17:
                B(0);
                return Long.valueOf(vm2Var.r());
        }
    }

    public final void m(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    bx5Var.add(Integer.valueOf(vm2Var.j()));
                    if (!vm2Var.c()) {
                        u = vm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw px5.b();
        }
        int v = vm2Var.v();
        F(v);
        int b = vm2Var.b() + v;
        do {
            bx5Var.add(Integer.valueOf(vm2Var.j()));
        } while (vm2Var.b() < b);
    }

    public final void n(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = vm2Var.v();
                G(v);
                int b = vm2Var.b() + v;
                do {
                    bx5Var.add(Long.valueOf(vm2Var.k()));
                } while (vm2Var.b() < b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Long.valueOf(vm2Var.k()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    bx5Var.add(Float.valueOf(vm2Var.l()));
                    if (!vm2Var.c()) {
                        u = vm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw px5.b();
        }
        int v = vm2Var.v();
        F(v);
        int b = vm2Var.b() + v;
        do {
            bx5Var.add(Float.valueOf(vm2Var.l()));
        } while (vm2Var.b() < b);
    }

    public final void p(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = vm2Var.b() + vm2Var.v();
                do {
                    bx5Var.add(Integer.valueOf(vm2Var.m()));
                } while (vm2Var.b() < b);
                A(b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Integer.valueOf(vm2Var.m()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = vm2Var.b() + vm2Var.v();
                do {
                    bx5Var.add(Long.valueOf(vm2Var.n()));
                } while (vm2Var.b() < b);
                A(b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Long.valueOf(vm2Var.n()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    bx5Var.add(Integer.valueOf(vm2Var.o()));
                    if (!vm2Var.c()) {
                        u = vm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw px5.b();
        }
        int v = vm2Var.v();
        F(v);
        int b = vm2Var.b() + v;
        do {
            bx5Var.add(Integer.valueOf(vm2Var.o()));
        } while (vm2Var.b() < b);
    }

    public final void s(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = vm2Var.v();
                G(v);
                int b = vm2Var.b() + v;
                do {
                    bx5Var.add(Long.valueOf(vm2Var.p()));
                } while (vm2Var.b() < b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Long.valueOf(vm2Var.p()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = vm2Var.b() + vm2Var.v();
                do {
                    bx5Var.add(Integer.valueOf(vm2Var.q()));
                } while (vm2Var.b() < b);
                A(b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Integer.valueOf(vm2Var.q()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = vm2Var.b() + vm2Var.v();
                do {
                    bx5Var.add(Long.valueOf(vm2Var.r()));
                } while (vm2Var.b() < b);
                A(b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Long.valueOf(vm2Var.r()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(bx5 bx5Var, boolean z) {
        String s;
        int u;
        vm2 vm2Var = (vm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = vm2Var.t();
                } else {
                    B(2);
                    s = vm2Var.s();
                }
                bx5Var.add(s);
                if (vm2Var.c()) {
                    return;
                }
                u = vm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw px5.b();
    }

    public final void w(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = vm2Var.b() + vm2Var.v();
                do {
                    bx5Var.add(Integer.valueOf(vm2Var.v()));
                } while (vm2Var.b() < b);
                A(b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Integer.valueOf(vm2Var.v()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(bx5 bx5Var) {
        int u;
        vm2 vm2Var = (vm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = vm2Var.b() + vm2Var.v();
                do {
                    bx5Var.add(Long.valueOf(vm2Var.w()));
                } while (vm2Var.b() < b);
                A(b);
                return;
            }
            throw px5.b();
        }
        do {
            bx5Var.add(Long.valueOf(vm2Var.w()));
            if (vm2Var.c()) {
                return;
            }
            u = vm2Var.u();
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

    public kg0() {
        this.c = 0;
        this.d = new hk[100];
    }
}

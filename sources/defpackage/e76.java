package defpackage;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.WeakHashMap;
public class e76 extends fb9 {
    public int A;
    public d76 B;
    public final a76 C;
    public final b76 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public c76 p;
    public fs2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public e76(int i, boolean z) {
        this.o = true;
        this.r = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = true;
        this.y = -1;
        this.z = true;
        this.A = Integer.MIN_VALUE;
        this.B = null;
        ?? obj = new Object();
        obj.c();
        this.C = obj;
        this.D = new Object();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(rb9 rb9Var) {
        if (r() != 0) {
            F0();
            fs2 fs2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            if (r() != 0 && rb9Var.b() != 0 && J0 != null && I0 != null) {
                if (!z) {
                    return Math.abs(((gb9) J0.getLayoutParams()).b() - ((gb9) I0.getLayoutParams()).b()) + 1;
                }
                return Math.min(fs2Var.k(), fs2Var.a(I0) - fs2Var.d(J0));
            }
            return 0;
        }
        return 0;
    }

    public final int B0(rb9 rb9Var) {
        int max;
        if (r() != 0) {
            F0();
            fs2 fs2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && rb9Var.b() != 0 && J0 != null && I0 != null) {
                int min = Math.min(((gb9) J0.getLayoutParams()).b(), ((gb9) I0.getLayoutParams()).b());
                int max2 = Math.max(((gb9) J0.getLayoutParams()).b(), ((gb9) I0.getLayoutParams()).b());
                if (z3) {
                    max = Math.max(0, (rb9Var.b() - max2) - 1);
                } else {
                    max = Math.max(0, min);
                }
                if (!z) {
                    return max;
                }
                return Math.round((max * (Math.abs(fs2Var.a(I0) - fs2Var.d(J0)) / (Math.abs(((gb9) J0.getLayoutParams()).b() - ((gb9) I0.getLayoutParams()).b()) + 1))) + (fs2Var.j() - fs2Var.d(J0)));
            }
        }
        return 0;
    }

    public final int C0(rb9 rb9Var) {
        if (r() != 0) {
            F0();
            fs2 fs2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            if (r() != 0 && rb9Var.b() != 0 && J0 != null && I0 != null) {
                if (!z) {
                    return rb9Var.b();
                }
                return (int) (((fs2Var.a(I0) - fs2Var.d(J0)) / (Math.abs(((gb9) J0.getLayoutParams()).b() - ((gb9) I0.getLayoutParams()).b()) + 1)) * rb9Var.b());
            }
            return 0;
        }
        return 0;
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < fb9.G(q(0))) {
            z = true;
        }
        if (z != this.v) {
            i2 = -1;
        }
        if (!this.o) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    public final int E0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i != 66) {
                            if (i != 130 || !this.o) {
                                return Integer.MIN_VALUE;
                            }
                        } else if (this.o) {
                            return Integer.MIN_VALUE;
                        }
                    } else if (!this.o) {
                        return Integer.MIN_VALUE;
                    } else {
                        return -1;
                    }
                } else if (this.o) {
                    return Integer.MIN_VALUE;
                } else {
                    return -1;
                }
            } else if (!this.o && X0()) {
                return -1;
            }
        } else if (this.o || !X0()) {
            return -1;
        }
        return 1;
    }

    public final void F0() {
        if (this.p == null) {
            ?? obj = new Object();
            obj.a = true;
            obj.h = 0;
            obj.i = 0;
            obj.k = null;
            this.p = obj;
        }
    }

    public final int G0(xh2 xh2Var, c76 c76Var, rb9 rb9Var, boolean z) {
        int i = c76Var.c;
        int i2 = c76Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                c76Var.g = i2 + i;
            }
            b1(xh2Var, c76Var);
        }
        int i3 = c76Var.c + c76Var.h;
        while (true) {
            if ((!c76Var.l && i3 <= 0) || !c76Var.b(rb9Var)) {
                break;
            }
            b76 b76Var = this.D;
            b76Var.a = 0;
            b76Var.b = false;
            b76Var.c = false;
            b76Var.d = false;
            Y0(xh2Var, rb9Var, c76Var, b76Var);
            if (!b76Var.b) {
                int i4 = c76Var.b;
                int i5 = b76Var.a;
                c76Var.b = (c76Var.f * i5) + i4;
                if (!b76Var.c || c76Var.k != null || !rb9Var.g) {
                    c76Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = c76Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    c76Var.g = i7;
                    int i8 = c76Var.c;
                    if (i8 < 0) {
                        c76Var.g = i7 + i8;
                    }
                    b1(xh2Var, c76Var);
                }
                if (z && b76Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - c76Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((gb9) O0.getLayoutParams()).b();
    }

    public final View I0(boolean z) {
        if (this.v) {
            return O0(0, r(), z, true);
        }
        return O0(r() - 1, -1, z, true);
    }

    public final View J0(boolean z) {
        if (this.v) {
            return O0(r() - 1, -1, z, true);
        }
        return O0(0, r(), z, true);
    }

    public final int K0() {
        View O0 = O0(0, r(), false, true);
        if (O0 == null) {
            return -1;
        }
        return ((gb9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((gb9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((gb9) O0.getLayoutParams()).b();
    }

    public final View N0(int i, int i2) {
        int i3;
        int i4;
        F0();
        if (i2 > i || i2 < i) {
            if (this.q.d(q(i)) < this.q.j()) {
                i3 = 16644;
                i4 = 16388;
            } else {
                i3 = 4161;
                i4 = 4097;
            }
            if (!this.o) {
                return this.c.w(i, i2, i3, i4);
            }
            return this.d.w(i, i2, i3, i4);
        }
        return q(i);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        int i3;
        F0();
        int i4 = 320;
        if (z) {
            i3 = 24579;
        } else {
            i3 = 320;
        }
        if (!z2) {
            i4 = 0;
        }
        if (!this.o) {
            return this.c.w(i, i2, i3, i4);
        }
        return this.d.w(i, i2, i3, i4);
    }

    public View P0(xh2 xh2Var, rb9 rb9Var, int i, int i2, int i3) {
        int j;
        int i4;
        F0();
        if (this.r) {
            j = 0;
        } else {
            j = this.q.j();
        }
        int f = this.q.f();
        if (i2 > i) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = fb9.G(q);
            if (G >= 0 && G < i3) {
                if (((gb9) q.getLayoutParams()).a.j()) {
                    if (view2 == null) {
                        view2 = q;
                    }
                } else if (this.q.d(q) < f && this.q.a(q) >= j) {
                    return q;
                } else {
                    if (view == null) {
                        view = q;
                    }
                }
            }
            i += i4;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    @Override
    public View Q(View view, int i, xh2 xh2Var, rb9 rb9Var) {
        int E0;
        View N0;
        View T0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, rb9Var);
            c76 c76Var = this.p;
            c76Var.g = Integer.MIN_VALUE;
            c76Var.a = false;
            G0(xh2Var, c76Var, rb9Var, true);
            boolean z = this.v;
            if (E0 == -1) {
                if (z) {
                    N0 = N0(r() - 1, -1);
                } else {
                    N0 = N0(0, r());
                }
            } else if (z) {
                N0 = N0(0, r());
            } else {
                N0 = N0(r() - 1, -1);
            }
            if (E0 == -1) {
                T0 = U0();
            } else {
                T0 = T0();
            }
            if (T0.hasFocusable()) {
                if (N0 != null) {
                    return T0;
                }
            } else {
                return N0;
            }
        }
        return null;
    }

    public int Q0() {
        return 0;
    }

    public final int R0(int i, xh2 xh2Var, rb9 rb9Var, boolean z) {
        int f;
        int f2;
        if (this.G && this.H && (f = this.q.f() - i) > 0) {
            int i2 = -f1(-f, xh2Var, rb9Var);
            int i3 = i + i2;
            if (z && (f2 = this.q.f() - i3) > 0) {
                this.q.p(f2);
                return f2 + i2;
            }
            return i2;
        }
        return 0;
    }

    public final int S0(int i, xh2 xh2Var, rb9 rb9Var, boolean z) {
        int W0;
        int j;
        if (this.G && (W0 = i - W0()) > 0) {
            int i2 = -f1(W0, xh2Var, rb9Var);
            int i3 = i + i2;
            if (z && (j = i3 - this.q.j()) > 0) {
                this.q.p(-j);
                return i2 - j;
            }
            return i2;
        }
        return 0;
    }

    public final View T0() {
        int r;
        if (this.v) {
            r = 0;
        } else {
            r = r() - 1;
        }
        return q(r);
    }

    public final View U0() {
        int i;
        if (this.v) {
            i = r() - 1;
        } else {
            i = 0;
        }
        return q(i);
    }

    public int V0(rb9 rb9Var) {
        if (rb9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = hlc.a;
        if (recyclerView.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public void Y0(xh2 xh2Var, rb9 rb9Var, c76 c76Var, b76 b76Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        View c = c76Var.c(xh2Var);
        if (c == null) {
            b76Var.b = true;
            return;
        }
        gb9 gb9Var = (gb9) c.getLayoutParams();
        List list = c76Var.k;
        boolean z3 = this.v;
        int i5 = c76Var.f;
        if (list == null) {
            if (i5 == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z3 == z2) {
                a(-1, c, false);
            } else {
                a(0, c, false);
            }
        } else {
            if (i5 == -1) {
                z = true;
            } else {
                z = false;
            }
            if (z3 == z) {
                a(-1, c, true);
            } else {
                a(0, c, true);
            }
        }
        O(c);
        b76Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = c76Var.f;
            i3 = c76Var.b;
            int i7 = b76Var.a;
            if (i6 == -1) {
                int i8 = i3 - i7;
                i = i3;
                i3 = i8;
            } else {
                i = i7 + i3;
            }
        } else {
            int E = E();
            int c2 = this.q.c(c) + E;
            int i9 = c76Var.f;
            int i10 = c76Var.b;
            int i11 = b76Var.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                i4 = i10;
                i3 = E;
                i = c2;
                i2 = i12;
            } else {
                int i13 = i10 + i11;
                i = c2;
                i2 = i10;
                i3 = E;
                i4 = i13;
            }
        }
        fb9.N(c, i2, i3, i4, i);
        if (gb9Var.a.j() || gb9Var.a.m()) {
            b76Var.c = true;
        }
        b76Var.d = c.hasFocusable();
    }

    @Override
    public void a0(defpackage.xh2 r18, defpackage.rb9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e76.a0(xh2, rb9):void");
    }

    public void a1(View view, View view2, int i, int i2) {
        boolean z;
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = fb9.G(view);
        int G2 = fb9.G(view2);
        if (G < G2) {
            z = true;
        } else {
            z = true;
        }
        boolean z2 = this.v;
        fs2 fs2Var = this.q;
        if (z2) {
            if (z) {
                g1(G2, fs2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            }
            g1(G2, fs2Var.f() - this.q.a(view2));
        } else if (z) {
            g1(G2, fs2Var.d(view2));
        } else {
            g1(G2, fs2Var.a(view2) - this.q.b(view));
        }
    }

    @Override
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B == null && (recyclerView = this.b) != null) {
            recyclerView.l(str);
        }
    }

    @Override
    public void b0(rb9 rb9Var) {
        this.B = null;
        this.y = -1;
        this.A = Integer.MIN_VALUE;
        this.C.c();
    }

    public final void b1(xh2 xh2Var, c76 c76Var) {
        ub9 U;
        ub9 U2;
        if (c76Var.a && !c76Var.l) {
            int i = c76Var.g;
            int i2 = c76Var.i;
            if (c76Var.f == -1) {
                int r = r();
                if (i >= 0) {
                    int e = (this.q.e() - i) + i2;
                    if (this.v) {
                        for (int i3 = 0; i3 < r; i3++) {
                            View q = q(i3);
                            if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                                c1(xh2Var, 0, i3);
                                return;
                            }
                        }
                        return;
                    }
                    int i4 = r - 1;
                    for (int i5 = i4; i5 >= 0; i5--) {
                        View q2 = q(i5);
                        if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                            c1(xh2Var, i4, i5);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            d1(xh2Var, i, i2);
        }
    }

    public final void c1(xh2 xh2Var, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, xh2Var);
                }
                return;
            }
            while (i > i2) {
                h0(i, xh2Var);
                i--;
            }
        }
    }

    @Override
    public final boolean d() {
        if (!this.u && !this.o) {
            return true;
        }
        return false;
    }

    @Override
    public final d76 d0() {
        d76 d76Var = this.B;
        if (d76Var != null) {
            ?? obj = new Object();
            obj.a = d76Var.a;
            obj.b = d76Var.b;
            obj.c = d76Var.c;
            return obj;
        }
        ?? obj2 = new Object();
        if (r() > 0) {
            F0();
            boolean z = this.s ^ this.v;
            obj2.c = z;
            if (z) {
                View T0 = T0();
                obj2.b = this.q.f() - this.q.a(T0);
                obj2.a = ((gb9) T0.getLayoutParams()).b();
                return obj2;
            }
            View U0 = U0();
            obj2.a = fb9.G(U0);
            obj2.b = this.q.d(U0) - this.q.j();
            return obj2;
        }
        obj2.a = -1;
        return obj2;
    }

    public void d1(xh2 xh2Var, int i, int i2) {
        ub9 U;
        ub9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (this.v) {
                int i4 = r - 1;
                for (int i5 = i4; i5 >= 0; i5--) {
                    View q = q(i5);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(xh2Var, i4, i5);
                        return;
                    }
                }
                return;
            }
            for (int i6 = 0; i6 < r; i6++) {
                View q2 = q(i6);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(xh2Var, 0, i6);
                    return;
                }
            }
        }
    }

    @Override
    public boolean e() {
        if (!this.u && this.o) {
            return true;
        }
        return false;
    }

    public final void e1() {
        if (!this.o && X0()) {
            this.v = !this.t;
        } else {
            this.v = this.t;
        }
    }

    public final int f1(int i, xh2 xh2Var, rb9 rb9Var) {
        int i2;
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        if (i > 0) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        int abs = Math.abs(i);
        l1(i2, abs, true, rb9Var);
        c76 c76Var = this.p;
        int G0 = G0(xh2Var, c76Var, rb9Var, false) + c76Var.g;
        if (G0 < 0) {
            return 0;
        }
        if (abs > G0) {
            i = i2 * G0;
        }
        this.q.p(-i);
        this.p.j = i;
        return i;
    }

    public void g1(int i, int i2) {
        h1(i, i2, this.v);
    }

    @Override
    public int h(rb9 rb9Var) {
        return B0(rb9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        d76 d76Var = this.B;
        if (d76Var != null) {
            d76Var.a = -1;
        }
        k0();
    }

    @Override
    public int i(rb9 rb9Var) {
        return C0(rb9Var);
    }

    public final void i1(int i) {
        jx7 jx7Var;
        if (i != 0 && i != 1) {
            wd6.i(jl9.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i == this.o && this.q != null) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                jx7Var = new jx7(this, (byte) 1);
            } else {
                wd6.i("invalid orientation");
                return;
            }
        } else {
            jx7Var = new jx7(this, (byte) 0);
        }
        this.q = jx7Var;
        this.C.a = jx7Var;
        this.o = i;
        k0();
    }

    @Override
    public int j(rb9 rb9Var) {
        return A0(rb9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override
    public int k(rb9 rb9Var) {
        return B0(rb9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override
    public int l(rb9 rb9Var) {
        return C0(rb9Var);
    }

    @Override
    public int l0(int i, xh2 xh2Var, rb9 rb9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, xh2Var, rb9Var);
    }

    public final void l1(int i, int i2, boolean z, rb9 rb9Var) {
        boolean z2;
        int i3;
        int j;
        c76 c76Var = this.p;
        boolean z3 = false;
        int i4 = 1;
        if (this.q.h() == 0 && this.q.e() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c76Var.l = z2;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(rb9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        if (i == 1) {
            z3 = true;
        }
        c76 c76Var2 = this.p;
        if (z3) {
            i3 = max2;
        } else {
            i3 = max;
        }
        c76Var2.h = i3;
        if (!z3) {
            max = max2;
        }
        c76Var2.i = max;
        if (z3) {
            c76Var2.h = this.q.g() + i3;
            View T0 = T0();
            c76 c76Var3 = this.p;
            if (this.v) {
                i4 = -1;
            }
            c76Var3.e = i4;
            int G = fb9.G(T0);
            c76 c76Var4 = this.p;
            c76Var3.d = G + c76Var4.e;
            c76Var4.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            c76 c76Var5 = this.p;
            c76Var5.h = this.q.j() + c76Var5.h;
            c76 c76Var6 = this.p;
            if (!this.v) {
                i4 = -1;
            }
            c76Var6.e = i4;
            int G2 = fb9.G(U0);
            c76 c76Var7 = this.p;
            c76Var6.d = G2 + c76Var7.e;
            c76Var7.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        c76 c76Var8 = this.p;
        c76Var8.c = i2;
        if (z) {
            c76Var8.c = i2 - j;
        }
        c76Var8.g = j;
    }

    @Override
    public final void m0(int i) {
        this.y = i;
        this.A = Integer.MIN_VALUE;
        d76 d76Var = this.B;
        if (d76Var != null) {
            d76Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        int i3;
        this.p.c = this.q.f() - i2;
        c76 c76Var = this.p;
        if (this.v) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        c76Var.e = i3;
        c76Var.d = i;
        c76Var.f = 1;
        c76Var.b = i2;
        c76Var.g = Integer.MIN_VALUE;
    }

    @Override
    public int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        if (!this.o) {
            return 0;
        }
        return f1(i, xh2Var, rb9Var);
    }

    public final void n1(int i, int i2) {
        int i3;
        this.p.c = i2 - this.q.j();
        c76 c76Var = this.p;
        c76Var.d = i;
        if (this.v) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        c76Var.e = i3;
        c76Var.f = -1;
        c76Var.b = i2;
        c76Var.g = Integer.MIN_VALUE;
    }

    @Override
    public boolean x0() {
        if (this.B == null && this.s == this.w) {
            return true;
        }
        return false;
    }

    public void y0(rb9 rb9Var, int[] iArr) {
        int i;
        int V0 = V0(rb9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(rb9 rb9Var, c76 c76Var, pn pnVar) {
        int i = c76Var.d;
        if (i >= 0 && i < rb9Var.b()) {
            pnVar.b(i, Math.max(0, c76Var.g));
        }
    }

    public e76() {
        this(1, false);
    }

    public void Z0(xh2 xh2Var, rb9 rb9Var, a76 a76Var, int i) {
    }
}

package defpackage;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.WeakHashMap;
public class lb6 extends mg9 {
    public int A;
    public kb6 B;
    public final hb6 C;
    public final ib6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public jb6 p;
    public lu2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public lb6(int i, boolean z) {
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

    public final int A0(yg9 yg9Var) {
        if (r() != 0) {
            F0();
            lu2 lu2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            if (r() != 0 && yg9Var.b() != 0 && J0 != null && I0 != null) {
                if (!z) {
                    return Math.abs(((ng9) J0.getLayoutParams()).b() - ((ng9) I0.getLayoutParams()).b()) + 1;
                }
                return Math.min(lu2Var.k(), lu2Var.a(I0) - lu2Var.d(J0));
            }
            return 0;
        }
        return 0;
    }

    public final int B0(yg9 yg9Var) {
        int max;
        if (r() != 0) {
            F0();
            lu2 lu2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && yg9Var.b() != 0 && J0 != null && I0 != null) {
                int min = Math.min(((ng9) J0.getLayoutParams()).b(), ((ng9) I0.getLayoutParams()).b());
                int max2 = Math.max(((ng9) J0.getLayoutParams()).b(), ((ng9) I0.getLayoutParams()).b());
                if (z3) {
                    max = Math.max(0, (yg9Var.b() - max2) - 1);
                } else {
                    max = Math.max(0, min);
                }
                if (!z) {
                    return max;
                }
                return Math.round((max * (Math.abs(lu2Var.a(I0) - lu2Var.d(J0)) / (Math.abs(((ng9) J0.getLayoutParams()).b() - ((ng9) I0.getLayoutParams()).b()) + 1))) + (lu2Var.j() - lu2Var.d(J0)));
            }
        }
        return 0;
    }

    public final int C0(yg9 yg9Var) {
        if (r() != 0) {
            F0();
            lu2 lu2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            if (r() != 0 && yg9Var.b() != 0 && J0 != null && I0 != null) {
                if (!z) {
                    return yg9Var.b();
                }
                return (int) (((lu2Var.a(I0) - lu2Var.d(J0)) / (Math.abs(((ng9) J0.getLayoutParams()).b() - ((ng9) I0.getLayoutParams()).b()) + 1)) * yg9Var.b());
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
        if (i < mg9.G(q(0))) {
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

    public final int G0(yj2 yj2Var, jb6 jb6Var, yg9 yg9Var, boolean z) {
        int i = jb6Var.c;
        int i2 = jb6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                jb6Var.g = i2 + i;
            }
            b1(yj2Var, jb6Var);
        }
        int i3 = jb6Var.c + jb6Var.h;
        while (true) {
            if ((!jb6Var.l && i3 <= 0) || !jb6Var.b(yg9Var)) {
                break;
            }
            ib6 ib6Var = this.D;
            ib6Var.a = 0;
            ib6Var.b = false;
            ib6Var.c = false;
            ib6Var.d = false;
            Y0(yj2Var, yg9Var, jb6Var, ib6Var);
            if (!ib6Var.b) {
                int i4 = jb6Var.b;
                int i5 = ib6Var.a;
                jb6Var.b = (jb6Var.f * i5) + i4;
                if (!ib6Var.c || jb6Var.k != null || !yg9Var.g) {
                    jb6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = jb6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    jb6Var.g = i7;
                    int i8 = jb6Var.c;
                    if (i8 < 0) {
                        jb6Var.g = i7 + i8;
                    }
                    b1(yj2Var, jb6Var);
                }
                if (z && ib6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - jb6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ng9) O0.getLayoutParams()).b();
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
        return ((ng9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ng9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((ng9) O0.getLayoutParams()).b();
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
                return this.c.e(i, i2, i3, i4);
            }
            return this.d.e(i, i2, i3, i4);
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
            return this.c.e(i, i2, i3, i4);
        }
        return this.d.e(i, i2, i3, i4);
    }

    public View P0(yj2 yj2Var, yg9 yg9Var, int i, int i2, int i3) {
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
            int G = mg9.G(q);
            if (G >= 0 && G < i3) {
                if (((ng9) q.getLayoutParams()).a.j()) {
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
    public View Q(View view, int i, yj2 yj2Var, yg9 yg9Var) {
        int E0;
        View N0;
        View T0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, yg9Var);
            jb6 jb6Var = this.p;
            jb6Var.g = Integer.MIN_VALUE;
            jb6Var.a = false;
            G0(yj2Var, jb6Var, yg9Var, true);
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

    public final int R0(int i, yj2 yj2Var, yg9 yg9Var, boolean z) {
        int f;
        int f2;
        if (this.G && this.H && (f = this.q.f() - i) > 0) {
            int i2 = -f1(-f, yj2Var, yg9Var);
            int i3 = i + i2;
            if (z && (f2 = this.q.f() - i3) > 0) {
                this.q.p(f2);
                return f2 + i2;
            }
            return i2;
        }
        return 0;
    }

    public final int S0(int i, yj2 yj2Var, yg9 yg9Var, boolean z) {
        int W0;
        int j;
        if (this.G && (W0 = i - W0()) > 0) {
            int i2 = -f1(W0, yj2Var, yg9Var);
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

    public int V0(yg9 yg9Var) {
        if (yg9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = jrc.a;
        if (recyclerView.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public void Y0(yj2 yj2Var, yg9 yg9Var, jb6 jb6Var, ib6 ib6Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        View c = jb6Var.c(yj2Var);
        if (c == null) {
            ib6Var.b = true;
            return;
        }
        ng9 ng9Var = (ng9) c.getLayoutParams();
        List list = jb6Var.k;
        boolean z3 = this.v;
        int i5 = jb6Var.f;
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
        ib6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = jb6Var.f;
            i3 = jb6Var.b;
            int i7 = ib6Var.a;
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
            int i9 = jb6Var.f;
            int i10 = jb6Var.b;
            int i11 = ib6Var.a;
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
        mg9.N(c, i2, i3, i4, i);
        if (ng9Var.a.j() || ng9Var.a.m()) {
            ib6Var.c = true;
        }
        ib6Var.d = c.hasFocusable();
    }

    @Override
    public void a0(defpackage.yj2 r18, defpackage.yg9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb6.a0(yj2, yg9):void");
    }

    public void a1(View view, View view2, int i, int i2) {
        boolean z;
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = mg9.G(view);
        int G2 = mg9.G(view2);
        if (G < G2) {
            z = true;
        } else {
            z = true;
        }
        boolean z2 = this.v;
        lu2 lu2Var = this.q;
        if (z2) {
            if (z) {
                g1(G2, lu2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            }
            g1(G2, lu2Var.f() - this.q.a(view2));
        } else if (z) {
            g1(G2, lu2Var.d(view2));
        } else {
            g1(G2, lu2Var.a(view2) - this.q.b(view));
        }
    }

    @Override
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B == null && (recyclerView = this.b) != null) {
            recyclerView.m(str);
        }
    }

    @Override
    public void b0(yg9 yg9Var) {
        this.B = null;
        this.y = -1;
        this.A = Integer.MIN_VALUE;
        this.C.c();
    }

    public final void b1(yj2 yj2Var, jb6 jb6Var) {
        bh9 V;
        bh9 V2;
        if (jb6Var.a && !jb6Var.l) {
            int i = jb6Var.g;
            int i2 = jb6Var.i;
            if (jb6Var.f == -1) {
                int r = r();
                if (i >= 0) {
                    int e = (this.q.e() - i) + i2;
                    if (this.v) {
                        for (int i3 = 0; i3 < r; i3++) {
                            View q = q(i3);
                            if (q != null && (V2 = this.b.V(q)) != null && !V2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                                c1(yj2Var, 0, i3);
                                return;
                            }
                        }
                        return;
                    }
                    int i4 = r - 1;
                    for (int i5 = i4; i5 >= 0; i5--) {
                        View q2 = q(i5);
                        if (q2 != null && (V = this.b.V(q2)) != null && !V.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                            c1(yj2Var, i4, i5);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            d1(yj2Var, i, i2);
        }
    }

    public final void c1(yj2 yj2Var, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, yj2Var);
                }
                return;
            }
            while (i > i2) {
                h0(i, yj2Var);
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
    public final kb6 d0() {
        kb6 kb6Var = this.B;
        if (kb6Var != null) {
            ?? obj = new Object();
            obj.a = kb6Var.a;
            obj.b = kb6Var.b;
            obj.c = kb6Var.c;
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
                obj2.a = ((ng9) T0.getLayoutParams()).b();
                return obj2;
            }
            View U0 = U0();
            obj2.a = mg9.G(U0);
            obj2.b = this.q.d(U0) - this.q.j();
            return obj2;
        }
        obj2.a = -1;
        return obj2;
    }

    public void d1(yj2 yj2Var, int i, int i2) {
        bh9 V;
        bh9 V2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (this.v) {
                int i4 = r - 1;
                for (int i5 = i4; i5 >= 0; i5--) {
                    View q = q(i5);
                    if (q != null && (V2 = this.b.V(q)) != null && !V2.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(yj2Var, i4, i5);
                        return;
                    }
                }
                return;
            }
            for (int i6 = 0; i6 < r; i6++) {
                View q2 = q(i6);
                if (q2 != null && (V = this.b.V(q2)) != null && !V.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(yj2Var, 0, i6);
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

    public final int f1(int i, yj2 yj2Var, yg9 yg9Var) {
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
        l1(i2, abs, true, yg9Var);
        jb6 jb6Var = this.p;
        int G0 = G0(yj2Var, jb6Var, yg9Var, false) + jb6Var.g;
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
    public int h(yg9 yg9Var) {
        return B0(yg9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        kb6 kb6Var = this.B;
        if (kb6Var != null) {
            kb6Var.a = -1;
        }
        k0();
    }

    @Override
    public int i(yg9 yg9Var) {
        return C0(yg9Var);
    }

    public final void i1(int i) {
        p28 p28Var;
        if (i != 0 && i != 1) {
            ei6.j(ms9.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i == this.o && this.q != null) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                p28Var = new p28(this, (byte) 1);
            } else {
                ei6.j("invalid orientation");
                return;
            }
        } else {
            p28Var = new p28(this, (byte) 0);
        }
        this.q = p28Var;
        this.C.a = p28Var;
        this.o = i;
        k0();
    }

    @Override
    public int j(yg9 yg9Var) {
        return A0(yg9Var);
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
    public int k(yg9 yg9Var) {
        return B0(yg9Var);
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
    public int l(yg9 yg9Var) {
        return C0(yg9Var);
    }

    @Override
    public int l0(int i, yj2 yj2Var, yg9 yg9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, yj2Var, yg9Var);
    }

    public final void l1(int i, int i2, boolean z, yg9 yg9Var) {
        boolean z2;
        int i3;
        int j;
        jb6 jb6Var = this.p;
        boolean z3 = false;
        int i4 = 1;
        if (this.q.h() == 0 && this.q.e() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        jb6Var.l = z2;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(yg9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        if (i == 1) {
            z3 = true;
        }
        jb6 jb6Var2 = this.p;
        if (z3) {
            i3 = max2;
        } else {
            i3 = max;
        }
        jb6Var2.h = i3;
        if (!z3) {
            max = max2;
        }
        jb6Var2.i = max;
        if (z3) {
            jb6Var2.h = this.q.g() + i3;
            View T0 = T0();
            jb6 jb6Var3 = this.p;
            if (this.v) {
                i4 = -1;
            }
            jb6Var3.e = i4;
            int G = mg9.G(T0);
            jb6 jb6Var4 = this.p;
            jb6Var3.d = G + jb6Var4.e;
            jb6Var4.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            jb6 jb6Var5 = this.p;
            jb6Var5.h = this.q.j() + jb6Var5.h;
            jb6 jb6Var6 = this.p;
            if (!this.v) {
                i4 = -1;
            }
            jb6Var6.e = i4;
            int G2 = mg9.G(U0);
            jb6 jb6Var7 = this.p;
            jb6Var6.d = G2 + jb6Var7.e;
            jb6Var7.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        jb6 jb6Var8 = this.p;
        jb6Var8.c = i2;
        if (z) {
            jb6Var8.c = i2 - j;
        }
        jb6Var8.g = j;
    }

    @Override
    public final void m0(int i) {
        this.y = i;
        this.A = Integer.MIN_VALUE;
        kb6 kb6Var = this.B;
        if (kb6Var != null) {
            kb6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        int i3;
        this.p.c = this.q.f() - i2;
        jb6 jb6Var = this.p;
        if (this.v) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        jb6Var.e = i3;
        jb6Var.d = i;
        jb6Var.f = 1;
        jb6Var.b = i2;
        jb6Var.g = Integer.MIN_VALUE;
    }

    @Override
    public int n0(int i, yj2 yj2Var, yg9 yg9Var) {
        if (!this.o) {
            return 0;
        }
        return f1(i, yj2Var, yg9Var);
    }

    public final void n1(int i, int i2) {
        int i3;
        this.p.c = i2 - this.q.j();
        jb6 jb6Var = this.p;
        jb6Var.d = i;
        if (this.v) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        jb6Var.e = i3;
        jb6Var.f = -1;
        jb6Var.b = i2;
        jb6Var.g = Integer.MIN_VALUE;
    }

    @Override
    public boolean x0() {
        if (this.B == null && this.s == this.w) {
            return true;
        }
        return false;
    }

    public void y0(yg9 yg9Var, int[] iArr) {
        int i;
        int V0 = V0(yg9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(yg9 yg9Var, jb6 jb6Var, qo qoVar) {
        int i = jb6Var.d;
        if (i >= 0 && i < yg9Var.b()) {
            qoVar.b(i, Math.max(0, jb6Var.g));
        }
    }

    public lb6() {
        this(1, false);
    }

    public void Z0(yj2 yj2Var, yg9 yg9Var, hb6 hb6Var, int i) {
    }
}

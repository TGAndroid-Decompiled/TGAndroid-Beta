package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;
public final class tl8 implements il8 {
    public final il8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public tl8(il8 il8Var) {
        this.a = il8Var;
    }

    @Override
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override
    public final void A0(int i, bx6 bx6Var) {
        V0();
        this.a.A0(i, bx6Var);
    }

    @Override
    public final hmc B() {
        V0();
        return this.a.B();
    }

    @Override
    public final Looper B0() {
        return this.a.B0();
    }

    @Override
    public final void C() {
        V0();
        this.a.C();
    }

    @Override
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override
    public final void D0(bx6 bx6Var) {
        V0();
        this.a.D0(bx6Var);
    }

    @Override
    public final void E() {
        V0();
        this.a.E();
    }

    @Override
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override
    public final n00 F() {
        V0();
        return this.a.F();
    }

    @Override
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override
    public final z7c G0() {
        V0();
        return this.a.G0();
    }

    @Override
    public final vg3 H() {
        V0();
        return this.a.H();
    }

    @Override
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override
    public final void I() {
        V0();
        this.a.I();
    }

    @Override
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override
    public final void M(z7c z7cVar) {
        V0();
        this.a.M(z7cVar);
    }

    @Override
    public final jx6 M0() {
        V0();
        return this.a.M0();
    }

    @Override
    public final boolean N() {
        return this.a.N();
    }

    @Override
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final hl8 Q0() {
        int i;
        boolean z;
        int i2;
        boolean z2;
        bx6 bx6Var;
        long j;
        long j2;
        int i3;
        int i4;
        boolean z3;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        boolean z4 = false;
        if (m02) {
            i = l0();
        } else {
            i = 0;
        }
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        if (m02) {
            i2 = A();
        } else {
            i2 = 0;
        }
        if (i2 >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        v2f.p(z2);
        if (m02) {
            wxb y0 = y0();
            if (!y0.p()) {
                if (i < y0.o()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v2f.p(z3);
                vxb m = y0.m(i, new vxb(), 0L);
                if (i2 == gic.i(i2, m.m, m.n)) {
                    z4 = true;
                }
                v2f.p(z4);
            }
        }
        if (m0) {
            bx6Var = u();
        } else {
            bx6Var = null;
        }
        bx6 bx6Var2 = bx6Var;
        if (m0) {
            long k = k();
            long Y = Y();
            int k0 = k0();
            i4 = L();
            j = k;
            j2 = Y;
            i3 = k0;
        } else {
            j = 0;
            j2 = 0;
            i3 = -1;
            i4 = -1;
        }
        return new hl8(null, i, bx6Var2, null, i2, j, j2, i3, i4);
    }

    @Override
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final pfa R0() {
        boolean z;
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        boolean z2;
        long j5;
        long j6;
        long j7;
        boolean m0 = m0(16);
        hl8 Q0 = Q0();
        if (m0 && m()) {
            z = true;
        } else {
            z = false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m0) {
            long duration = getDuration();
            long b0 = b0();
            int w = w();
            j3 = o();
            j = n();
            j2 = z();
            j4 = H0();
            i = w;
            z2 = z;
            j5 = elapsedRealtime;
            j6 = duration;
            j7 = b0;
        } else {
            j = -9223372036854775807L;
            j2 = -9223372036854775807L;
            j3 = 0;
            j4 = 0;
            i = 0;
            z2 = z;
            j5 = elapsedRealtime;
            j6 = -9223372036854775807L;
            j7 = 0;
        }
        return new pfa(Q0, z2, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override
    public final void S() {
        V0();
        this.a.S();
    }

    public final bx6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final wxb T0() {
        if (m0(17)) {
            return y0();
        }
        if (S0() != null) {
            return new sl8(this);
        }
        return wxb.a;
    }

    @Override
    public final f84 U() {
        V0();
        return this.a.U();
    }

    public final jx6 U0() {
        if (m0(18)) {
            return M0();
        }
        return jx6.M;
    }

    @Override
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        boolean z;
        if (Looper.myLooper() == this.a.B0()) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
    }

    @Override
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override
    public final void a() {
        V0();
        this.a.a();
    }

    @Override
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override
    public final void b() {
        V0();
        this.a.b();
    }

    @Override
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override
    public final void c(tk8 tk8Var) {
        V0();
        this.a.c(tk8Var);
    }

    @Override
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override
    public final void d(long j) {
        V0();
        this.a.d(j);
    }

    @Override
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override
    public final c8c f0() {
        V0();
        return this.a.f0();
    }

    @Override
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override
    public final jx6 g0() {
        V0();
        return this.a.g0();
    }

    @Override
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override
    public final m63 h0() {
        V0();
        return this.a.h0();
    }

    @Override
    public final tk8 i() {
        V0();
        return this.a.i();
    }

    @Override
    public final void i0(n00 n00Var, boolean z) {
        this.a.i0(n00Var, z);
    }

    @Override
    public final void j() {
        V0();
        this.a.j();
    }

    @Override
    public final void j0(jx6 jx6Var) {
        V0();
        this.a.j0(jx6Var);
    }

    @Override
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override
    public final void p0(gl8 gl8Var) {
        V0();
        synchronized (this.b) {
            gl8 gl8Var2 = (gl8) this.b.remove(gl8Var);
            il8 il8Var = this.a;
            if (gl8Var2 != null) {
                gl8Var = gl8Var2;
            }
            il8Var.p0(gl8Var);
        }
    }

    @Override
    public final el8 q() {
        V0();
        return this.a.q();
    }

    @Override
    public final void q0(bx6 bx6Var) {
        V0();
        this.a.q0(bx6Var);
    }

    @Override
    public final void r(bx6 bx6Var, long j) {
        V0();
        this.a.r(bx6Var, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override
    public final void t() {
        V0();
        this.a.t();
    }

    @Override
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override
    public final bx6 u() {
        V0();
        return this.a.u();
    }

    @Override
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override
    public final void y(gl8 gl8Var) {
        V0();
        synchronized (this.b) {
            nr4 nr4Var = (nr4) this.b.get(gl8Var);
            if (nr4Var == null) {
                nr4Var = new nr4(this, gl8Var);
            }
            this.a.y(nr4Var);
            this.b.put(gl8Var, nr4Var);
        }
    }

    @Override
    public final wxb y0() {
        V0();
        return this.a.y0();
    }

    @Override
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}

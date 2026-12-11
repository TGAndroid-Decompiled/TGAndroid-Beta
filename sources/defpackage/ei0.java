package defpackage;
public abstract class ei0 implements co8 {
    public boolean E;
    public boolean F;
    public b57 H;
    public uf3 J;
    public final byte b;
    public ki9 d;
    public int e;
    public zn8 f;
    public epb h;
    public byte n;
    public o0a r;
    public sr4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final bq4 c = new bq4((byte) 2);
    public long y = Long.MIN_VALUE;
    public j0c G = j0c.a;
    public long I = -9223372036854775807L;

    public ei0(int i) {
        this.b = i;
    }

    public final int A(bq4 bq4Var, zb3 zb3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        o0a o0aVar = this.r;
        o0aVar.getClass();
        int r = o0aVar.r(bq4Var, zb3Var, i);
        if (r == -4) {
            if (zb3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.E) {
                    return -4;
                }
                return -3;
            }
            long j = zb3Var.e + this.w;
            zb3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return r;
            }
        } else if (r == -5) {
            sr4 sr4Var = (sr4) bq4Var.c;
            sr4Var.getClass();
            long j2 = sr4Var.y;
            if (j2 != Long.MAX_VALUE) {
                rr4 a = sr4Var.a();
                a.x = j2 + this.w;
                bq4Var.c = new sr4(a);
            }
        }
        return r;
    }

    public abstract void B(long j, long j2);

    public final void C(sr4[] sr4VarArr, o0a o0aVar, long j, long j2, b57 b57Var) {
        g5f.p(!this.E);
        this.r = o0aVar;
        this.H = b57Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = sr4VarArr;
        this.w = j2;
        y(sr4VarArr, j, j2, b57Var);
    }

    public final void D(long j, boolean z, boolean z2) {
        this.E = false;
        this.x = j;
        this.y = j;
        if (!z2) {
            if (F(j) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        s(j, z, z2);
    }

    public final int F(long j) {
        o0a o0aVar = this.r;
        o0aVar.getClass();
        return o0aVar.n(j - this.w);
    }

    public int G(sr4 sr4Var) {
        if ("application/x-camera-motion".equals(sr4Var.t)) {
            return xz6.a(4, 0, 0, 0);
        }
        return xz6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        b57 b57Var;
        if (!this.G.p() && (b57Var = this.H) != null) {
            int b = this.G.b(b57Var.a);
            if (b == -1) {
                this.I = -9223372036854775807L;
                return;
            }
            this.I = this.G.f(b, new g0c(), false).d;
            int i = b57Var.b;
            if (i != -1) {
                this.I = ga.c.a(i).e[b57Var.c];
                return;
            }
            int i2 = b57Var.e;
            if (i2 != -1) {
                ga.c.a(i2).getClass();
                this.I = 0L;
                return;
            }
            return;
        }
        this.I = -9223372036854775807L;
    }

    public final defpackage.m84 e(java.lang.Throwable r11, defpackage.sr4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei0.e(java.lang.Throwable, sr4, boolean, int):m84");
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            if (o() || n()) {
                return 1000000L;
            }
            return 10000L;
        }
        return 10000L;
    }

    public cs6 h() {
        return null;
    }

    public String i() {
        return "CameraMotionRenderer";
    }

    public final boolean m() {
        if (this.y == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public boolean n() {
        return m();
    }

    public boolean o() {
        return true;
    }

    public final boolean p() {
        if (m()) {
            return this.E;
        }
        o0a o0aVar = this.r;
        o0aVar.getClass();
        return o0aVar.j();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        uf3 uf3Var;
        synchronized (this.a) {
            uf3Var = this.J;
        }
        if (uf3Var != null) {
            uf3Var.g.getClass();
        }
    }

    public void f() {
    }

    public void t() {
    }

    public void v() {
    }

    public void w() {
    }

    public void x() {
    }

    public void z() {
    }

    public void E(float f, float f2) {
    }

    @Override
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(sr4[] sr4VarArr, long j, long j2, b57 b57Var) {
    }
}

package defpackage;
public final class ul2 implements t3a {
    public final t3a a;
    public final boolean b;
    public boolean c;
    public final vl2 d;

    public ul2(vl2 vl2Var, t3a t3aVar, boolean z) {
        this.d = vl2Var;
        this.a = t3aVar;
        this.b = z;
    }

    @Override
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        if (this.b) {
            return (a & (-3)) | 4;
        }
        return a;
    }

    @Override
    public final void f() {
        this.a.f();
    }

    @Override
    public final boolean j() {
        if (!this.d.b() && this.a.j()) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.o(j);
    }

    @Override
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        vl2 vl2Var = this.d;
        if (vl2Var.b()) {
            return -3;
        }
        if (this.c) {
            ic3Var.setFlags(4);
            return -4;
        }
        long v = vl2Var.v();
        int r = this.a.r(fn4Var, ic3Var, i);
        if (vl2Var.h != -9223372036854775807L && r != -3) {
            vl2Var.h = -9223372036854775807L;
        }
        if (r == -5) {
            long j = vl2Var.n;
            long j2 = vl2Var.r;
            is4 is4Var = (is4) fn4Var.c;
            is4Var.getClass();
            int i2 = is4Var.S;
            int i3 = is4Var.R;
            if (i3 != 0 || i2 != 0) {
                if (j != 0) {
                    i3 = 0;
                }
                if (j2 != Long.MIN_VALUE) {
                    i2 = 0;
                }
                hs4 a = is4Var.a();
                a.Q = i3;
                a.R = i2;
                fn4Var.c = new is4(a);
            }
            return -5;
        }
        long j3 = vl2Var.r;
        if (j3 != Long.MIN_VALUE && ((r == -4 && ic3Var.e >= j3) || (r == -3 && v == Long.MIN_VALUE && !ic3Var.d))) {
            ic3Var.clear();
            ic3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        return r;
    }
}

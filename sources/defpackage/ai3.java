package defpackage;

import java.util.List;
public final class ai3 implements rf4 {
    public final byte a;
    public final Object b;

    public ai3() {
        this.a = (byte) 1;
        this.b = new dv7(sxb.E, 16);
    }

    @Override
    public final rf4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (dv7) this.b;
        }
    }

    @Override
    public final int b(sf4 sf4Var, u41 u41Var) {
        switch (this.a) {
            case 0:
                if (((vg3) sf4Var).g(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((dv7) this.b).b(sf4Var, u41Var);
        }
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((dv7) this.b).c(sf4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((dv7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                zv4 zv4Var = x06.b;
                return zp9.e;
            default:
                return ((dv7) this.b).m;
        }
    }

    @Override
    public final void f(tf4 tf4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                llc m1 = tf4Var.m1(0, 3);
                tf4Var.z1(new kf0(-9223372036854775807L));
                tf4Var.Z();
                gx4 gx4Var = (gx4) obj;
                fx4 a = gx4Var.a();
                a.s = lt7.n("text/x-unknown");
                a.k = gx4Var.t;
                bxb.t(a, m1);
                return;
            default:
                ((dv7) obj).f(new ef9(tf4Var, (byte) 9));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public ai3(gx4 gx4Var) {
        this.a = (byte) 0;
        this.b = gx4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}

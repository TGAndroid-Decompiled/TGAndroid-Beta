package defpackage;
public final class q96 extends y1 {
    public final p96 a = new hl6();
    public final int b;
    public boolean c;

    public q96(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(hk0 hk0Var) {
        if (this.c) {
            hk0 hk0Var2 = (hk0) ((hl6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final hk0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final al2 h(zp3 zp3Var) {
        boolean z = false;
        if (zp3Var.h) {
            if (((hl6) this.a.c) != null) {
                hk0 e = zp3Var.h().e();
                this.c = ((e instanceof e18) || (e instanceof p96)) ? true : true;
                return al2.a(zp3Var.e);
            }
            return null;
        }
        int i = zp3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new al2(-1, zp3Var.c + i2, false);
        }
        return null;
    }
}

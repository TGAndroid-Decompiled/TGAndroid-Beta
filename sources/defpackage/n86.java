package defpackage;
public final class n86 extends y1 {
    public final m86 a = new dk6();
    public final int b;
    public boolean c;

    public n86(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(hk0 hk0Var) {
        if (this.c) {
            hk0 hk0Var2 = (hk0) ((dk6) this.a.b);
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
    public final zk2 h(wp3 wp3Var) {
        boolean z = false;
        if (wp3Var.h) {
            if (((dk6) this.a.c) != null) {
                hk0 e = wp3Var.h().e();
                this.c = ((e instanceof xz7) || (e instanceof m86)) ? true : true;
                return zk2.a(wp3Var.e);
            }
            return null;
        }
        int i = wp3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new zk2(-1, wp3Var.c + i2, false);
        }
        return null;
    }
}

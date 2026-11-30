package defpackage;
public final class h86 extends y1 {
    public final f86 a;
    public boolean b;
    public int c;

    public h86(f86 f86Var) {
        this.a = f86Var;
    }

    @Override
    public final boolean b(hk0 hk0Var) {
        if (!(hk0Var instanceof m86)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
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
        if (wp3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return zk2.a(wp3Var.b);
    }
}

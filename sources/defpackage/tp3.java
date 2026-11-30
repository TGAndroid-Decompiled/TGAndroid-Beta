package defpackage;
public final class tp3 extends y1 {
    public final byte a;
    public final hk0 b;

    public tp3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new dk6();
                return;
            default:
                this.b = new dk6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(hk0 hk0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hk0Var);
        }
    }

    @Override
    public final hk0 e() {
        byte b = this.a;
        hk0 hk0Var = this.b;
        switch (b) {
            case 0:
                return (sp3) hk0Var;
            default:
                return (ypb) hk0Var;
        }
    }

    @Override
    public final boolean f() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.f();
        }
    }

    @Override
    public final zk2 h(wp3 wp3Var) {
        switch (this.a) {
            case 0:
                return zk2.a(wp3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

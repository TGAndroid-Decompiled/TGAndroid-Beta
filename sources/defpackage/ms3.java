package defpackage;
public final class ms3 extends y1 {
    public final byte a;
    public final ql0 b;

    public ms3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new jq6();
                return;
            default:
                this.b = new jq6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(ql0 ql0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(ql0Var);
        }
    }

    @Override
    public final ql0 e() {
        byte b = this.a;
        ql0 ql0Var = this.b;
        switch (b) {
            case 0:
                return (ls3) ql0Var;
            default:
                return (xzb) ql0Var;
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
    public final an2 h(ps3 ps3Var) {
        switch (this.a) {
            case 0:
                return an2.a(ps3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

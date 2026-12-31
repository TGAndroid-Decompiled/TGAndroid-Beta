package defpackage;
public final class jr3 extends x1 {
    public final byte a;
    public final cm0 b;

    public jr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new an6();
                return;
            default:
                this.b = new an6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(cm0 cm0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(cm0Var);
        }
    }

    @Override
    public final cm0 e() {
        byte b = this.a;
        cm0 cm0Var = this.b;
        switch (b) {
            case 0:
                return (ir3) cm0Var;
            default:
                return (kue) cm0Var;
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
    public final yk2 h(mr3 mr3Var) {
        switch (this.a) {
            case 0:
                return yk2.a(mr3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

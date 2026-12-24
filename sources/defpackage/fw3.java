package defpackage;
public final class fw3 extends x1 {
    public final byte a;
    public final in0 b;

    public fw3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new lw6();
                return;
            default:
                this.b = new lw6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(in0 in0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(in0Var);
        }
    }

    @Override
    public final in0 e() {
        byte b = this.a;
        in0 in0Var = this.b;
        switch (b) {
            case 0:
                return (ew3) in0Var;
            default:
                return (u7c) in0Var;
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
    public final hp2 h(iw3 iw3Var) {
        switch (this.a) {
            case 0:
                return hp2.a(iw3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

package defpackage;
public final class gs3 extends y1 {
    public final byte a;
    public final rl0 b;

    public gs3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new pp6();
                return;
            default:
                this.b = new pp6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(rl0 rl0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(rl0Var);
        }
    }

    @Override
    public final rl0 e() {
        byte b = this.a;
        rl0 rl0Var = this.b;
        switch (b) {
            case 0:
                return (fs3) rl0Var;
            default:
                return (fxb) rl0Var;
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
    public final cn2 h(js3 js3Var) {
        switch (this.a) {
            case 0:
                return cn2.a(js3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

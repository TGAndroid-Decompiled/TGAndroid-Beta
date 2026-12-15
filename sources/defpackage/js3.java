package defpackage;
public final class js3 extends y1 {
    public final byte a;
    public final rl0 b;

    public js3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new up6();
                return;
            default:
                this.b = new up6();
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
                return (is3) rl0Var;
            default:
                return (qxb) rl0Var;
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
    public final cn2 h(ms3 ms3Var) {
        switch (this.a) {
            case 0:
                return cn2.a(ms3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

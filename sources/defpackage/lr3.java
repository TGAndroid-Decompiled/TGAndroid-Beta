package defpackage;
public final class lr3 extends y1 {
    public final byte a;
    public final fl0 b;

    public lr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new zm6();
                return;
            default:
                this.b = new zm6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(fl0 fl0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(fl0Var);
        }
    }

    @Override
    public final fl0 e() {
        byte b = this.a;
        fl0 fl0Var = this.b;
        switch (b) {
            case 0:
                return (kr3) fl0Var;
            default:
                return (gtb) fl0Var;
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
    public final im2 h(or3 or3Var) {
        switch (this.a) {
            case 0:
                return im2.a(or3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

package defpackage;
public final class qr3 extends y1 {
    public final byte a;
    public final ll0 b;

    public qr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new pn6();
                return;
            default:
                this.b = new pn6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(ll0 ll0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(ll0Var);
        }
    }

    @Override
    public final ll0 e() {
        byte b = this.a;
        ll0 ll0Var = this.b;
        switch (b) {
            case 0:
                return (pr3) ll0Var;
            default:
                return (bvb) ll0Var;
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
    public final lm2 h(tr3 tr3Var) {
        switch (this.a) {
            case 0:
                return lm2.a(tr3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

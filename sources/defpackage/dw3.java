package defpackage;
public final class dw3 extends x1 {
    public final byte a;
    public final hn0 b;

    public dw3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new iw6();
                return;
            default:
                this.b = new iw6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(hn0 hn0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hn0Var);
        }
    }

    @Override
    public final hn0 e() {
        byte b = this.a;
        hn0 hn0Var = this.b;
        switch (b) {
            case 0:
                return (cw3) hn0Var;
            default:
                return (n6c) hn0Var;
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
    public final fp2 h(gw3 gw3Var) {
        switch (this.a) {
            case 0:
                return fp2.a(gw3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

package defpackage;
public final class tr3 extends y1 {
    public final byte a;
    public final ql0 b;

    public tr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new vo6();
                return;
            default:
                this.b = new vo6();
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
                return (sr3) ql0Var;
            default:
                return (wvb) ql0Var;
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
    public final qm2 h(xr3 xr3Var) {
        switch (this.a) {
            case 0:
                return qm2.a(xr3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

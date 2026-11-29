package defpackage;
public final class qq3 extends y1 {
    public final byte a;
    public final hl0 b;

    public qq3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new yk6();
                return;
            default:
                this.b = new yk6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(hl0 hl0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hl0Var);
        }
    }

    @Override
    public final hl0 e() {
        byte b = this.a;
        hl0 hl0Var = this.b;
        switch (b) {
            case 0:
                return (pq3) hl0Var;
            default:
                return (jqb) hl0Var;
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
    public final xl2 h(tq3 tq3Var) {
        switch (this.a) {
            case 0:
                return xl2.a(tq3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

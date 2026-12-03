package defpackage;
public final class kr3 extends y1 {
    public final byte a;
    public final el0 b;

    public kr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new xm6();
                return;
            default:
                this.b = new xm6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(el0 el0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(el0Var);
        }
    }

    @Override
    public final el0 e() {
        byte b = this.a;
        el0 el0Var = this.b;
        switch (b) {
            case 0:
                return (jr3) el0Var;
            default:
                return (ftb) el0Var;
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
    public final hm2 h(nr3 nr3Var) {
        switch (this.a) {
            case 0:
                return hm2.a(nr3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

package defpackage;
public final class pq3 extends y1 {
    public final byte a;
    public final sk0 b;

    public pq3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new em6();
                return;
            default:
                this.b = new em6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(sk0 sk0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(sk0Var);
        }
    }

    @Override
    public final sk0 e() {
        byte b = this.a;
        sk0 sk0Var = this.b;
        switch (b) {
            case 0:
                return (oq3) sk0Var;
            default:
                return (nsb) sk0Var;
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
    public final tl2 h(tq3 tq3Var) {
        switch (this.a) {
            case 0:
                return tl2.a(tq3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}

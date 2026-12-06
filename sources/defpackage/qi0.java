package defpackage;
public final class qi0 implements Runnable {
    public final byte a;
    public final si0 b;

    public qi0(si0 si0Var, byte b) {
        this.a = b;
        this.b = si0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si0 si0Var = this.b;
        switch (b) {
            case 0:
                si0Var.a(null, false);
                return;
            default:
                si0Var.b(true);
                return;
        }
    }
}

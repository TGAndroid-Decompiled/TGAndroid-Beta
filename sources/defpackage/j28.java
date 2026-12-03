package defpackage;
public final class j28 implements Runnable {
    public final byte a;
    public final l28 b;
    public final dy c;

    public j28(l28 l28Var, dy dyVar, byte b) {
        this.a = b;
        this.b = l28Var;
        this.c = dyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dy dyVar = this.c;
        l28 l28Var = this.b;
        switch (b) {
            case 0:
                l28Var.p(dyVar, true);
                return;
            default:
                l28Var.f.f(new j28(l28Var, dyVar, (byte) 0));
                return;
        }
    }
}

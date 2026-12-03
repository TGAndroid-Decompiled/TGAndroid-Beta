package defpackage;
public final class g18 implements Runnable {
    public final byte a;
    public final b28 b;
    public final yu9 c;

    public g18(b28 b28Var, yu9 yu9Var, byte b) {
        this.a = b;
        this.b = b28Var;
        this.c = yu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yu9 yu9Var = this.c;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.E0(yu9Var, true);
                return;
            default:
                b28Var.D0(yu9Var);
                return;
        }
    }
}

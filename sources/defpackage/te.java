package defpackage;
public final class te implements Runnable {
    public final byte a;
    public final jg7 b;

    public te(jg7 jg7Var, byte b) {
        this.a = b;
        this.b = jg7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jg7 jg7Var = this.b;
        switch (b) {
            case 0:
                jg7Var.A(false);
                return;
            case 1:
                jg7Var.A(false);
                return;
            default:
                jg7Var.A(true);
                return;
        }
    }
}

package defpackage;
public final class ps9 implements Runnable {
    public final byte a;
    public final ss9 b;

    public ps9(ss9 ss9Var, byte b) {
        this.a = b;
        this.b = ss9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ss9 ss9Var = this.b;
        switch (b) {
            case 0:
                if (ss9Var.W != 0) {
                    ss9Var.V = true;
                    return;
                }
                return;
            default:
                ss9Var.c();
                return;
        }
    }
}

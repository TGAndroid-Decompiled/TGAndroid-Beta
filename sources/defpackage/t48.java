package defpackage;
public final class t48 implements Runnable {
    public final byte a;
    public final x48 b;

    public t48(x48 x48Var, byte b) {
        this.a = b;
        this.b = x48Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x48 x48Var = this.b;
        switch (b) {
            case 0:
                x48Var.c = null;
                q79 q79Var = x48Var.a;
                if (q79Var != null) {
                    q79Var.V();
                    return;
                }
                return;
            default:
                x48Var.b();
                return;
        }
    }
}

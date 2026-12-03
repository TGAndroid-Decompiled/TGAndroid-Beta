package defpackage;
public final class kl7 implements Runnable {
    public final byte a;
    public final ml7 b;

    public kl7(ml7 ml7Var, byte b) {
        this.a = b;
        this.b = ml7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ml7 ml7Var = this.b;
        switch (b) {
            case 0:
                ml7Var.z();
                return;
            case 1:
                ml7Var.a();
                return;
            default:
                ml7Var.o(true);
                return;
        }
    }
}

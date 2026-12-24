package defpackage;
public final class hl9 implements Runnable {
    public final byte a;
    public final il9 b;

    public hl9(il9 il9Var, byte b) {
        this.a = b;
        this.b = il9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        il9 il9Var = this.b;
        switch (b) {
            case 0:
                kl9 kl9Var = il9Var.b.d;
                if (kl9Var != null) {
                    kl9Var.postRunnable(kl9Var.x);
                    return;
                }
                return;
            case 1:
                kl9 kl9Var2 = il9Var.b.d;
                if (kl9Var2 != null) {
                    kl9Var2.postRunnable(kl9Var2.x);
                    return;
                }
                return;
            default:
                ml9 ml9Var = il9Var.b;
                kl9 kl9Var3 = ml9Var.d;
                kl9Var3.getClass();
                kl9Var3.postRunnable(new jl9(kl9Var3, (byte) 1));
                ml9Var.d = null;
                return;
        }
    }
}

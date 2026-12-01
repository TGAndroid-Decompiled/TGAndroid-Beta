package defpackage;
public final class df9 implements Runnable {
    public final byte a;
    public final ef9 b;

    public df9(ef9 ef9Var, byte b) {
        this.a = b;
        this.b = ef9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef9 ef9Var = this.b;
        switch (b) {
            case 0:
                gf9 gf9Var = ef9Var.b.d;
                if (gf9Var != null) {
                    gf9Var.postRunnable(gf9Var.x);
                    return;
                }
                return;
            case 1:
                gf9 gf9Var2 = ef9Var.b.d;
                if (gf9Var2 != null) {
                    gf9Var2.postRunnable(gf9Var2.x);
                    return;
                }
                return;
            default:
                if9 if9Var = ef9Var.b;
                gf9 gf9Var3 = if9Var.d;
                gf9Var3.getClass();
                gf9Var3.postRunnable(new ff9(gf9Var3, (byte) 1));
                if9Var.d = null;
                return;
        }
    }
}

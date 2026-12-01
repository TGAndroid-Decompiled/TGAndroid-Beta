package defpackage;
public final class cf9 implements Runnable {
    public final byte a;
    public final if9 b;

    public cf9(if9 if9Var, byte b) {
        this.a = b;
        this.b = if9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        if9 if9Var = this.b;
        switch (b) {
            case 0:
                hf9 hf9Var = if9Var.a;
                if (hf9Var != null) {
                    hf9Var.i();
                    return;
                }
                return;
            case 1:
                if9Var.c.a(if9Var.r);
                gf9 gf9Var = if9Var.d;
                gf9Var.getClass();
                gf9Var.postRunnable(new ff9(gf9Var, (byte) 1));
                if9Var.d = null;
                return;
            default:
                if9Var.c.q(if9Var.y);
                return;
        }
    }
}

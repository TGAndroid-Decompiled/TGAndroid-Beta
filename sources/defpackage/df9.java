package defpackage;
public final class df9 implements Runnable {
    public final byte a;
    public final jf9 b;

    public df9(jf9 jf9Var, byte b) {
        this.a = b;
        this.b = jf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jf9 jf9Var = this.b;
        switch (b) {
            case 0:
                if9 if9Var = jf9Var.a;
                if (if9Var != null) {
                    if9Var.i();
                    return;
                }
                return;
            case 1:
                jf9Var.c.a(jf9Var.r);
                hf9 hf9Var = jf9Var.d;
                hf9Var.getClass();
                hf9Var.postRunnable(new gf9(hf9Var, (byte) 1));
                jf9Var.d = null;
                return;
            default:
                jf9Var.c.q(jf9Var.y);
                return;
        }
    }
}

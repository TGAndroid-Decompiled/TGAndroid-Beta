package defpackage;
public final class ef9 implements Runnable {
    public final byte a;
    public final ff9 b;

    public ef9(ff9 ff9Var, byte b) {
        this.a = b;
        this.b = ff9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ff9 ff9Var = this.b;
        switch (b) {
            case 0:
                hf9 hf9Var = ff9Var.b.d;
                if (hf9Var != null) {
                    hf9Var.postRunnable(hf9Var.x);
                    return;
                }
                return;
            case 1:
                hf9 hf9Var2 = ff9Var.b.d;
                if (hf9Var2 != null) {
                    hf9Var2.postRunnable(hf9Var2.x);
                    return;
                }
                return;
            default:
                jf9 jf9Var = ff9Var.b;
                hf9 hf9Var3 = jf9Var.d;
                hf9Var3.getClass();
                hf9Var3.postRunnable(new gf9(hf9Var3, (byte) 1));
                jf9Var.d = null;
                return;
        }
    }
}

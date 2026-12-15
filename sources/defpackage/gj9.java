package defpackage;
public final class gj9 implements Runnable {
    public final byte a;
    public final hj9 b;

    public gj9(hj9 hj9Var, byte b) {
        this.a = b;
        this.b = hj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hj9 hj9Var = this.b;
        switch (b) {
            case 0:
                jj9 jj9Var = hj9Var.b.d;
                if (jj9Var != null) {
                    jj9Var.postRunnable(jj9Var.x);
                    return;
                }
                return;
            case 1:
                jj9 jj9Var2 = hj9Var.b.d;
                if (jj9Var2 != null) {
                    jj9Var2.postRunnable(jj9Var2.x);
                    return;
                }
                return;
            default:
                lj9 lj9Var = hj9Var.b;
                jj9 jj9Var3 = lj9Var.d;
                jj9Var3.getClass();
                jj9Var3.postRunnable(new ij9(jj9Var3, (byte) 1));
                lj9Var.d = null;
                return;
        }
    }
}

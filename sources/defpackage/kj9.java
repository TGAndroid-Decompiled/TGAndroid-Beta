package defpackage;
public final class kj9 implements Runnable {
    public final byte a;
    public final lj9 b;

    public kj9(lj9 lj9Var, byte b) {
        this.a = b;
        this.b = lj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj9 lj9Var = this.b;
        switch (b) {
            case 0:
                nj9 nj9Var = lj9Var.b.d;
                if (nj9Var != null) {
                    nj9Var.postRunnable(nj9Var.x);
                    return;
                }
                return;
            case 1:
                nj9 nj9Var2 = lj9Var.b.d;
                if (nj9Var2 != null) {
                    nj9Var2.postRunnable(nj9Var2.x);
                    return;
                }
                return;
            default:
                pj9 pj9Var = lj9Var.b;
                nj9 nj9Var3 = pj9Var.d;
                nj9Var3.getClass();
                nj9Var3.postRunnable(new mj9(nj9Var3, (byte) 1));
                pj9Var.d = null;
                return;
        }
    }
}

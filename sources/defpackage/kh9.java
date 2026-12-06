package defpackage;
public final class kh9 implements Runnable {
    public final byte a;
    public final lh9 b;

    public kh9(lh9 lh9Var, byte b) {
        this.a = b;
        this.b = lh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lh9 lh9Var = this.b;
        switch (b) {
            case 0:
                nh9 nh9Var = lh9Var.b.d;
                if (nh9Var != null) {
                    nh9Var.postRunnable(nh9Var.x);
                    return;
                }
                return;
            case 1:
                nh9 nh9Var2 = lh9Var.b.d;
                if (nh9Var2 != null) {
                    nh9Var2.postRunnable(nh9Var2.x);
                    return;
                }
                return;
            default:
                ph9 ph9Var = lh9Var.b;
                nh9 nh9Var3 = ph9Var.d;
                nh9Var3.getClass();
                nh9Var3.postRunnable(new mh9(nh9Var3, (byte) 1));
                ph9Var.d = null;
                return;
        }
    }
}

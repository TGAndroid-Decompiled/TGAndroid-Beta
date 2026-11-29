package defpackage;
public final class bd9 implements Runnable {
    public final byte a;
    public final hd9 b;

    public bd9(hd9 hd9Var, byte b) {
        this.a = b;
        this.b = hd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd9 hd9Var = this.b;
        switch (b) {
            case 0:
                gd9 gd9Var = hd9Var.a;
                if (gd9Var != null) {
                    gd9Var.r();
                    return;
                }
                return;
            case 1:
                hd9Var.c.a(hd9Var.r);
                fd9 fd9Var = hd9Var.d;
                fd9Var.getClass();
                fd9Var.postRunnable(new ed9(fd9Var, (byte) 1));
                hd9Var.d = null;
                return;
            default:
                hd9Var.c.q(hd9Var.y);
                return;
        }
    }
}

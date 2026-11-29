package defpackage;
public final class cd9 implements Runnable {
    public final byte a;
    public final dd9 b;

    public cd9(dd9 dd9Var, byte b) {
        this.a = b;
        this.b = dd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dd9 dd9Var = this.b;
        switch (b) {
            case 0:
                fd9 fd9Var = dd9Var.b.d;
                if (fd9Var != null) {
                    fd9Var.postRunnable(fd9Var.x);
                    return;
                }
                return;
            case 1:
                fd9 fd9Var2 = dd9Var.b.d;
                if (fd9Var2 != null) {
                    fd9Var2.postRunnable(fd9Var2.x);
                    return;
                }
                return;
            default:
                hd9 hd9Var = dd9Var.b;
                fd9 fd9Var3 = hd9Var.d;
                fd9Var3.getClass();
                fd9Var3.postRunnable(new ed9(fd9Var3, (byte) 1));
                hd9Var.d = null;
                return;
        }
    }
}

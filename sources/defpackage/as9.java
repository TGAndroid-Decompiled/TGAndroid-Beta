package defpackage;
public final class as9 implements Runnable {
    public final byte a;
    public final bs9 b;

    public as9(bs9 bs9Var, byte b) {
        this.a = b;
        this.b = bs9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bs9 bs9Var = this.b;
        switch (b) {
            case 0:
                ds9 ds9Var = bs9Var.b.d;
                if (ds9Var != null) {
                    ds9Var.postRunnable(ds9Var.x);
                    return;
                }
                return;
            case 1:
                ds9 ds9Var2 = bs9Var.b.d;
                if (ds9Var2 != null) {
                    ds9Var2.postRunnable(ds9Var2.x);
                    return;
                }
                return;
            default:
                fs9 fs9Var = bs9Var.b;
                ds9 ds9Var3 = fs9Var.d;
                ds9Var3.getClass();
                ds9Var3.postRunnable(new cs9(ds9Var3, (byte) 1));
                fs9Var.d = null;
                return;
        }
    }
}

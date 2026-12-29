package defpackage;
public final class hk9 implements Runnable {
    public final byte a;
    public final ik9 b;

    public hk9(ik9 ik9Var, byte b) {
        this.a = b;
        this.b = ik9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ik9 ik9Var = this.b;
        switch (b) {
            case 0:
                kk9 kk9Var = ik9Var.b.d;
                if (kk9Var != null) {
                    kk9Var.postRunnable(kk9Var.x);
                    return;
                }
                return;
            case 1:
                kk9 kk9Var2 = ik9Var.b.d;
                if (kk9Var2 != null) {
                    kk9Var2.postRunnable(kk9Var2.x);
                    return;
                }
                return;
            default:
                mk9 mk9Var = ik9Var.b;
                kk9 kk9Var3 = mk9Var.d;
                kk9Var3.getClass();
                kk9Var3.postRunnable(new jk9(kk9Var3, (byte) 1));
                mk9Var.d = null;
                return;
        }
    }
}

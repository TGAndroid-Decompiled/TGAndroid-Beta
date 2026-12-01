package defpackage;
public final class af9 implements Runnable {
    public final byte a;
    public final bf9 b;

    public af9(bf9 bf9Var, byte b) {
        this.a = b;
        this.b = bf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bf9 bf9Var = this.b;
        switch (b) {
            case 0:
                df9 df9Var = bf9Var.b.d;
                if (df9Var != null) {
                    df9Var.postRunnable(df9Var.x);
                    return;
                }
                return;
            case 1:
                df9 df9Var2 = bf9Var.b.d;
                if (df9Var2 != null) {
                    df9Var2.postRunnable(df9Var2.x);
                    return;
                }
                return;
            default:
                ff9 ff9Var = bf9Var.b;
                df9 df9Var3 = ff9Var.d;
                df9Var3.getClass();
                df9Var3.postRunnable(new cf9(df9Var3, (byte) 1));
                ff9Var.d = null;
                return;
        }
    }
}

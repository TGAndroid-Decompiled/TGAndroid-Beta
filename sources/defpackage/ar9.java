package defpackage;
public final class ar9 implements Runnable {
    public final byte a;
    public final br9 b;

    public ar9(br9 br9Var, byte b) {
        this.a = b;
        this.b = br9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        br9 br9Var = this.b;
        switch (b) {
            case 0:
                dr9 dr9Var = br9Var.b.d;
                if (dr9Var != null) {
                    dr9Var.postRunnable(dr9Var.x);
                    return;
                }
                return;
            case 1:
                dr9 dr9Var2 = br9Var.b.d;
                if (dr9Var2 != null) {
                    dr9Var2.postRunnable(dr9Var2.x);
                    return;
                }
                return;
            default:
                fr9 fr9Var = br9Var.b;
                dr9 dr9Var3 = fr9Var.d;
                dr9Var3.getClass();
                dr9Var3.postRunnable(new cr9(dr9Var3, (byte) 1));
                fr9Var.d = null;
                return;
        }
    }
}

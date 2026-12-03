package defpackage;
public final class uf9 implements Runnable {
    public final byte a;
    public final vf9 b;

    public uf9(vf9 vf9Var, byte b) {
        this.a = b;
        this.b = vf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vf9 vf9Var = this.b;
        switch (b) {
            case 0:
                xf9 xf9Var = vf9Var.b.d;
                if (xf9Var != null) {
                    xf9Var.postRunnable(xf9Var.x);
                    return;
                }
                return;
            case 1:
                xf9 xf9Var2 = vf9Var.b.d;
                if (xf9Var2 != null) {
                    xf9Var2.postRunnable(xf9Var2.x);
                    return;
                }
                return;
            default:
                zf9 zf9Var = vf9Var.b;
                xf9 xf9Var3 = zf9Var.d;
                xf9Var3.getClass();
                xf9Var3.postRunnable(new wf9(xf9Var3, (byte) 1));
                zf9Var.d = null;
                return;
        }
    }
}

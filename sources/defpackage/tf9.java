package defpackage;
public final class tf9 implements Runnable {
    public final byte a;
    public final uf9 b;

    public tf9(uf9 uf9Var, byte b) {
        this.a = b;
        this.b = uf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uf9 uf9Var = this.b;
        switch (b) {
            case 0:
                wf9 wf9Var = uf9Var.b.d;
                if (wf9Var != null) {
                    wf9Var.postRunnable(wf9Var.x);
                    return;
                }
                return;
            case 1:
                wf9 wf9Var2 = uf9Var.b.d;
                if (wf9Var2 != null) {
                    wf9Var2.postRunnable(wf9Var2.x);
                    return;
                }
                return;
            default:
                yf9 yf9Var = uf9Var.b;
                wf9 wf9Var3 = yf9Var.d;
                wf9Var3.getClass();
                wf9Var3.postRunnable(new vf9(wf9Var3, (byte) 1));
                yf9Var.d = null;
                return;
        }
    }
}

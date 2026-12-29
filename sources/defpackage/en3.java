package defpackage;
public final class en3 implements Runnable {
    public final byte a;
    public final ln3 b;

    public en3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                for (zm3 zm3Var : ln3Var.V.i0) {
                    ((xb6) zm3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                ln3Var.K();
                return;
        }
    }
}

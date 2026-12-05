package defpackage;
public final class vl3 implements Runnable {
    public final byte a;
    public final cm3 b;

    public vl3(cm3 cm3Var, byte b) {
        this.a = b;
        this.b = cm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cm3 cm3Var = this.b;
        switch (b) {
            case 0:
                for (ql3 ql3Var : cm3Var.S.f0) {
                    ((g96) ql3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                cm3Var.K();
                return;
        }
    }
}

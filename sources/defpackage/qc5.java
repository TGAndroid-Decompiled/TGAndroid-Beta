package defpackage;
public final class qc5 implements Runnable {
    public final byte a;
    public final rc5 b;

    public qc5(rc5 rc5Var, byte b) {
        this.a = b;
        this.b = rc5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rc5 rc5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = rc5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                pl.f3(new qc5(rc5Var, (byte) 2), 16L);
                return;
            case 1:
                tb tbVar2 = rc5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                rc5Var.b();
                return;
        }
    }
}

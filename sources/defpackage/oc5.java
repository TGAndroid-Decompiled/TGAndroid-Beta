package defpackage;
public final class oc5 implements Runnable {
    public final byte a;
    public final pc5 b;

    public oc5(pc5 pc5Var, byte b) {
        this.a = b;
        this.b = pc5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pc5 pc5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = pc5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                ol.e3(new oc5(pc5Var, (byte) 2), 16L);
                return;
            case 1:
                tb tbVar2 = pc5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                pc5Var.b();
                return;
        }
    }
}

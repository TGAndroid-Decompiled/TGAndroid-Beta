package defpackage;
public final class dk5 implements Runnable {
    public final byte a;
    public final ek5 b;

    public dk5(ek5 ek5Var, byte b) {
        this.a = b;
        this.b = ek5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ek5 ek5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ek5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                cm.g3(new dk5(ek5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = ek5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                ek5Var.b();
                return;
        }
    }
}

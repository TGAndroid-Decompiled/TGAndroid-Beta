package defpackage;
public final class gl5 implements Runnable {
    public final byte a;
    public final hl5 b;

    public gl5(hl5 hl5Var, byte b) {
        this.a = b;
        this.b = hl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hl5 hl5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = hl5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                cn.h3(new gl5(hl5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = hl5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                hl5Var.b();
                return;
        }
    }
}

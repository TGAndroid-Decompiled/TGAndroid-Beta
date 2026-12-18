package defpackage;
public final class a75 implements Runnable {
    public final byte a;
    public final u75 b;
    public final yvc c;

    public a75(u75 u75Var, yvc yvcVar, byte b) {
        this.a = b;
        this.b = u75Var;
        this.c = yvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.c;
        u75 u75Var = this.b;
        switch (b) {
            case 0:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                }
                u75Var.dismiss();
                return;
            case 1:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                }
                u75Var.dismiss();
                return;
            default:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                }
                u75Var.dismiss();
                return;
        }
    }
}

package defpackage;
public final class qva implements Runnable {
    public final byte a;
    public final sya b;
    public final zx4 c;

    public qva(sya syaVar, zx4 zx4Var, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = zx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zx4 zx4Var = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                if (zx4Var != null) {
                    zx4Var.dismiss();
                    syaVar.O0 = true;
                }
                syaVar.dismiss();
                return;
            default:
                if (zx4Var != null) {
                    zx4Var.dismiss();
                    syaVar.O0 = true;
                }
                syaVar.dismiss();
                return;
        }
    }
}

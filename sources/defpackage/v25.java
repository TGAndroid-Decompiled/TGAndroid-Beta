package defpackage;
public final class v25 implements Runnable {
    public final byte a;
    public final p35 b;
    public final xmc c;

    public v25(p35 p35Var, xmc xmcVar, byte b) {
        this.a = b;
        this.b = p35Var;
        this.c = xmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xmc xmcVar = this.c;
        p35 p35Var = this.b;
        switch (b) {
            case 0:
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                }
                p35Var.dismiss();
                return;
            case 1:
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                }
                p35Var.dismiss();
                return;
            default:
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                }
                p35Var.dismiss();
                return;
        }
    }
}

package defpackage;
public final class g85 implements Runnable {
    public final byte a;
    public final b95 b;
    public final cxc c;

    public g85(b95 b95Var, cxc cxcVar, byte b) {
        this.a = b;
        this.b = b95Var;
        this.c = cxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cxc cxcVar = this.c;
        b95 b95Var = this.b;
        switch (b) {
            case 0:
                if (cxcVar != null) {
                    cxcVar.a(Boolean.FALSE);
                }
                b95Var.dismiss();
                return;
            case 1:
                if (cxcVar != null) {
                    cxcVar.a(Boolean.FALSE);
                }
                b95Var.dismiss();
                return;
            default:
                if (cxcVar != null) {
                    cxcVar.a(Boolean.FALSE);
                }
                b95Var.dismiss();
                return;
        }
    }
}

package defpackage;
public final class g35 implements Runnable {
    public final byte a;
    public final a45 b;
    public final cqc c;

    public g35(a45 a45Var, cqc cqcVar, byte b) {
        this.a = b;
        this.b = a45Var;
        this.c = cqcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cqc cqcVar = this.c;
        a45 a45Var = this.b;
        switch (b) {
            case 0:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                }
                a45Var.dismiss();
                return;
            case 1:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                }
                a45Var.dismiss();
                return;
            default:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                }
                a45Var.dismiss();
                return;
        }
    }
}

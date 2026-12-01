package defpackage;
public final class sz4 implements Runnable {
    public final byte a;
    public final m05 b;
    public final phc c;

    public sz4(m05 m05Var, phc phcVar, byte b) {
        this.a = b;
        this.b = m05Var;
        this.c = phcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        phc phcVar = this.c;
        m05 m05Var = this.b;
        switch (b) {
            case 0:
                if (phcVar != null) {
                    phcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                return;
            case 1:
                if (phcVar != null) {
                    phcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                return;
            default:
                if (phcVar != null) {
                    phcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                return;
        }
    }
}

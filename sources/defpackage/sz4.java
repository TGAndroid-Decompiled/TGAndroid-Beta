package defpackage;
public final class sz4 implements Runnable {
    public final byte a;
    public final m05 b;
    public final vhc c;

    public sz4(m05 m05Var, vhc vhcVar, byte b) {
        this.a = b;
        this.b = m05Var;
        this.c = vhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.c;
        m05 m05Var = this.b;
        switch (b) {
            case 0:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                return;
            case 1:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                return;
            default:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                return;
        }
    }
}

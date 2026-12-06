package defpackage;
public final class lza implements Runnable {
    public final byte a;
    public final m2b b;
    public final f05 c;

    public lza(m2b m2bVar, f05 f05Var, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = f05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f05 f05Var = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                if (f05Var != null) {
                    f05Var.dismiss();
                    m2bVar.M0 = true;
                }
                m2bVar.dismiss();
                return;
            default:
                if (f05Var != null) {
                    f05Var.dismiss();
                    m2bVar.M0 = true;
                }
                m2bVar.dismiss();
                return;
        }
    }
}

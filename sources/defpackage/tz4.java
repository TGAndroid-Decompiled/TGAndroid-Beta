package defpackage;
public final class tz4 implements Runnable {
    public final byte a;
    public final n05 b;
    public final shc c;

    public tz4(n05 n05Var, shc shcVar, byte b) {
        this.a = b;
        this.b = n05Var;
        this.c = shcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        shc shcVar = this.c;
        n05 n05Var = this.b;
        switch (b) {
            case 0:
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                }
                n05Var.dismiss();
                return;
            case 1:
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                }
                n05Var.dismiss();
                return;
            default:
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                }
                n05Var.dismiss();
                return;
        }
    }
}

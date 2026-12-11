package defpackage;
public final class g25 implements Runnable {
    public final byte a;
    public final a35 b;
    public final xkc c;

    public g25(a35 a35Var, xkc xkcVar, byte b) {
        this.a = b;
        this.b = a35Var;
        this.c = xkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xkc xkcVar = this.c;
        a35 a35Var = this.b;
        switch (b) {
            case 0:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                return;
            case 1:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                return;
            default:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                return;
        }
    }
}

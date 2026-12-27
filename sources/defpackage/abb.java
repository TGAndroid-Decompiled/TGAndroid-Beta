package defpackage;
public final class abb implements Runnable {
    public final byte a;
    public final geb b;
    public final g75 c;

    public abb(geb gebVar, g75 g75Var, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = g75Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g75 g75Var = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                if (g75Var != null) {
                    g75Var.dismiss();
                    gebVar.P0 = true;
                }
                gebVar.dismiss();
                return;
            default:
                if (g75Var != null) {
                    g75Var.dismiss();
                    gebVar.P0 = true;
                }
                gebVar.dismiss();
                return;
        }
    }
}

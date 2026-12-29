package defpackage;
public final class v1b implements Runnable {
    public final byte a;
    public final v4b b;
    public final g35 c;

    public v1b(v4b v4bVar, g35 g35Var, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = g35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g35 g35Var = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (g35Var != null) {
                    g35Var.dismiss();
                    v4bVar.P0 = true;
                }
                v4bVar.dismiss();
                return;
            default:
                if (g35Var != null) {
                    g35Var.dismiss();
                    v4bVar.P0 = true;
                }
                v4bVar.dismiss();
                return;
        }
    }
}

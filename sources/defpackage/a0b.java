package defpackage;
public final class a0b implements Runnable {
    public final byte a;
    public final d3b b;
    public final j15 c;

    public a0b(d3b d3bVar, j15 j15Var, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = j15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j15 j15Var = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                if (j15Var != null) {
                    j15Var.dismiss();
                    d3bVar.M0 = true;
                }
                d3bVar.dismiss();
                return;
            default:
                if (j15Var != null) {
                    j15Var.dismiss();
                    d3bVar.M0 = true;
                }
                d3bVar.dismiss();
                return;
        }
    }
}

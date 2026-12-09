package defpackage;
public final class h0b implements Runnable {
    public final byte a;
    public final h3b b;
    public final j15 c;

    public h0b(h3b h3bVar, j15 j15Var, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = j15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j15 j15Var = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                if (j15Var != null) {
                    j15Var.dismiss();
                    h3bVar.M0 = true;
                }
                h3bVar.dismiss();
                return;
            default:
                if (j15Var != null) {
                    j15Var.dismiss();
                    h3bVar.M0 = true;
                }
                h3bVar.dismiss();
                return;
        }
    }
}

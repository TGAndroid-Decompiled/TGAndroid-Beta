package defpackage;
public final class kab implements Runnable {
    public final byte a;
    public final ndb b;
    public final j75 c;

    public kab(ndb ndbVar, j75 j75Var, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = j75Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j75 j75Var = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                if (j75Var != null) {
                    j75Var.dismiss();
                    ndbVar.P0 = true;
                }
                ndbVar.dismiss();
                return;
            default:
                if (j75Var != null) {
                    j75Var.dismiss();
                    ndbVar.P0 = true;
                }
                ndbVar.dismiss();
                return;
        }
    }
}

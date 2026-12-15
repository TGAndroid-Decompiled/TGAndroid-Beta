package defpackage;
public final class r1b implements Runnable {
    public final byte a;
    public final v4b b;
    public final d25 c;

    public r1b(v4b v4bVar, d25 d25Var, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = d25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d25 d25Var = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (d25Var != null) {
                    d25Var.dismiss();
                    v4bVar.M0 = true;
                }
                v4bVar.dismiss();
                return;
            default:
                if (d25Var != null) {
                    d25Var.dismiss();
                    v4bVar.M0 = true;
                }
                v4bVar.dismiss();
                return;
        }
    }
}

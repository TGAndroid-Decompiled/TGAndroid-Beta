package defpackage;
public final class cza implements Runnable {
    public final byte a;
    public final d2b b;
    public final zz4 c;

    public cza(d2b d2bVar, zz4 zz4Var, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = zz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zz4 zz4Var = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                if (zz4Var != null) {
                    zz4Var.dismiss();
                    d2bVar.M0 = true;
                }
                d2bVar.dismiss();
                return;
            default:
                if (zz4Var != null) {
                    zz4Var.dismiss();
                    d2bVar.M0 = true;
                }
                d2bVar.dismiss();
                return;
        }
    }
}

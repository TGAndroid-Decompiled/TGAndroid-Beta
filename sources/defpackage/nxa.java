package defpackage;
public final class nxa implements Runnable {
    public final byte a;
    public final p0b b;
    public final pz4 c;

    public nxa(p0b p0bVar, pz4 pz4Var, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = pz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pz4 pz4Var = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                if (pz4Var != null) {
                    pz4Var.dismiss();
                    p0bVar.M0 = true;
                }
                p0bVar.dismiss();
                return;
            default:
                if (pz4Var != null) {
                    pz4Var.dismiss();
                    p0bVar.M0 = true;
                }
                p0bVar.dismiss();
                return;
        }
    }
}

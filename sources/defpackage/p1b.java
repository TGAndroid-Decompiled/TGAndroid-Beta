package defpackage;
public final class p1b implements Runnable {
    public final byte a;
    public final t4b b;
    public final b25 c;

    public p1b(t4b t4bVar, b25 b25Var, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = b25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b25 b25Var = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                if (b25Var != null) {
                    b25Var.dismiss();
                    t4bVar.M0 = true;
                }
                t4bVar.dismiss();
                return;
            default:
                if (b25Var != null) {
                    b25Var.dismiss();
                    t4bVar.M0 = true;
                }
                t4bVar.dismiss();
                return;
        }
    }
}

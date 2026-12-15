package defpackage;
public final class o1b implements Runnable {
    public final byte a;
    public final s4b b;
    public final a25 c;

    public o1b(s4b s4bVar, a25 a25Var, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = a25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a25 a25Var = this.c;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                if (a25Var != null) {
                    a25Var.dismiss();
                    s4bVar.M0 = true;
                }
                s4bVar.dismiss();
                return;
            default:
                if (a25Var != null) {
                    a25Var.dismiss();
                    s4bVar.M0 = true;
                }
                s4bVar.dismiss();
                return;
        }
    }
}

package defpackage;
public final class bu1 implements Runnable {
    public final byte a;
    public final iu1 b;
    public final iqb c;

    public bu1(iu1 iu1Var, iqb iqbVar, byte b) {
        this.a = b;
        this.b = iu1Var;
        this.c = iqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.c;
        iu1 iu1Var = this.b;
        switch (b) {
            case 0:
                j41.b0(iu1Var.a).Q(2131623990, 36, rf6.a0(null, null, 2131742145, iqbVar.title)).k(true);
                return;
            case 1:
                iu1Var.j(iqbVar);
                return;
            case 2:
                iu1Var.a(iqbVar);
                return;
            default:
                iu1Var.a.La(iqbVar);
                return;
        }
    }
}

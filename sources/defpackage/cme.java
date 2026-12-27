package defpackage;
public final class cme implements Runnable {
    public final byte a;
    public final l8b b;
    public final qe3 c;

    public cme(l8b l8bVar, qe3 qe3Var, byte b) {
        this.a = b;
        this.b = l8bVar;
        this.c = qe3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                l8b l8bVar = this.b;
                qe3 qe3Var = this.c;
                String str = ghe.a;
                ff3 ff3Var = ((nd4) ((dme) l8bVar.c)).a.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1015, new bf3(U, qe3Var, (byte) 28));
                return;
            default:
                l8b l8bVar2 = this.b;
                qe3 qe3Var2 = this.c;
                synchronized (qe3Var2) {
                }
                String str2 = ghe.a;
                td4 td4Var = ((nd4) ((dme) l8bVar2.c)).a;
                ff3 ff3Var2 = td4Var.s;
                nl R = ff3Var2.R((xc7) ff3Var2.d.e);
                ff3Var2.V(R, 1020, new oq2(R, qe3Var2, (byte) 18));
                td4Var.S = null;
                return;
        }
    }
}

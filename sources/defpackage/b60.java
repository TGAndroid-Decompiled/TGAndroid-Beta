package defpackage;
public final class b60 implements Runnable {
    public final byte a;
    public final sa7 b;
    public final qe3 c;

    public b60(sa7 sa7Var, qe3 qe3Var, byte b) {
        this.a = b;
        this.b = sa7Var;
        this.c = qe3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sa7 sa7Var = this.b;
                qe3 qe3Var = this.c;
                synchronized (qe3Var) {
                }
                String str = ghe.a;
                ff3 ff3Var = ((nd4) ((f60) sa7Var.c)).a.s;
                nl R = ff3Var.R((xc7) ff3Var.d.e);
                ff3Var.V(R, 1013, new bf3(R, qe3Var, (byte) 19));
                return;
            default:
                sa7 sa7Var2 = this.b;
                qe3 qe3Var2 = this.c;
                String str2 = ghe.a;
                ff3 ff3Var2 = ((nd4) ((f60) sa7Var2.c)).a.s;
                nl U = ff3Var2.U();
                ff3Var2.V(U, 1007, new bf3(U, qe3Var2, (byte) 14));
                return;
        }
    }
}

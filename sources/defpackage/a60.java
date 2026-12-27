package defpackage;
public final class a60 implements Runnable {
    public final byte a;
    public final sa7 b;
    public final Exception c;

    public a60(sa7 sa7Var, Exception exc, byte b) {
        this.a = b;
        this.b = sa7Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                String str = ghe.a;
                ff3 ff3Var = ((nd4) ((f60) sa7Var.c)).a.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1029, new bf3(U, exc, (byte) 9));
                return;
            default:
                String str2 = ghe.a;
                ff3 ff3Var2 = ((nd4) ((f60) sa7Var.c)).a.s;
                nl U2 = ff3Var2.U();
                ff3Var2.V(U2, 1014, new ef3(U2, exc, (byte) 1));
                return;
        }
    }
}

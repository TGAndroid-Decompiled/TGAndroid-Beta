package defpackage;
public final class d60 implements Runnable {
    public final byte a;
    public final sa7 b;
    public final yhg c;

    public d60(sa7 sa7Var, yhg yhgVar, byte b) {
        this.a = b;
        this.b = sa7Var;
        this.c = yhgVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yhg yhgVar = this.c;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                String str = ghe.a;
                ff3 ff3Var = ((nd4) ((f60) sa7Var.c)).a.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1032, new ef3(U, yhgVar, (byte) 11));
                return;
            default:
                String str2 = ghe.a;
                ff3 ff3Var2 = ((nd4) ((f60) sa7Var.c)).a.s;
                nl U2 = ff3Var2.U();
                ff3Var2.V(U2, 1031, new bf3(U2, yhgVar, (byte) 24));
                return;
        }
    }
}

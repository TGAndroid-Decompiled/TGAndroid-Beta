package defpackage;
public final class g40 implements Runnable {
    public final byte a;
    public final aj2 b;
    public final Exception c;

    public g40(aj2 aj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                String str = gic.a;
                dc3 dc3Var = ((o84) ((l40) aj2Var.c)).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1029, new zb3(U, exc, (byte) 5));
                return;
            default:
                String str2 = gic.a;
                dc3 dc3Var2 = ((o84) ((l40) aj2Var.c)).a.s;
                bk U2 = dc3Var2.U();
                dc3Var2.V(U2, 1014, new zb3(U2, exc, (byte) 27));
                return;
        }
    }
}

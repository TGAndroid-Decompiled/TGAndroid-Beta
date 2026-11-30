package defpackage;
public final class j30 implements Runnable {
    public final byte a;
    public final th2 b;
    public final Exception c;

    public j30(th2 th2Var, Exception exc, byte b) {
        this.a = b;
        this.b = th2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        th2 th2Var = this.b;
        switch (b) {
            case 0:
                String str = xec.a;
                na3 na3Var = ((w64) ((o30) th2Var.c)).a.s;
                tj U = na3Var.U();
                na3Var.V(U, 1029, new ja3(U, exc, (byte) 3));
                return;
            default:
                String str2 = xec.a;
                na3 na3Var2 = ((w64) ((o30) th2Var.c)).a.s;
                tj U2 = na3Var2.U();
                na3Var2.V(U2, 1014, new ja3(U2, exc, (byte) 25));
                return;
        }
    }
}

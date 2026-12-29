package defpackage;
public final class l50 implements Runnable {
    public final byte a;
    public final c57 b;
    public final Exception c;

    public l50(c57 c57Var, Exception exc, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                String str = lbf.a;
                jc3 jc3Var = ((z94) ((q50) c57Var.c)).a.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1029, new fc3(U, exc, (byte) 9));
                return;
            default:
                String str2 = lbf.a;
                jc3 jc3Var2 = ((z94) ((q50) c57Var.c)).a.s;
                al U2 = jc3Var2.U();
                jc3Var2.V(U2, 1014, new ic3(U2, exc, (byte) 1));
                return;
        }
    }
}

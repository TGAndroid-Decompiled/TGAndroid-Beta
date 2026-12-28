package defpackage;
public final class l50 implements Runnable {
    public final byte a;
    public final v37 b;
    public final Exception c;

    public l50(v37 v37Var, Exception exc, byte b) {
        this.a = b;
        this.b = v37Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        v37 v37Var = this.b;
        switch (b) {
            case 0:
                String str = t7f.a;
                ic3 ic3Var = ((y94) ((q50) v37Var.c)).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1029, new ec3(U, exc, (byte) 9));
                return;
            default:
                String str2 = t7f.a;
                ic3 ic3Var2 = ((y94) ((q50) v37Var.c)).a.s;
                al U2 = ic3Var2.U();
                ic3Var2.V(U2, 1014, new hc3(U2, exc, (byte) 1));
                return;
        }
    }
}

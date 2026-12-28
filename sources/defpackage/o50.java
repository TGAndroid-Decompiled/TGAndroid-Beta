package defpackage;
public final class o50 implements Runnable {
    public final byte a;
    public final v37 b;
    public final g8h c;

    public o50(v37 v37Var, g8h g8hVar, byte b) {
        this.a = b;
        this.b = v37Var;
        this.c = g8hVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g8h g8hVar = this.c;
        v37 v37Var = this.b;
        switch (b) {
            case 0:
                String str = t7f.a;
                ic3 ic3Var = ((y94) ((q50) v37Var.c)).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1032, new hc3(U, g8hVar, (byte) 11));
                return;
            default:
                String str2 = t7f.a;
                ic3 ic3Var2 = ((y94) ((q50) v37Var.c)).a.s;
                al U2 = ic3Var2.U();
                ic3Var2.V(U2, 1031, new ec3(U2, g8hVar, (byte) 24));
                return;
        }
    }
}

package defpackage;
public final class m40 implements Runnable {
    public final byte a;
    public final nz6 b;
    public final jh5 c;

    public m40(nz6 nz6Var, jh5 jh5Var, byte b) {
        this.a = b;
        this.b = nz6Var;
        this.c = jh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jh5 jh5Var = this.c;
        nz6 nz6Var = this.b;
        switch (b) {
            case 0:
                String str = ifc.a;
                mb3 mb3Var = ((q74) ((o40) nz6Var.c)).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1032, new lb3(U, jh5Var, (byte) 7));
                return;
            default:
                String str2 = ifc.a;
                mb3 mb3Var2 = ((q74) ((o40) nz6Var.c)).a.s;
                uk U2 = mb3Var2.U();
                mb3Var2.V(U2, 1031, new ib3(U2, jh5Var, (byte) 20));
                return;
        }
    }
}

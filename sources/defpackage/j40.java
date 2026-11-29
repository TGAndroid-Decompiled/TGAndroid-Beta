package defpackage;
public final class j40 implements Runnable {
    public final byte a;
    public final nz6 b;
    public final Exception c;

    public j40(nz6 nz6Var, Exception exc, byte b) {
        this.a = b;
        this.b = nz6Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        nz6 nz6Var = this.b;
        switch (b) {
            case 0:
                String str = ifc.a;
                mb3 mb3Var = ((q74) ((o40) nz6Var.c)).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1029, new ib3(U, exc, (byte) 5));
                return;
            default:
                String str2 = ifc.a;
                mb3 mb3Var2 = ((q74) ((o40) nz6Var.c)).a.s;
                uk U2 = mb3Var2.U();
                mb3Var2.V(U2, 1014, new ib3(U2, exc, (byte) 27));
                return;
        }
    }
}

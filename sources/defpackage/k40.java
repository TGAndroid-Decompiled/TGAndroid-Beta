package defpackage;
public final class k40 implements Runnable {
    public final byte a;
    public final nz6 b;
    public final xa3 c;

    public k40(nz6 nz6Var, xa3 xa3Var, byte b) {
        this.a = b;
        this.b = nz6Var;
        this.c = xa3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nz6 nz6Var = this.b;
                xa3 xa3Var = this.c;
                synchronized (xa3Var) {
                }
                String str = ifc.a;
                mb3 mb3Var = ((q74) ((o40) nz6Var.c)).a.s;
                uk R = mb3Var.R((s17) mb3Var.d.e);
                mb3Var.V(R, 1013, new ib3(R, xa3Var, (byte) 15));
                return;
            default:
                nz6 nz6Var2 = this.b;
                xa3 xa3Var2 = this.c;
                String str2 = ifc.a;
                mb3 mb3Var2 = ((q74) ((o40) nz6Var2.c)).a.s;
                uk U = mb3Var2.U();
                mb3Var2.V(U, 1007, new ib3(U, xa3Var2, (byte) 10));
                return;
        }
    }
}

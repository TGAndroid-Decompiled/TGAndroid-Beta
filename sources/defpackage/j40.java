package defpackage;
public final class j40 implements Runnable {
    public final byte a;
    public final aj2 b;
    public final jj5 c;

    public j40(aj2 aj2Var, jj5 jj5Var, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = jj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jj5 jj5Var = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                String str = gic.a;
                dc3 dc3Var = ((o84) ((l40) aj2Var.c)).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1032, new cc3(U, jj5Var, (byte) 7));
                return;
            default:
                String str2 = gic.a;
                dc3 dc3Var2 = ((o84) ((l40) aj2Var.c)).a.s;
                bk U2 = dc3Var2.U();
                dc3Var2.V(U2, 1031, new zb3(U2, jj5Var, (byte) 20));
                return;
        }
    }
}

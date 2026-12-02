package defpackage;
public final class j40 implements Runnable {
    public final byte a;
    public final aj2 b;
    public final kj5 c;

    public j40(aj2 aj2Var, kj5 kj5Var, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = kj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj5 kj5Var = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                String str = hic.a;
                dc3 dc3Var = ((o84) ((l40) aj2Var.c)).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1032, new cc3(U, kj5Var, (byte) 7));
                return;
            default:
                String str2 = hic.a;
                dc3 dc3Var2 = ((o84) ((l40) aj2Var.c)).a.s;
                bk U2 = dc3Var2.U();
                dc3Var2.V(U2, 1031, new zb3(U2, kj5Var, (byte) 20));
                return;
        }
    }
}

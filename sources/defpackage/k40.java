package defpackage;
public final class k40 implements Runnable {
    public final byte a;
    public final aj2 b;
    public final tj5 c;

    public k40(aj2 aj2Var, tj5 tj5Var, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = tj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tj5 tj5Var = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                String str = wjc.a;
                dc3 dc3Var = ((o84) ((m40) aj2Var.c)).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1032, new cc3(U, tj5Var, (byte) 7));
                return;
            default:
                String str2 = wjc.a;
                dc3 dc3Var2 = ((o84) ((m40) aj2Var.c)).a.s;
                ck U2 = dc3Var2.U();
                dc3Var2.V(U2, 1031, new zb3(U2, tj5Var, (byte) 20));
                return;
        }
    }
}

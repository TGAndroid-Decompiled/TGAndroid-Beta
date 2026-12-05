package defpackage;
public final class i40 implements Runnable {
    public final byte a;
    public final aj2 b;
    public final ob3 c;

    public i40(aj2 aj2Var, ob3 ob3Var, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = ob3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                aj2 aj2Var = this.b;
                ob3 ob3Var = this.c;
                synchronized (ob3Var) {
                }
                String str = wjc.a;
                dc3 dc3Var = ((o84) ((m40) aj2Var.c)).a.s;
                ck R = dc3Var.R((d47) dc3Var.d.e);
                dc3Var.V(R, 1013, new zb3(R, ob3Var, (byte) 15));
                return;
            default:
                aj2 aj2Var2 = this.b;
                ob3 ob3Var2 = this.c;
                String str2 = wjc.a;
                dc3 dc3Var2 = ((o84) ((m40) aj2Var2.c)).a.s;
                ck U = dc3Var2.U();
                dc3Var2.V(U, 1007, new zb3(U, ob3Var2, (byte) 10));
                return;
        }
    }
}

package defpackage;
public final class f60 implements Runnable {
    public final byte a;
    public final la7 b;
    public final jxe c;

    public f60(la7 la7Var, jxe jxeVar, byte b) {
        this.a = b;
        this.b = la7Var;
        this.c = jxeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jxe jxeVar = this.c;
        la7 la7Var = this.b;
        switch (b) {
            case 0:
                String str = swc.a;
                lf3 lf3Var = ((sd4) ((h60) la7Var.c)).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1032, new kf3(U, jxeVar, (byte) 11));
                return;
            default:
                String str2 = swc.a;
                lf3 lf3Var2 = ((sd4) ((h60) la7Var.c)).a.s;
                pl U2 = lf3Var2.U();
                lf3Var2.V(U2, 1031, new hf3(U2, jxeVar, (byte) 24));
                return;
        }
    }
}

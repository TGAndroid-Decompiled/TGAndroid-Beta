package defpackage;
public final class d60 implements Runnable {
    public final byte a;
    public final la7 b;
    public final we3 c;

    public d60(la7 la7Var, we3 we3Var, byte b) {
        this.a = b;
        this.b = la7Var;
        this.c = we3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                la7 la7Var = this.b;
                we3 we3Var = this.c;
                synchronized (we3Var) {
                }
                String str = swc.a;
                lf3 lf3Var = ((sd4) ((h60) la7Var.c)).a.s;
                pl R = lf3Var.R((qc7) lf3Var.d.e);
                lf3Var.V(R, 1013, new hf3(R, we3Var, (byte) 19));
                return;
            default:
                la7 la7Var2 = this.b;
                we3 we3Var2 = this.c;
                String str2 = swc.a;
                lf3 lf3Var2 = ((sd4) ((h60) la7Var2.c)).a.s;
                pl U = lf3Var2.U();
                lf3Var2.V(U, 1007, new hf3(U, we3Var2, (byte) 14));
                return;
        }
    }
}

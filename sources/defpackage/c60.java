package defpackage;
public final class c60 implements Runnable {
    public final byte a;
    public final la7 b;
    public final Exception c;

    public c60(la7 la7Var, Exception exc, byte b) {
        this.a = b;
        this.b = la7Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        la7 la7Var = this.b;
        switch (b) {
            case 0:
                String str = swc.a;
                lf3 lf3Var = ((sd4) ((h60) la7Var.c)).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1029, new hf3(U, exc, (byte) 9));
                return;
            default:
                String str2 = swc.a;
                lf3 lf3Var2 = ((sd4) ((h60) la7Var.c)).a.s;
                pl U2 = lf3Var2.U();
                lf3Var2.V(U2, 1014, new kf3(U2, exc, (byte) 1));
                return;
        }
    }
}

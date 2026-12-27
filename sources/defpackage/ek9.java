package defpackage;
public final class ek9 implements Runnable {
    public final byte a;
    public final dr0 b;
    public final tj9 c;

    public ek9(dr0 dr0Var, tj9 tj9Var, byte b) {
        this.a = b;
        this.b = dr0Var;
        this.c = tj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tj9 tj9Var = this.c;
        dr0 dr0Var = this.b;
        switch (b) {
            case 0:
                an.h3(new ek9(dr0Var, tj9Var, (byte) 1));
                return;
            default:
                dr0Var.removeView(tj9Var);
                return;
        }
    }
}

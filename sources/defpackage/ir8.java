package defpackage;
public final class ir8 implements Runnable {
    public final byte a;
    public final nr8 b;

    public ir8(nr8 nr8Var, byte b) {
        this.a = b;
        this.b = nr8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nr8 nr8Var = this.b;
        switch (b) {
            case 0:
                gl2 gl2Var = nr8Var.h;
                if (gl2Var != null) {
                    gl2Var.close();
                    return;
                }
                return;
            default:
                nr8Var.a();
                return;
        }
    }
}

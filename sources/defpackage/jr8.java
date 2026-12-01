package defpackage;
public final class jr8 implements Runnable {
    public final byte a;
    public final or8 b;

    public jr8(or8 or8Var, byte b) {
        this.a = b;
        this.b = or8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        or8 or8Var = this.b;
        switch (b) {
            case 0:
                gl2 gl2Var = or8Var.h;
                if (gl2Var != null) {
                    gl2Var.close();
                    return;
                }
                return;
            default:
                or8Var.a();
                return;
        }
    }
}

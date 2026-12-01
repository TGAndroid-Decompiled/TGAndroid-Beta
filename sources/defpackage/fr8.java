package defpackage;
public final class fr8 implements Runnable {
    public final byte a;
    public final kr8 b;

    public fr8(kr8 kr8Var, byte b) {
        this.a = b;
        this.b = kr8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kr8 kr8Var = this.b;
        switch (b) {
            case 0:
                gl2 gl2Var = kr8Var.h;
                if (gl2Var != null) {
                    gl2Var.close();
                    return;
                }
                return;
            default:
                kr8Var.a();
                return;
        }
    }
}

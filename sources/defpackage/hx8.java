package defpackage;
public final class hx8 implements Runnable {
    public final byte a;
    public final mx8 b;

    public hx8(mx8 mx8Var, byte b) {
        this.a = b;
        this.b = mx8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mx8 mx8Var = this.b;
        switch (b) {
            case 0:
                nm2 nm2Var = mx8Var.h;
                if (nm2Var != null) {
                    nm2Var.close();
                    return;
                }
                return;
            default:
                mx8Var.a();
                return;
        }
    }
}

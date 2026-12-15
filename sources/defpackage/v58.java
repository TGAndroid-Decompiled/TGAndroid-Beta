package defpackage;
public final class v58 implements Runnable {
    public final byte a;
    public final y58 b;

    public v58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.c = null;
                fv8 fv8Var = y58Var.a;
                if (fv8Var != null) {
                    fv8Var.o2();
                    return;
                }
                return;
            default:
                y58Var.b();
                return;
        }
    }
}

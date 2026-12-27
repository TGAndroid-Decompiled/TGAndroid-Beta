package defpackage;
public final class s39 implements Runnable {
    public final byte a;
    public final x39 b;

    public s39(x39 x39Var, byte b) {
        this.a = b;
        this.b = x39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x39 x39Var = this.b;
        switch (b) {
            case 0:
                lo2 lo2Var = x39Var.h;
                if (lo2Var != null) {
                    lo2Var.close();
                    return;
                }
                return;
            default:
                x39Var.a();
                return;
        }
    }
}

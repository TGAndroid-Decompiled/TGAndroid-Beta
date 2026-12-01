package defpackage;
public final class s18 implements Runnable {
    public final byte a;
    public final v18 b;

    public s18(v18 v18Var, byte b) {
        this.a = b;
        this.b = v18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                v18Var.c = null;
                ic9 ic9Var = v18Var.a;
                if (ic9Var != null) {
                    ic9Var.f0();
                    return;
                }
                return;
            default:
                v18Var.b();
                return;
        }
    }
}

package defpackage;
public final class t18 implements Runnable {
    public final byte a;
    public final w18 b;

    public t18(w18 w18Var, byte b) {
        this.a = b;
        this.b = w18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.c = null;
                jc9 jc9Var = w18Var.a;
                if (jc9Var != null) {
                    jc9Var.f0();
                    return;
                }
                return;
            default:
                w18Var.b();
                return;
        }
    }
}

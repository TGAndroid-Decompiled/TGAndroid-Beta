package defpackage;
public final class f58 implements Runnable {
    public final byte a;
    public final i58 b;

    public f58(i58 i58Var, byte b) {
        this.a = b;
        this.b = i58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                i58Var.c = null;
                tm4 tm4Var = i58Var.a;
                if (tm4Var != null) {
                    tm4Var.O();
                    return;
                }
                return;
            default:
                i58Var.b();
                return;
        }
    }
}

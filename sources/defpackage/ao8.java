package defpackage;
public final class ao8 implements Runnable {
    public final byte a;
    public final do8 b;

    public ao8(do8 do8Var, byte b) {
        this.a = b;
        this.b = do8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        do8 do8Var = this.b;
        switch (b) {
            case 0:
                do8Var.a(true);
                return;
            default:
                do8Var.d();
                return;
        }
    }
}

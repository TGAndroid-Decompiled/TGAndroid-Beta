package defpackage;
public final class ft9 implements Runnable {
    public final byte a;
    public final it9 b;

    public ft9(it9 it9Var, byte b) {
        this.a = b;
        this.b = it9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        it9 it9Var = this.b;
        switch (b) {
            case 0:
                if (it9Var.W != 0) {
                    it9Var.V = true;
                    return;
                }
                return;
            default:
                it9Var.c();
                return;
        }
    }
}

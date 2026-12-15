package defpackage;
public final class an3 implements Runnable {
    public final byte a;
    public final fn3 b;

    public an3(fn3 fn3Var, byte b) {
        this.a = b;
        this.b = fn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fn3 fn3Var = this.b;
        switch (b) {
            case 0:
                fn3Var.X(false);
                return;
            default:
                fn3Var.O(true);
                return;
        }
    }
}

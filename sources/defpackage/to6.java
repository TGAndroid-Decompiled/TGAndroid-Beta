package defpackage;
public final class to6 implements Runnable {
    public final byte a;
    public final fn3 b;

    public to6(fn3 fn3Var, byte b) {
        this.a = b;
        this.b = fn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fn3 fn3Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new to6(fn3Var, (byte) 1));
                return;
            default:
                fn3Var.a("CANCELLED");
                return;
        }
    }
}

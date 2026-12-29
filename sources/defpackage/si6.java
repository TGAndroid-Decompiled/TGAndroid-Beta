package defpackage;
public final class si6 implements Runnable {
    public final byte a;
    public final hz5 b;
    public final bj6 c;

    public si6(hz5 hz5Var, bj6 bj6Var, byte b) {
        this.a = b;
        this.b = hz5Var;
        this.c = bj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bj6 bj6Var = this.c;
        hz5 hz5Var = this.b;
        switch (b) {
            case 0:
                hz5Var.run();
                bj6Var.a();
                return;
            default:
                hz5Var.run();
                bj6Var.a();
                return;
        }
    }
}

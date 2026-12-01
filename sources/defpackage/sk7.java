package defpackage;
public final class sk7 implements Runnable {
    public final byte a;
    public final tk7 b;

    public sk7(tk7 tk7Var, byte b) {
        this.a = b;
        this.b = tk7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tk7 tk7Var = this.b;
        switch (b) {
            case 0:
                tk7Var.x();
                return;
            default:
                tk7Var.m(true);
                return;
        }
    }
}

package defpackage;
public final class ji6 implements Runnable {
    public final byte a;
    public final sz5 b;
    public final si6 c;

    public ji6(sz5 sz5Var, si6 si6Var, byte b) {
        this.a = b;
        this.b = sz5Var;
        this.c = si6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si6 si6Var = this.c;
        sz5 sz5Var = this.b;
        switch (b) {
            case 0:
                sz5Var.run();
                si6Var.a();
                return;
            default:
                sz5Var.run();
                si6Var.a();
                return;
        }
    }
}

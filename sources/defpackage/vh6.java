package defpackage;
public final class vh6 implements Runnable {
    public final byte a;
    public final sz5 b;
    public final ei6 c;

    public vh6(sz5 sz5Var, ei6 ei6Var, byte b) {
        this.a = b;
        this.b = sz5Var;
        this.c = ei6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ei6 ei6Var = this.c;
        sz5 sz5Var = this.b;
        switch (b) {
            case 0:
                sz5Var.run();
                ei6Var.a();
                return;
            default:
                sz5Var.run();
                ei6Var.a();
                return;
        }
    }
}

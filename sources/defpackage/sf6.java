package defpackage;
public final class sf6 implements Runnable {
    public final byte a;
    public final dx5 b;
    public final bg6 c;

    public sf6(dx5 dx5Var, bg6 bg6Var, byte b) {
        this.a = b;
        this.b = dx5Var;
        this.c = bg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bg6 bg6Var = this.c;
        dx5 dx5Var = this.b;
        switch (b) {
            case 0:
                dx5Var.run();
                bg6Var.a();
                return;
            default:
                dx5Var.run();
                bg6Var.a();
                return;
        }
    }
}

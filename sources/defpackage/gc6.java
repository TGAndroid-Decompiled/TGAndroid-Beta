package defpackage;
public final class gc6 implements Runnable {
    public final byte a;
    public final lt5 b;
    public final pc6 c;

    public gc6(lt5 lt5Var, pc6 pc6Var, byte b) {
        this.a = b;
        this.b = lt5Var;
        this.c = pc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pc6 pc6Var = this.c;
        lt5 lt5Var = this.b;
        switch (b) {
            case 0:
                lt5Var.run();
                pc6Var.a();
                return;
            default:
                lt5Var.run();
                pc6Var.a();
                return;
        }
    }
}

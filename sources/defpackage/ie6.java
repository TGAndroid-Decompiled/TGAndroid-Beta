package defpackage;
public final class ie6 implements Runnable {
    public final byte a;
    public final vv5 b;
    public final re6 c;

    public ie6(vv5 vv5Var, re6 re6Var, byte b) {
        this.a = b;
        this.b = vv5Var;
        this.c = re6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        re6 re6Var = this.c;
        vv5 vv5Var = this.b;
        switch (b) {
            case 0:
                vv5Var.run();
                re6Var.a();
                return;
            default:
                vv5Var.run();
                re6Var.a();
                return;
        }
    }
}

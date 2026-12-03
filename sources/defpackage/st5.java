package defpackage;
public final class st5 implements Runnable {
    public final byte a;
    public final ut5 b;
    public final i68 c;

    public st5(ut5 ut5Var, i68 i68Var, byte b) {
        this.a = b;
        this.b = ut5Var;
        this.c = i68Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i68 i68Var = this.c;
        ut5 ut5Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new st5(ut5Var, i68Var, (byte) 1));
                return;
            default:
                ut5Var.i = i68Var.a;
                return;
        }
    }
}

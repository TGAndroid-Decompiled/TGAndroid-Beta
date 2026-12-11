package defpackage;
public final class lv5 implements Runnable {
    public final byte a;
    public final nv5 b;
    public final u88 c;

    public lv5(nv5 nv5Var, u88 u88Var, byte b) {
        this.a = b;
        this.b = nv5Var;
        this.c = u88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u88 u88Var = this.c;
        nv5 nv5Var = this.b;
        switch (b) {
            case 0:
                am.f3(new lv5(nv5Var, u88Var, (byte) 1));
                return;
            default:
                nv5Var.i = u88Var.a;
                return;
        }
    }
}

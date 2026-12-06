package defpackage;
public final class rt3 implements Runnable {
    public final byte a;
    public final tt3 b;
    public final ut3 c;

    public rt3(tt3 tt3Var, ut3 ut3Var, byte b) {
        this.a = b;
        this.b = tt3Var;
        this.c = ut3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ut3 ut3Var = this.c;
        tt3 tt3Var = this.b;
        switch (b) {
            case 0:
                ut3Var.I(tt3Var.a, tt3Var.b);
                return;
            default:
                ut3Var.y(tt3Var.a, tt3Var.b);
                return;
        }
    }
}

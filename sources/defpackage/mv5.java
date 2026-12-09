package defpackage;
public final class mv5 implements Runnable {
    public final byte a;
    public final ov5 b;
    public final e98 c;

    public mv5(ov5 ov5Var, e98 e98Var, byte b) {
        this.a = b;
        this.b = ov5Var;
        this.c = e98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e98 e98Var = this.c;
        ov5 ov5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new mv5(ov5Var, e98Var, (byte) 1));
                return;
            default:
                ov5Var.i = e98Var.a;
                return;
        }
    }
}

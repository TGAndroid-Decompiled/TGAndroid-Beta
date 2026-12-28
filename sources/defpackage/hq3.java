package defpackage;
public final class hq3 implements Runnable {
    public final byte a;
    public final mq3 b;
    public final String c;

    public hq3(mq3 mq3Var, String str, byte b) {
        this.a = b;
        this.b = mq3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        mq3 mq3Var = this.b;
        switch (b) {
            case 0:
                mq3Var.B(str);
                return;
            default:
                mq3Var.O = str;
                gp3 gp3Var = new gp3(yye.B0(yye.G0(str, null, null)), 0L, null, false);
                gp3Var.e = str;
                gp3Var.f = 2131232507;
                mq3Var.b(gp3Var);
                return;
        }
    }
}

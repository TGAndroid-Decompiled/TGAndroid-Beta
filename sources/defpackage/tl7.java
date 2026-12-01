package defpackage;
public final class tl7 implements Runnable {
    public final byte a;
    public final am7 b;

    public tl7(am7 am7Var, byte b) {
        this.a = b;
        this.b = am7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        am7 am7Var = this.b;
        switch (b) {
            case 0:
                am7Var.dismiss();
                return;
            case 1:
                am7Var.W0(true, false);
                return;
            default:
                am7Var.W0(true, false);
                return;
        }
    }
}

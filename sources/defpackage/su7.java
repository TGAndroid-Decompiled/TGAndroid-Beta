package defpackage;
public final class su7 implements Runnable {
    public final byte a;
    public final zu7 b;

    public su7(zu7 zu7Var, byte b) {
        this.a = b;
        this.b = zu7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                zu7Var.dismiss();
                return;
            case 1:
                zu7Var.W0(true, false);
                return;
            default:
                zu7Var.W0(true, false);
                return;
        }
    }
}

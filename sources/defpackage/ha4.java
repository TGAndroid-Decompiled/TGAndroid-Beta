package defpackage;
public final class ha4 implements Runnable {
    public final byte a;
    public final ra4 b;

    public ha4(ra4 ra4Var, byte b) {
        this.a = b;
        this.b = ra4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ra4 ra4Var = this.b;
        switch (b) {
            case 0:
                ra4Var.s();
                return;
            default:
                ra4Var.requestLayout();
                return;
        }
    }
}

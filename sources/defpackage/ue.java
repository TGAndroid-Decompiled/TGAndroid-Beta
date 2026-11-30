package defpackage;
public final class ue implements Runnable {
    public final byte a;
    public final mh7 b;

    public ue(mh7 mh7Var, byte b) {
        this.a = b;
        this.b = mh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mh7 mh7Var = this.b;
        switch (b) {
            case 0:
                mh7Var.A(false);
                return;
            case 1:
                mh7Var.A(false);
                return;
            default:
                mh7Var.A(true);
                return;
        }
    }
}

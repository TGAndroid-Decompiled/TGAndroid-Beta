package defpackage;
public final class eq3 implements Runnable {
    public final byte a;
    public final mq3 b;

    public eq3(mq3 mq3Var, byte b) {
        this.a = b;
        this.b = mq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mq3 mq3Var = this.b;
        switch (b) {
            case 0:
                mq3Var.h = true;
                mq3Var.d(null);
                return;
            case 1:
                mq3Var.d(null);
                return;
            case 2:
                mq3Var.d(null);
                return;
            default:
                mq3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}

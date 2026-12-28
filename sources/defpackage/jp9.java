package defpackage;
public final class jp9 implements Runnable {
    public final byte a;
    public final mq9 b;
    public final tf9 c;

    public jp9(mq9 mq9Var, tf9 tf9Var, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = tf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tf9 tf9Var = this.c;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                mq9Var.setItemAnimator(tf9Var);
                return;
            case 1:
                mq9Var.setItemAnimator(tf9Var);
                return;
            default:
                mq9Var.setItemAnimator(tf9Var);
                return;
        }
    }
}

package defpackage;
public final class dp9 implements Runnable {
    public final byte a;
    public final mq9 b;
    public final int c;

    public dp9(mq9 mq9Var, int i, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                mq9Var.n4(i);
                return;
            case 1:
                mq9Var.m4(i);
                return;
            case 2:
                mq9Var.o4(i);
                return;
            default:
                mq9Var.scrollBy(0, i);
                return;
        }
    }
}

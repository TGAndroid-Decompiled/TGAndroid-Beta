package defpackage;
public final class fq6 implements Runnable {
    public final byte a;
    public final lq6 b;
    public final Integer c;

    public fq6(lq6 lq6Var, Integer num, byte b) {
        this.a = b;
        this.b = lq6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                if (!lq6Var.b.isEmpty()) {
                    an.h3(new fq6(lq6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                lq6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}

package defpackage;
public final class kk6 implements Runnable {
    public final byte a;
    public final qk6 b;
    public final Integer c;

    public kk6(qk6 qk6Var, Integer num, byte b) {
        this.a = b;
        this.b = qk6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                if (!qk6Var.b.isEmpty()) {
                    bm.g3(new kk6(qk6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                qk6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}

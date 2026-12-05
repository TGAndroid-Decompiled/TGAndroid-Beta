package defpackage;
public final class oh6 implements Runnable {
    public final byte a;
    public final uh6 b;
    public final Integer c;

    public oh6(uh6 uh6Var, Integer num, byte b) {
        this.a = b;
        this.b = uh6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        uh6 uh6Var = this.b;
        switch (b) {
            case 0:
                if (!uh6Var.b.isEmpty()) {
                    pl.e3(new oh6(uh6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                uh6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}

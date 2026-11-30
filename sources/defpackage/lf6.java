package defpackage;
public final class lf6 implements Runnable {
    public final byte a;
    public final rf6 b;
    public final Integer c;

    public lf6(rf6 rf6Var, Integer num, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                if (!rf6Var.b.isEmpty()) {
                    hl.d3(new lf6(rf6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                rf6Var.getNotificationCenter().k(77, num);
                return;
        }
    }
}

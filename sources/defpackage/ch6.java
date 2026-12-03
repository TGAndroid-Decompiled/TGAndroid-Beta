package defpackage;
public final class ch6 implements Runnable {
    public final byte a;
    public final ih6 b;
    public final Integer c;

    public ch6(ih6 ih6Var, Integer num, byte b) {
        this.a = b;
        this.b = ih6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                if (!ih6Var.b.isEmpty()) {
                    ol.d3(new ch6(ih6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                ih6Var.getNotificationCenter().k(77, num);
                return;
        }
    }
}

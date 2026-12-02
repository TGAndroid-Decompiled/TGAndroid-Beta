package defpackage;
public final class dh6 implements Runnable {
    public final byte a;
    public final jh6 b;
    public final Integer c;

    public dh6(jh6 jh6Var, Integer num, byte b) {
        this.a = b;
        this.b = jh6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                if (!jh6Var.b.isEmpty()) {
                    ol.d3(new dh6(jh6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                jh6Var.getNotificationCenter().k(77, num);
                return;
        }
    }
}

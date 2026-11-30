package defpackage;
public final class ge6 implements Runnable {
    public final byte a;
    public final me6 b;
    public final Integer c;

    public ge6(me6 me6Var, Integer num, byte b) {
        this.a = b;
        this.b = me6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                if (!me6Var.b.isEmpty()) {
                    gl.d3(new ge6(me6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                me6Var.getNotificationCenter().k(77, num);
                return;
        }
    }
}

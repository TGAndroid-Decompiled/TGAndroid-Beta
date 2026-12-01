package defpackage;
public final class jg6 implements Runnable {
    public final byte a;
    public final pg6 b;
    public final Integer c;

    public jg6(pg6 pg6Var, Integer num, byte b) {
        this.a = b;
        this.b = pg6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                if (!pg6Var.b.isEmpty()) {
                    gl.d3(new jg6(pg6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                pg6Var.getNotificationCenter().k(77, num);
                return;
        }
    }
}

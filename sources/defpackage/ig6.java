package defpackage;
public final class ig6 implements Runnable {
    public final byte a;
    public final og6 b;
    public final Integer c;

    public ig6(og6 og6Var, Integer num, byte b) {
        this.a = b;
        this.b = og6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                if (!og6Var.b.isEmpty()) {
                    gl.d3(new ig6(og6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                og6Var.getNotificationCenter().k(77, num);
                return;
        }
    }
}

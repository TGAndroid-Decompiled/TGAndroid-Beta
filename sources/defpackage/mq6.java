package defpackage;
public final class mq6 implements Runnable {
    public final byte a;
    public final sq6 b;
    public final Integer c;

    public mq6(sq6 sq6Var, Integer num, byte b) {
        this.a = b;
        this.b = sq6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                if (!sq6Var.b.isEmpty()) {
                    cn.g3(new mq6(sq6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                sq6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}

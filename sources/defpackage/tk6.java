package defpackage;
public final class tk6 implements Runnable {
    public final byte a;
    public final zk6 b;
    public final Integer c;

    public tk6(zk6 zk6Var, Integer num, byte b) {
        this.a = b;
        this.b = zk6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                if (!zk6Var.b.isEmpty()) {
                    nm.h3(new tk6(zk6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                zk6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}

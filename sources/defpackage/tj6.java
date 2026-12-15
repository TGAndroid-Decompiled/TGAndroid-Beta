package defpackage;
public final class tj6 implements Runnable {
    public final byte a;
    public final zj6 b;
    public final Integer c;

    public tj6(zj6 zj6Var, Integer num, byte b) {
        this.a = b;
        this.b = zj6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                if (!zj6Var.b.isEmpty()) {
                    bm.f3(new tj6(zj6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                zj6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}

package defpackage;
public final class vj6 implements Runnable {
    public final byte a;
    public final bk6 b;
    public final Integer c;

    public vj6(bk6 bk6Var, Integer num, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                if (!bk6Var.b.isEmpty()) {
                    bm.f3(new vj6(bk6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                bk6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}

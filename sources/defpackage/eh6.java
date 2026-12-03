package defpackage;
public final class eh6 implements Runnable {
    public final byte a;
    public final kh6 b;
    public final Integer c;

    public eh6(kh6 kh6Var, Integer num, byte b) {
        this.a = b;
        this.b = kh6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                if (!kh6Var.b.isEmpty()) {
                    pl.e3(new eh6(kh6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                kh6Var.getNotificationCenter().k(77, num);
                return;
        }
    }
}

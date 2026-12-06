package defpackage;
public final class th6 implements Runnable {
    public final byte a;
    public final zh6 b;
    public final Integer c;

    public th6(zh6 zh6Var, Integer num, byte b) {
        this.a = b;
        this.b = zh6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        zh6 zh6Var = this.b;
        switch (b) {
            case 0:
                if (!zh6Var.b.isEmpty()) {
                    ul.e3(new th6(zh6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                zh6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}

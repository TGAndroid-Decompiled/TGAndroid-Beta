package defpackage;
public final class rh7 implements Runnable {
    public final byte a;
    public final wi7 b;
    public final lrb c;

    public rh7(wi7 wi7Var, lrb lrbVar, byte b) {
        this.a = b;
        this.b = wi7Var;
        this.c = lrbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lrb lrbVar = this.c;
        wi7 wi7Var = this.b;
        switch (b) {
            case 0:
                ws7 notificationCenter = wi7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, lrbVar, 0, bool, bool);
                return;
            default:
                ws7 notificationCenter2 = wi7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, lrbVar, 0, bool2, bool2);
                return;
        }
    }
}

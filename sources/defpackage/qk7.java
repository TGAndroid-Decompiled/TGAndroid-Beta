package defpackage;
public final class qk7 implements Runnable {
    public final byte a;
    public final xl7 b;
    public final qvb c;

    public qk7(xl7 xl7Var, qvb qvbVar, byte b) {
        this.a = b;
        this.b = xl7Var;
        this.c = qvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qvb qvbVar = this.c;
        xl7 xl7Var = this.b;
        switch (b) {
            case 0:
                yv7 notificationCenter = xl7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, qvbVar, 0, bool, bool);
                return;
            default:
                yv7 notificationCenter2 = xl7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, qvbVar, 0, bool2, bool2);
                return;
        }
    }
}

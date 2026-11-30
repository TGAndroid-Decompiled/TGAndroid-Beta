package defpackage;
public final class iz7 implements Runnable {
    public final byte a;
    public final kz7 b;
    public final qx c;

    public iz7(kz7 kz7Var, qx qxVar, byte b) {
        this.a = b;
        this.b = kz7Var;
        this.c = qxVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qx qxVar = this.c;
        kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                kz7Var.p(qxVar, true);
                return;
            default:
                kz7Var.f.f(new iz7(kz7Var, qxVar, (byte) 0));
                return;
        }
    }
}

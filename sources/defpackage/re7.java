package defpackage;
public final class re7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final v4d c;

    public re7(gj7 gj7Var, v4d v4dVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = v4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v4d v4dVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                if (v4dVar != null) {
                    gj7Var.w5 = v4dVar;
                    gj7Var.getNotificationCenter().k(356, new Object[0]);
                    return;
                }
                return;
            default:
                yg7 yg7Var = gj7Var.v5;
                if (v4dVar != null) {
                    gj7Var.w5 = v4dVar;
                    gj7Var.getNotificationCenter().k(356, new Object[0]);
                }
                nm.r(yg7Var);
                nm.i3(yg7Var, 3600010L);
                return;
        }
    }
}

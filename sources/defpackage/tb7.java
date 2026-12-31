package defpackage;
public final class tb7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final rfd c;

    public tb7(gg7 gg7Var, rfd rfdVar, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = rfdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rfd rfdVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                if (rfdVar != null) {
                    gg7Var.w5 = rfdVar;
                    gg7Var.getNotificationCenter().k(356, new Object[0]);
                    return;
                }
                return;
            default:
                je7 je7Var = gg7Var.v5;
                if (rfdVar != null) {
                    gg7Var.w5 = rfdVar;
                    gg7Var.getNotificationCenter().k(356, new Object[0]);
                }
                pm.r(je7Var);
                pm.i3(je7Var, 3600010L);
                return;
        }
    }
}

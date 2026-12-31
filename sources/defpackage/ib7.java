package defpackage;
public final class ib7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final iqb c;

    public ib7(gg7 gg7Var, iqb iqbVar, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = iqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.g(iqbVar);
                return;
            case 1:
                gg7Var.getNotificationCenter().k(93, iqbVar);
                return;
            case 2:
                gg7Var.E(iqbVar.id, true);
                return;
            case 3:
                gg7Var.getNotificationCenter().k(93, iqbVar);
                return;
            case 4:
                gg7Var.getNotificationCenter().k(330, Long.valueOf(iqbVar.id), Boolean.valueOf(iqbVar.forum), Boolean.valueOf(iqbVar.forum_tabs), Boolean.valueOf(iqbVar.forum_sidebar));
                return;
            default:
                gg7Var.m5(null);
                gg7Var.getNotificationCenter().k(358, Long.valueOf(iqbVar.id), Boolean.valueOf(iqbVar.collapsed_in_dialogs));
                gg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}

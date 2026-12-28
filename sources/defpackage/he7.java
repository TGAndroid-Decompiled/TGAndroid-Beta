package defpackage;
public final class he7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final tub c;

    public he7(gj7 gj7Var, tub tubVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = tubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tub tubVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.g(tubVar);
                return;
            case 1:
                gj7Var.getNotificationCenter().k(93, tubVar);
                return;
            case 2:
                gj7Var.E(tubVar.id, true);
                return;
            case 3:
                gj7Var.getNotificationCenter().k(93, tubVar);
                return;
            case 4:
                gj7Var.getNotificationCenter().k(330, Long.valueOf(tubVar.id), Boolean.valueOf(tubVar.forum), Boolean.valueOf(tubVar.forum_tabs), Boolean.valueOf(tubVar.forum_sidebar));
                return;
            default:
                gj7Var.o5(null);
                gj7Var.getNotificationCenter().k(358, Long.valueOf(tubVar.id), Boolean.valueOf(tubVar.collapsed_in_dialogs));
                gj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}

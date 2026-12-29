package defpackage;
public final class of7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final bxb c;

    public of7(mk7 mk7Var, bxb bxbVar, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = bxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bxb bxbVar = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.g(bxbVar);
                return;
            case 1:
                mk7Var.getNotificationCenter().k(93, bxbVar);
                return;
            case 2:
                mk7Var.E(bxbVar.id, true);
                return;
            case 3:
                mk7Var.getNotificationCenter().k(93, bxbVar);
                return;
            case 4:
                mk7Var.getNotificationCenter().k(330, Long.valueOf(bxbVar.id), Boolean.valueOf(bxbVar.forum), Boolean.valueOf(bxbVar.forum_tabs), Boolean.valueOf(bxbVar.forum_sidebar));
                return;
            default:
                mk7Var.m5(null);
                mk7Var.getNotificationCenter().k(358, Long.valueOf(bxbVar.id), Boolean.valueOf(bxbVar.collapsed_in_dialogs));
                mk7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}

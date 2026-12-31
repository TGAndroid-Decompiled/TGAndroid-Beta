package defpackage;
public final class nb7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final s8d c;

    public nb7(gg7 gg7Var, s8d s8dVar, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = s8dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s8d s8dVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.i3(s8dVar, gg7Var.p1, true, null);
                return;
            case 1:
                gg7Var.m1.remove(Long.valueOf(s8dVar.id));
                return;
            default:
                gg7Var.getContactsController().a(s8dVar);
                return;
        }
    }
}

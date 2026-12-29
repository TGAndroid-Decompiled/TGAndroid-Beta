package defpackage;
public final class gf7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final k2d c;

    public gf7(mk7 mk7Var, k2d k2dVar, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = k2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k2d k2dVar = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.m1.remove(Long.valueOf(k2dVar.id));
                return;
            case 1:
                mk7Var.i3(k2dVar, mk7Var.p1, true, null);
                return;
            default:
                mk7Var.getContactsController().a(k2dVar);
                return;
        }
    }
}

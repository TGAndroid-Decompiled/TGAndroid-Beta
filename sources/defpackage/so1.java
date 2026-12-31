package defpackage;
public final class so1 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final s8d c;

    public so1(wu1 wu1Var, s8d s8dVar, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = s8dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s8d s8dVar = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.presentFragment(wu1.ra(s8dVar.id));
                return;
            default:
                wu1Var.Na(s8dVar);
                return;
        }
    }
}

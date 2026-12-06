package defpackage;
public final class ge4 implements Runnable {
    public final byte a;
    public final ne4 b;
    public final me4 c;

    public ge4(ne4 ne4Var, me4 me4Var, byte b) {
        this.a = b;
        this.b = ne4Var;
        this.c = me4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        me4 me4Var = this.c;
        ne4 ne4Var = this.b;
        switch (b) {
            case 0:
                ne4Var.k(me4Var, null);
                me4Var.f.freeResources();
                return;
            default:
                me4Var.l = null;
                ne4Var.H0.remove(me4Var);
                me4Var.k = true;
                return;
        }
    }
}

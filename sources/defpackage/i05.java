package defpackage;
public final class i05 implements Runnable {
    public int a;
    public int b;
    public final g1a c;
    public final o05 d;

    public i05(o05 o05Var, g1a g1aVar) {
        this.d = o05Var;
        this.c = g1aVar;
    }

    @Override
    public final void run() {
        g1a g1aVar = this.c;
        int scrollX = g1aVar.getScrollX();
        int scrollY = g1aVar.getScrollY();
        o05 o05Var = this.d;
        o05Var.k = (scrollX - this.a) + o05Var.k;
        o05Var.l = (scrollY - this.b) + o05Var.l;
        this.a = scrollX;
        this.b = scrollY;
        o05Var.g++;
    }
}

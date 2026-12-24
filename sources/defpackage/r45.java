package defpackage;
public final class r45 implements Runnable {
    public int a;
    public int b;
    public final h9a c;
    public final x45 d;

    public r45(x45 x45Var, h9a h9aVar) {
        this.d = x45Var;
        this.c = h9aVar;
    }

    @Override
    public final void run() {
        h9a h9aVar = this.c;
        int scrollX = h9aVar.getScrollX();
        int scrollY = h9aVar.getScrollY();
        x45 x45Var = this.d;
        x45Var.k = (scrollX - this.a) + x45Var.k;
        x45Var.l = (scrollY - this.b) + x45Var.l;
        this.a = scrollX;
        this.b = scrollY;
        x45Var.g++;
    }
}

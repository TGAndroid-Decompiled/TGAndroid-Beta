package defpackage;
public final class s35 implements Runnable {
    public int a;
    public int b;
    public final c6a c;
    public final y35 d;

    public s35(y35 y35Var, c6a c6aVar) {
        this.d = y35Var;
        this.c = c6aVar;
    }

    @Override
    public final void run() {
        c6a c6aVar = this.c;
        int scrollX = c6aVar.getScrollX();
        int scrollY = c6aVar.getScrollY();
        y35 y35Var = this.d;
        y35Var.k = (scrollX - this.a) + y35Var.k;
        y35Var.l = (scrollY - this.b) + y35Var.l;
        this.a = scrollX;
        this.b = scrollY;
        y35Var.g++;
    }
}

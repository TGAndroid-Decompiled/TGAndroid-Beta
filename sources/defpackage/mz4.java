package defpackage;
public final class mz4 implements Runnable {
    public int a;
    public int b;
    public final y0a c;
    public final sz4 d;

    public mz4(sz4 sz4Var, y0a y0aVar) {
        this.d = sz4Var;
        this.c = y0aVar;
    }

    @Override
    public final void run() {
        y0a y0aVar = this.c;
        int scrollX = y0aVar.getScrollX();
        int scrollY = y0aVar.getScrollY();
        sz4 sz4Var = this.d;
        sz4Var.k = (scrollX - this.a) + sz4Var.k;
        sz4Var.l = (scrollY - this.b) + sz4Var.l;
        this.a = scrollX;
        this.b = scrollY;
        sz4Var.g++;
    }
}

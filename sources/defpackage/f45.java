package defpackage;
public final class f45 implements Runnable {
    public int a;
    public int b;
    public final j7a c;
    public final l45 d;

    public f45(l45 l45Var, j7a j7aVar) {
        this.d = l45Var;
        this.c = j7aVar;
    }

    @Override
    public final void run() {
        j7a j7aVar = this.c;
        int scrollX = j7aVar.getScrollX();
        int scrollY = j7aVar.getScrollY();
        l45 l45Var = this.d;
        l45Var.k = (scrollX - this.a) + l45Var.k;
        l45Var.l = (scrollY - this.b) + l45Var.l;
        this.a = scrollX;
        this.b = scrollY;
        l45Var.g++;
    }
}

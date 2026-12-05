package defpackage;
public final class h25 implements Runnable {
    public int a;
    public int b;
    public final g5a c;
    public final n25 d;

    public h25(n25 n25Var, g5a g5aVar) {
        this.d = n25Var;
        this.c = g5aVar;
    }

    @Override
    public final void run() {
        g5a g5aVar = this.c;
        int scrollX = g5aVar.getScrollX();
        int scrollY = g5aVar.getScrollY();
        n25 n25Var = this.d;
        n25Var.k = (scrollX - this.a) + n25Var.k;
        n25Var.l = (scrollY - this.b) + n25Var.l;
        this.a = scrollX;
        this.b = scrollY;
        n25Var.g++;
    }
}

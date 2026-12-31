package defpackage;
public final class d35 implements Runnable {
    public int a;
    public int b;
    public final l2a c;
    public final j35 d;

    public d35(j35 j35Var, l2a l2aVar) {
        this.d = j35Var;
        this.c = l2aVar;
    }

    @Override
    public final void run() {
        l2a l2aVar = this.c;
        int scrollX = l2aVar.getScrollX();
        int scrollY = l2aVar.getScrollY();
        j35 j35Var = this.d;
        j35Var.k = (scrollX - this.a) + j35Var.k;
        j35Var.l = (scrollY - this.b) + j35Var.l;
        this.a = scrollX;
        this.b = scrollY;
        j35Var.g++;
    }
}

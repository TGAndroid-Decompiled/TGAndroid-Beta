package defpackage;
public final class g45 implements Runnable {
    public int a;
    public int b;
    public final k7a c;
    public final m45 d;

    public g45(m45 m45Var, k7a k7aVar) {
        this.d = m45Var;
        this.c = k7aVar;
    }

    @Override
    public final void run() {
        k7a k7aVar = this.c;
        int scrollX = k7aVar.getScrollX();
        int scrollY = k7aVar.getScrollY();
        m45 m45Var = this.d;
        m45Var.k = (scrollX - this.a) + m45Var.k;
        m45Var.l = (scrollY - this.b) + m45Var.l;
        this.a = scrollX;
        this.b = scrollY;
        m45Var.g++;
    }
}

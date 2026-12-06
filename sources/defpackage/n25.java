package defpackage;
public final class n25 implements Runnable {
    public int a;
    public int b;
    public final q5a c;
    public final t25 d;

    public n25(t25 t25Var, q5a q5aVar) {
        this.d = t25Var;
        this.c = q5aVar;
    }

    @Override
    public final void run() {
        q5a q5aVar = this.c;
        int scrollX = q5aVar.getScrollX();
        int scrollY = q5aVar.getScrollY();
        t25 t25Var = this.d;
        t25Var.k = (scrollX - this.a) + t25Var.k;
        t25Var.l = (scrollY - this.b) + t25Var.l;
        this.a = scrollX;
        this.b = scrollY;
        t25Var.g++;
    }
}

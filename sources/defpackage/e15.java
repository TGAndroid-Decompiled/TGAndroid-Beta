package defpackage;
public final class e15 implements Runnable {
    public int a;
    public int b;
    public final h3a c;
    public final k15 d;

    public e15(k15 k15Var, h3a h3aVar) {
        this.d = k15Var;
        this.c = h3aVar;
    }

    @Override
    public final void run() {
        h3a h3aVar = this.c;
        int scrollX = h3aVar.getScrollX();
        int scrollY = h3aVar.getScrollY();
        k15 k15Var = this.d;
        k15Var.k = (scrollX - this.a) + k15Var.k;
        k15Var.l = (scrollY - this.b) + k15Var.l;
        this.a = scrollX;
        this.b = scrollY;
        k15Var.g++;
    }
}

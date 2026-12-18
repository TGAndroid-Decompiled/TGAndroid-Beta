package defpackage;
public final class v85 implements Runnable {
    public int a;
    public int b;
    public final cfa c;
    public final b95 d;

    public v85(b95 b95Var, cfa cfaVar) {
        this.d = b95Var;
        this.c = cfaVar;
    }

    @Override
    public final void run() {
        cfa cfaVar = this.c;
        int scrollX = cfaVar.getScrollX();
        int scrollY = cfaVar.getScrollY();
        b95 b95Var = this.d;
        b95Var.k = (scrollX - this.a) + b95Var.k;
        b95Var.l = (scrollY - this.b) + b95Var.l;
        this.a = scrollX;
        this.b = scrollY;
        b95Var.g++;
    }
}

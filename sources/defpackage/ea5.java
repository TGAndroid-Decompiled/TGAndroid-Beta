package defpackage;
public final class ea5 implements Runnable {
    public int a;
    public int b;
    public final sga c;
    public final ka5 d;

    public ea5(ka5 ka5Var, sga sgaVar) {
        this.d = ka5Var;
        this.c = sgaVar;
    }

    @Override
    public final void run() {
        sga sgaVar = this.c;
        int scrollX = sgaVar.getScrollX();
        int scrollY = sgaVar.getScrollY();
        ka5 ka5Var = this.d;
        ka5Var.k = (scrollX - this.a) + ka5Var.k;
        ka5Var.l = (scrollY - this.b) + ka5Var.l;
        this.a = scrollX;
        this.b = scrollY;
        ka5Var.g++;
    }
}

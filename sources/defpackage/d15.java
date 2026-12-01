package defpackage;
public final class d15 implements Runnable {
    public int a;
    public int b;
    public final i3a c;
    public final j15 d;

    public d15(j15 j15Var, i3a i3aVar) {
        this.d = j15Var;
        this.c = i3aVar;
    }

    @Override
    public final void run() {
        i3a i3aVar = this.c;
        int scrollX = i3aVar.getScrollX();
        int scrollY = i3aVar.getScrollY();
        j15 j15Var = this.d;
        j15Var.k = (scrollX - this.a) + j15Var.k;
        j15Var.l = (scrollY - this.b) + j15Var.l;
        this.a = scrollX;
        this.b = scrollY;
        j15Var.g++;
    }
}

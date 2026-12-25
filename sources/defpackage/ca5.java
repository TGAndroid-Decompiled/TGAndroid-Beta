package defpackage;
public final class ca5 implements Runnable {
    public int a;
    public int b;
    public final tfa c;
    public final ia5 d;

    public ca5(ia5 ia5Var, tfa tfaVar) {
        this.d = ia5Var;
        this.c = tfaVar;
    }

    @Override
    public final void run() {
        tfa tfaVar = this.c;
        int scrollX = tfaVar.getScrollX();
        int scrollY = tfaVar.getScrollY();
        ia5 ia5Var = this.d;
        ia5Var.k = (scrollX - this.a) + ia5Var.k;
        ia5Var.l = (scrollY - this.b) + ia5Var.l;
        this.a = scrollX;
        this.b = scrollY;
        ia5Var.g++;
    }
}

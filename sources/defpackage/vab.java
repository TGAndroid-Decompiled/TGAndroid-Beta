package defpackage;
public final class vab implements s31 {
    public final int[] a = new int[2];
    public final az0 b;
    public final pcb c;

    public vab(pcb pcbVar, az0 az0Var) {
        this.c = pcbVar;
        this.b = az0Var;
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final int e(int i) {
        az0 az0Var = this.b;
        int[] iArr = this.a;
        az0Var.getLocationInWindow(iArr);
        int i2 = iArr[1];
        abb abbVar = this.c.S1;
        abbVar.getLocationInWindow(iArr);
        return cm.M(4.0f) + (((az0Var.getHeight() + i2) - az0Var.getPaddingBottom()) - ((int) (abbVar.b() + iArr[1])));
    }

    @Override
    public final boolean f(int i) {
        return false;
    }

    @Override
    public final int h(int i) {
        return 0;
    }

    @Override
    public final void b(float f) {
    }

    @Override
    public final void c(w41 w41Var) {
    }

    @Override
    public final void g(w41 w41Var) {
    }
}

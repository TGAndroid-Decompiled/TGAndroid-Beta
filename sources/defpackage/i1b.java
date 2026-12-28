package defpackage;
public final class i1b implements k31 {
    public final int[] a = new int[2];
    public final uy0 b;
    public final c3b c;

    public i1b(c3b c3bVar, uy0 uy0Var) {
        this.c = c3bVar;
        this.b = uy0Var;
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
        uy0 uy0Var = this.b;
        int[] iArr = this.a;
        uy0Var.getLocationInWindow(iArr);
        int i2 = iArr[1];
        o1b o1bVar = this.c.S1;
        o1bVar.getLocationInWindow(iArr);
        return nm.M(4.0f) + (((uy0Var.getHeight() + i2) - uy0Var.getPaddingBottom()) - ((int) (o1bVar.b() + iArr[1])));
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
    public final void c(n41 n41Var) {
    }

    @Override
    public final void g(n41 n41Var) {
    }
}

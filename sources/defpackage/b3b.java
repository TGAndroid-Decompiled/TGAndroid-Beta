package defpackage;
public final class b3b implements l31 {
    public final int[] a = new int[2];
    public final uy0 b;
    public final v4b c;

    public b3b(v4b v4bVar, uy0 uy0Var) {
        this.c = v4bVar;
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
        h3b h3bVar = this.c.S1;
        h3bVar.getLocationInWindow(iArr);
        return nm.M(4.0f) + (((uy0Var.getHeight() + i2) - uy0Var.getPaddingBottom()) - ((int) (h3bVar.b() + iArr[1])));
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
    public final void c(o41 o41Var) {
    }

    @Override
    public final void g(o41 o41Var) {
    }
}

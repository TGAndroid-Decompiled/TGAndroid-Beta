package defpackage;
public final class v4b implements x21 {
    public final int[] a = new int[2];
    public final iy0 b;
    public final o6b c;

    public v4b(o6b o6bVar, iy0 iy0Var) {
        this.c = o6bVar;
        this.b = iy0Var;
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
        iy0 iy0Var = this.b;
        int[] iArr = this.a;
        iy0Var.getLocationInWindow(iArr);
        int i2 = iArr[1];
        a5b a5bVar = this.c.P1;
        a5bVar.getLocationInWindow(iArr);
        return bm.M(4.0f) + (((iy0Var.getHeight() + i2) - iy0Var.getPaddingBottom()) - ((int) (a5bVar.b() + iArr[1])));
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
    public final void c(b41 b41Var) {
    }

    @Override
    public final void g(b41 b41Var) {
    }
}

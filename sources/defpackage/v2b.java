package defpackage;
public final class v2b implements a31 {
    public final int[] a = new int[2];
    public final my0 b;
    public final p4b c;

    public v2b(p4b p4bVar, my0 my0Var) {
        this.c = p4bVar;
        this.b = my0Var;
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
        my0 my0Var = this.b;
        int[] iArr = this.a;
        my0Var.getLocationInWindow(iArr);
        int i2 = iArr[1];
        a3b a3bVar = this.c.P1;
        a3bVar.getLocationInWindow(iArr);
        return bm.M(4.0f) + (((my0Var.getHeight() + i2) - my0Var.getPaddingBottom()) - ((int) (a3bVar.b() + iArr[1])));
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
    public final void c(e41 e41Var) {
    }

    @Override
    public final void g(e41 e41Var) {
    }
}

package defpackage;
public final class tbb implements q41 {
    public final int[] a = new int[2];
    public final yz0 b;
    public final ndb c;

    public tbb(ndb ndbVar, yz0 yz0Var) {
        this.c = ndbVar;
        this.b = yz0Var;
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
        yz0 yz0Var = this.b;
        int[] iArr = this.a;
        yz0Var.getLocationInWindow(iArr);
        int i2 = iArr[1];
        zbb zbbVar = this.c.S1;
        zbbVar.getLocationInWindow(iArr);
        return cn.M(4.0f) + (((yz0Var.getHeight() + i2) - yz0Var.getPaddingBottom()) - ((int) (zbbVar.b() + iArr[1])));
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
    public final void c(u51 u51Var) {
    }

    @Override
    public final void g(u51 u51Var) {
    }
}

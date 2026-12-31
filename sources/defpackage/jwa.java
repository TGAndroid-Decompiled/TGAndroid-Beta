package defpackage;
public final class jwa implements z21 {
    public final int[] a = new int[2];
    public final jy0 b;
    public final zxa c;

    public jwa(zxa zxaVar, jy0 jy0Var) {
        this.c = zxaVar;
        this.b = jy0Var;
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
        jy0 jy0Var = this.b;
        int[] iArr = this.a;
        jy0Var.getLocationInWindow(iArr);
        int i2 = iArr[1];
        nwa nwaVar = this.c.S1;
        nwaVar.getLocationInWindow(iArr);
        return pm.M(4.0f) + (((jy0Var.getHeight() + i2) - jy0Var.getPaddingBottom()) - ((int) (nwaVar.b() + iArr[1])));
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
    public final void c(c41 c41Var) {
    }

    @Override
    public final void g(c41 c41Var) {
    }
}

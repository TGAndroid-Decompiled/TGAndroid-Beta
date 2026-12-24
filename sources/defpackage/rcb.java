package defpackage;
public final class rcb implements s41 {
    public final int[] a = new int[2];
    public final zz0 b;
    public final meb c;

    public rcb(meb mebVar, zz0 zz0Var) {
        this.c = mebVar;
        this.b = zz0Var;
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
        zz0 zz0Var = this.b;
        int[] iArr = this.a;
        zz0Var.getLocationInWindow(iArr);
        int i2 = iArr[1];
        xcb xcbVar = this.c.S1;
        xcbVar.getLocationInWindow(iArr);
        return cn.M(4.0f) + (((zz0Var.getHeight() + i2) - zz0Var.getPaddingBottom()) - ((int) (xcbVar.b() + iArr[1])));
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
    public final void c(w51 w51Var) {
    }

    @Override
    public final void g(w51 w51Var) {
    }
}

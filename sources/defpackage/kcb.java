package defpackage;
public final class kcb implements m41 {
    public final int[] a = new int[2];
    public final uz0 b;
    public final geb c;

    public kcb(geb gebVar, uz0 uz0Var) {
        this.c = gebVar;
        this.b = uz0Var;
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
        uz0 uz0Var = this.b;
        int[] iArr = this.a;
        uz0Var.getLocationInWindow(iArr);
        int i2 = iArr[1];
        qcb qcbVar = this.c.S1;
        qcbVar.getLocationInWindow(iArr);
        return an.M(4.0f) + (((uz0Var.getHeight() + i2) - uz0Var.getPaddingBottom()) - ((int) (qcbVar.b() + iArr[1])));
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
    public final void c(q51 q51Var) {
    }

    @Override
    public final void g(q51 q51Var) {
    }
}

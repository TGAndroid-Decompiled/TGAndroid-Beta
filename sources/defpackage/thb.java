package defpackage;
public final class thb implements p21 {
    public final float[] a = new float[2];
    public final uhb b;

    public thb(uhb uhbVar) {
        this.b = uhbVar;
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
        uhb uhbVar = this.b;
        gib gibVar = uhbVar.C0;
        nb8 x = gibVar.x();
        if (x == null) {
            return 0;
        }
        sa8 sa8Var = x.W0;
        uhb uhbVar2 = gibVar.s;
        float[] fArr = this.a;
        ol.q1(sa8Var, uhbVar2, fArr);
        return (int) (uhbVar.getMeasuredHeight() - (fArr[1] + sa8Var.getMeasuredHeight()));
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
    public final void c(t31 t31Var) {
    }

    @Override
    public final void g(t31 t31Var) {
    }
}

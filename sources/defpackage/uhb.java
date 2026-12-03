package defpackage;
public final class uhb implements q21 {
    public final float[] a = new float[2];
    public final vhb b;

    public uhb(vhb vhbVar) {
        this.b = vhbVar;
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
        vhb vhbVar = this.b;
        hib hibVar = vhbVar.C0;
        ob8 x = hibVar.x();
        if (x == null) {
            return 0;
        }
        ta8 ta8Var = x.W0;
        vhb vhbVar2 = hibVar.s;
        float[] fArr = this.a;
        pl.r1(ta8Var, vhbVar2, fArr);
        return (int) (vhbVar.getMeasuredHeight() - (fArr[1] + ta8Var.getMeasuredHeight()));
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
    public final void c(u31 u31Var) {
    }

    @Override
    public final void g(u31 u31Var) {
    }
}

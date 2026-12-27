package defpackage;
public final class rvb implements m41 {
    public final float[] a = new float[2];
    public final svb b;

    public rvb(svb svbVar) {
        this.b = svbVar;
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
        svb svbVar = this.b;
        ewb ewbVar = svbVar.m0;
        fn8 x = ewbVar.x();
        if (x == null) {
            return 0;
        }
        mm8 mm8Var = x.G0;
        svb svbVar2 = ewbVar.s;
        float[] fArr = this.a;
        an.t1(mm8Var, svbVar2, fArr);
        return (int) (svbVar.getMeasuredHeight() - (fArr[1] + mm8Var.getMeasuredHeight()));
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

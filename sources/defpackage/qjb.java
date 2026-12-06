package defpackage;
public final class qjb implements v21 {
    public final float[] a = new float[2];
    public final rjb b;

    public qjb(rjb rjbVar) {
        this.b = rjbVar;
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
        rjb rjbVar = this.b;
        dkb dkbVar = rjbVar.i0;
        dd8 w = dkbVar.w();
        if (w == null) {
            return 0;
        }
        kc8 kc8Var = w.C0;
        rjb rjbVar2 = dkbVar.s;
        float[] fArr = this.a;
        ul.r1(kc8Var, rjbVar2, fArr);
        return (int) (rjbVar.getMeasuredHeight() - (fArr[1] + kc8Var.getMeasuredHeight()));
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
    public final void c(z31 z31Var) {
    }

    @Override
    public final void g(z31 z31Var) {
    }
}

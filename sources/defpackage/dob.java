package defpackage;
public final class dob implements x21 {
    public final float[] a = new float[2];
    public final eob b;

    public dob(eob eobVar) {
        this.b = eobVar;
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
        eob eobVar = this.b;
        qob qobVar = eobVar.j0;
        vg8 x = qobVar.x();
        if (x == null) {
            return 0;
        }
        cg8 cg8Var = x.D0;
        eob eobVar2 = qobVar.s;
        float[] fArr = this.a;
        bm.t1(cg8Var, eobVar2, fArr);
        return (int) (eobVar.getMeasuredHeight() - (fArr[1] + cg8Var.getMeasuredHeight()));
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

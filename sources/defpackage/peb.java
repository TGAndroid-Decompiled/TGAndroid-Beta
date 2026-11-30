package defpackage;
public final class peb implements s11 {
    public final float[] a = new float[2];
    public final qeb b;

    public peb(qeb qebVar) {
        this.b = qebVar;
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
        qeb qebVar = this.b;
        cfb cfbVar = qebVar.s0;
        m88 w = cfbVar.w();
        if (w == null) {
            return 0;
        }
        s78 s78Var = w.M0;
        qeb qebVar2 = cfbVar.s;
        float[] fArr = this.a;
        gl.q1(s78Var, qebVar2, fArr);
        return (int) (qebVar.getMeasuredHeight() - (fArr[1] + s78Var.getMeasuredHeight()));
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
    public final void c(w21 w21Var) {
    }

    @Override
    public final void g(w21 w21Var) {
    }
}

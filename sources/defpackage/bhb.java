package defpackage;
public final class bhb implements d21 {
    public final float[] a = new float[2];
    public final chb b;

    public bhb(chb chbVar) {
        this.b = chbVar;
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
        chb chbVar = this.b;
        ohb ohbVar = chbVar.y0;
        ya8 w = ohbVar.w();
        if (w == null) {
            return 0;
        }
        da8 da8Var = w.S0;
        chb chbVar2 = ohbVar.s;
        float[] fArr = this.a;
        gl.q1(da8Var, chbVar2, fArr);
        return (int) (chbVar.getMeasuredHeight() - (fArr[1] + da8Var.getMeasuredHeight()));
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
    public final void c(h31 h31Var) {
    }

    @Override
    public final void g(h31 h31Var) {
    }
}

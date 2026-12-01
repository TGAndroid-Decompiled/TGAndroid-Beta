package defpackage;
public final class ahb implements d21 {
    public final float[] a = new float[2];
    public final bhb b;

    public ahb(bhb bhbVar) {
        this.b = bhbVar;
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
        bhb bhbVar = this.b;
        nhb nhbVar = bhbVar.y0;
        xa8 w = nhbVar.w();
        if (w == null) {
            return 0;
        }
        ca8 ca8Var = w.S0;
        bhb bhbVar2 = nhbVar.s;
        float[] fArr = this.a;
        gl.q1(ca8Var, bhbVar2, fArr);
        return (int) (bhbVar.getMeasuredHeight() - (fArr[1] + ca8Var.getMeasuredHeight()));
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

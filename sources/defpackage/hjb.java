package defpackage;
public final class hjb implements q21 {
    public final float[] a = new float[2];
    public final ijb b;

    public hjb(ijb ijbVar) {
        this.b = ijbVar;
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
        ijb ijbVar = this.b;
        ujb ujbVar = ijbVar.C0;
        wc8 x = ujbVar.x();
        if (x == null) {
            return 0;
        }
        dc8 dc8Var = x.W0;
        ijb ijbVar2 = ujbVar.s;
        float[] fArr = this.a;
        pl.r1(dc8Var, ijbVar2, fArr);
        return (int) (ijbVar.getMeasuredHeight() - (fArr[1] + dc8Var.getMeasuredHeight()));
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

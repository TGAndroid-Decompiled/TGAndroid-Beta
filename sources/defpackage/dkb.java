package defpackage;
public final class dkb implements k31 {
    public final float[] a = new float[2];
    public final ekb b;

    public dkb(ekb ekbVar) {
        this.b = ekbVar;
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
        ekb ekbVar = this.b;
        qkb qkbVar = ekbVar.m0;
        bf8 x = qkbVar.x();
        if (x == null) {
            return 0;
        }
        ie8 ie8Var = x.G0;
        ekb ekbVar2 = qkbVar.s;
        float[] fArr = this.a;
        nm.t1(ie8Var, ekbVar2, fArr);
        return (int) (ekbVar.getMeasuredHeight() - (fArr[1] + ie8Var.getMeasuredHeight()));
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
    public final void c(n41 n41Var) {
    }

    @Override
    public final void g(n41 n41Var) {
    }
}

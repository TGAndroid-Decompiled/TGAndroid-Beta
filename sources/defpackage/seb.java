package defpackage;
public final class seb implements z21 {
    public final float[] a = new float[2];
    public final teb b;

    public seb(teb tebVar) {
        this.b = tebVar;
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
        teb tebVar = this.b;
        efb efbVar = tebVar.m0;
        xb8 x = efbVar.x();
        if (x == null) {
            return 0;
        }
        eb8 eb8Var = x.G0;
        teb tebVar2 = efbVar.s;
        float[] fArr = this.a;
        pm.t1(eb8Var, tebVar2, fArr);
        return (int) (tebVar.getMeasuredHeight() - (fArr[1] + eb8Var.getMeasuredHeight()));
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
    public final void c(c41 c41Var) {
    }

    @Override
    public final void g(c41 c41Var) {
    }
}

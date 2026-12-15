package defpackage;
public final class amb implements a31 {
    public final float[] a = new float[2];
    public final bmb b;

    public amb(bmb bmbVar) {
        this.b = bmbVar;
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
        bmb bmbVar = this.b;
        nmb nmbVar = bmbVar.j0;
        ef8 w = nmbVar.w();
        if (w == null) {
            return 0;
        }
        ke8 ke8Var = w.D0;
        bmb bmbVar2 = nmbVar.s;
        float[] fArr = this.a;
        bm.s1(ke8Var, bmbVar2, fArr);
        return (int) (bmbVar.getMeasuredHeight() - (fArr[1] + ke8Var.getMeasuredHeight()));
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
    public final void c(e41 e41Var) {
    }

    @Override
    public final void g(e41 e41Var) {
    }
}

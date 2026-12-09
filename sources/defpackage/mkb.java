package defpackage;
public final class mkb implements a31 {
    public final float[] a = new float[2];
    public final nkb b;

    public mkb(nkb nkbVar) {
        this.b = nkbVar;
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
        nkb nkbVar = this.b;
        zkb zkbVar = nkbVar.i0;
        ie8 w = zkbVar.w();
        if (w == null) {
            return 0;
        }
        od8 od8Var = w.C0;
        nkb nkbVar2 = zkbVar.s;
        float[] fArr = this.a;
        bm.s1(od8Var, nkbVar2, fArr);
        return (int) (nkbVar.getMeasuredHeight() - (fArr[1] + od8Var.getMeasuredHeight()));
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

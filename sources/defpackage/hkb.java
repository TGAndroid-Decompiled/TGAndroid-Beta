package defpackage;
public final class hkb implements a31 {
    public final float[] a = new float[2];
    public final ikb b;

    public hkb(ikb ikbVar) {
        this.b = ikbVar;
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
        ikb ikbVar = this.b;
        ukb ukbVar = ikbVar.i0;
        zd8 w = ukbVar.w();
        if (w == null) {
            return 0;
        }
        fd8 fd8Var = w.C0;
        ikb ikbVar2 = ukbVar.s;
        float[] fArr = this.a;
        am.s1(fd8Var, ikbVar2, fArr);
        return (int) (ikbVar.getMeasuredHeight() - (fArr[1] + fd8Var.getMeasuredHeight()));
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

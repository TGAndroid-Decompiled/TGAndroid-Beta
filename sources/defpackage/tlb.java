package defpackage;
public final class tlb implements a31 {
    public final float[] a = new float[2];
    public final ulb b;

    public tlb(ulb ulbVar) {
        this.b = ulbVar;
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
        ulb ulbVar = this.b;
        gmb gmbVar = ulbVar.j0;
        bf8 w = gmbVar.w();
        if (w == null) {
            return 0;
        }
        he8 he8Var = w.D0;
        ulb ulbVar2 = gmbVar.s;
        float[] fArr = this.a;
        bm.s1(he8Var, ulbVar2, fArr);
        return (int) (ulbVar.getMeasuredHeight() - (fArr[1] + he8Var.getMeasuredHeight()));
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

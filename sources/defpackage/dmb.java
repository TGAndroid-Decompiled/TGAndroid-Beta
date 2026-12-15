package defpackage;
public final class dmb implements a31 {
    public final float[] a = new float[2];
    public final emb b;

    public dmb(emb embVar) {
        this.b = embVar;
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
        emb embVar = this.b;
        qmb qmbVar = embVar.j0;
        ff8 w = qmbVar.w();
        if (w == null) {
            return 0;
        }
        le8 le8Var = w.D0;
        emb embVar2 = qmbVar.s;
        float[] fArr = this.a;
        bm.s1(le8Var, embVar2, fArr);
        return (int) (embVar.getMeasuredHeight() - (fArr[1] + le8Var.getMeasuredHeight()));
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

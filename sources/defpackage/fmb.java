package defpackage;
public final class fmb implements a31 {
    public final float[] a = new float[2];
    public final gmb b;

    public fmb(gmb gmbVar) {
        this.b = gmbVar;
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
        gmb gmbVar = this.b;
        smb smbVar = gmbVar.j0;
        hf8 w = smbVar.w();
        if (w == null) {
            return 0;
        }
        ne8 ne8Var = w.D0;
        gmb gmbVar2 = smbVar.s;
        float[] fArr = this.a;
        bm.s1(ne8Var, gmbVar2, fArr);
        return (int) (gmbVar.getMeasuredHeight() - (fArr[1] + ne8Var.getMeasuredHeight()));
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

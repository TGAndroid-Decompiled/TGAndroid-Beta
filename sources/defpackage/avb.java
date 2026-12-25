package defpackage;
public final class avb implements q41 {
    public final float[] a = new float[2];
    public final bvb b;

    public avb(bvb bvbVar) {
        this.b = bvbVar;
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
        bvb bvbVar = this.b;
        nvb nvbVar = bvbVar.m0;
        jm8 w = nvbVar.w();
        if (w == null) {
            return 0;
        }
        ql8 ql8Var = w.G0;
        bvb bvbVar2 = nvbVar.s;
        float[] fArr = this.a;
        cn.t1(ql8Var, bvbVar2, fArr);
        return (int) (bvbVar.getMeasuredHeight() - (fArr[1] + ql8Var.getMeasuredHeight()));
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
    public final void c(u51 u51Var) {
    }

    @Override
    public final void g(u51 u51Var) {
    }
}

package defpackage;
public final class i95 implements yjf {
    public final x95 a;
    public final boolean[] b;
    public final k61 c;
    public final k61 d;
    public final aa5 e;
    public final no7 f;
    public final boolean[] g;
    public final wue h;

    public i95(x95 x95Var, boolean[] zArr, k61 k61Var, k61 k61Var2, aa5 aa5Var, no7 no7Var, boolean[] zArr2, wue wueVar) {
        this.a = x95Var;
        this.b = zArr;
        this.c = k61Var;
        this.d = k61Var2;
        this.e = aa5Var;
        this.f = no7Var;
        this.g = zArr2;
        this.h = wueVar;
    }

    @Override
    public final void a(Object obj) {
        k61 k61Var;
        Boolean bool = (Boolean) obj;
        x95 x95Var = this.a;
        if (!x95Var.m && !x95Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                k61 k61Var2 = this.c;
                k61Var2.setEnabled(false);
                k61 k61Var3 = this.d;
                k61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    k61Var = k61Var3;
                } else {
                    k61Var = k61Var2;
                }
                k61Var.setLoading(true);
                this.e.e(x95Var, bool.booleanValue(), new m95(k61Var2, k61Var3, this.f, this.g, this.h, x95Var, zArr));
            }
        }
    }
}

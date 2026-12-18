package defpackage;
public final class df5 implements yvc {
    public final sf5 a;
    public final boolean[] b;
    public final f71 c;
    public final f71 d;
    public final wf5 e;
    public final mx7 f;
    public final boolean[] g;
    public final f6c h;

    public df5(sf5 sf5Var, boolean[] zArr, f71 f71Var, f71 f71Var2, wf5 wf5Var, mx7 mx7Var, boolean[] zArr2, f6c f6cVar) {
        this.a = sf5Var;
        this.b = zArr;
        this.c = f71Var;
        this.d = f71Var2;
        this.e = wf5Var;
        this.f = mx7Var;
        this.g = zArr2;
        this.h = f6cVar;
    }

    @Override
    public final void a(Object obj) {
        f71 f71Var;
        Boolean bool = (Boolean) obj;
        sf5 sf5Var = this.a;
        if (!sf5Var.m && !sf5Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                f71 f71Var2 = this.c;
                f71Var2.setEnabled(false);
                f71 f71Var3 = this.d;
                f71Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    f71Var = f71Var3;
                } else {
                    f71Var = f71Var2;
                }
                f71Var.setLoading(true);
                this.e.e(sf5Var, bool.booleanValue(), new if5(f71Var2, f71Var3, this.f, this.g, this.h, sf5Var, zArr));
            }
        }
    }
}

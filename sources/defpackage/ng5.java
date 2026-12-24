package defpackage;
public final class ng5 implements kyc {
    public final bh5 a;
    public final boolean[] b;
    public final f81 c;
    public final f81 d;
    public final fh5 e;
    public final xy7 f;
    public final boolean[] g;
    public final h8c h;

    public ng5(bh5 bh5Var, boolean[] zArr, f81 f81Var, f81 f81Var2, fh5 fh5Var, xy7 xy7Var, boolean[] zArr2, h8c h8cVar) {
        this.a = bh5Var;
        this.b = zArr;
        this.c = f81Var;
        this.d = f81Var2;
        this.e = fh5Var;
        this.f = xy7Var;
        this.g = zArr2;
        this.h = h8cVar;
    }

    @Override
    public final void a(Object obj) {
        f81 f81Var;
        Boolean bool = (Boolean) obj;
        bh5 bh5Var = this.a;
        if (!bh5Var.m && !bh5Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                f81 f81Var2 = this.c;
                f81Var2.setEnabled(false);
                f81 f81Var3 = this.d;
                f81Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    f81Var = f81Var3;
                } else {
                    f81Var = f81Var2;
                }
                f81Var.setLoading(true);
                this.e.e(bh5Var, bool.booleanValue(), new rg5(f81Var2, f81Var3, this.f, this.g, this.h, bh5Var, zArr));
            }
        }
    }
}

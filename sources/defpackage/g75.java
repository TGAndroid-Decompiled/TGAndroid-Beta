package defpackage;
public final class g75 implements shc {
    public final u75 a;
    public final boolean[] b;
    public final o51 c;
    public final o51 d;
    public final y75 e;
    public final fo7 f;
    public final boolean[] g;
    public final ysb h;

    public g75(u75 u75Var, boolean[] zArr, o51 o51Var, o51 o51Var2, y75 y75Var, fo7 fo7Var, boolean[] zArr2, ysb ysbVar) {
        this.a = u75Var;
        this.b = zArr;
        this.c = o51Var;
        this.d = o51Var2;
        this.e = y75Var;
        this.f = fo7Var;
        this.g = zArr2;
        this.h = ysbVar;
    }

    @Override
    public final void a(Object obj) {
        o51 o51Var;
        Boolean bool = (Boolean) obj;
        u75 u75Var = this.a;
        if (!u75Var.m && !u75Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                o51 o51Var2 = this.c;
                o51Var2.setEnabled(false);
                o51 o51Var3 = this.d;
                o51Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    o51Var = o51Var3;
                } else {
                    o51Var = o51Var2;
                }
                o51Var.setLoading(true);
                this.e.e(u75Var, bool.booleanValue(), new k75(o51Var2, o51Var3, this.f, this.g, this.h, u75Var, zArr));
            }
        }
    }
}

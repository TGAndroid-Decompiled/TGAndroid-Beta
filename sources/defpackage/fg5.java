package defpackage;
public final class fg5 implements qhe {
    public final tg5 a;
    public final boolean[] b;
    public final z71 c;
    public final z71 d;
    public final wg5 e;
    public final uy7 f;
    public final boolean[] g;
    public final krd h;

    public fg5(tg5 tg5Var, boolean[] zArr, z71 z71Var, z71 z71Var2, wg5 wg5Var, uy7 uy7Var, boolean[] zArr2, krd krdVar) {
        this.a = tg5Var;
        this.b = zArr;
        this.c = z71Var;
        this.d = z71Var2;
        this.e = wg5Var;
        this.f = uy7Var;
        this.g = zArr2;
        this.h = krdVar;
    }

    @Override
    public final void a(Object obj) {
        z71 z71Var;
        Boolean bool = (Boolean) obj;
        tg5 tg5Var = this.a;
        if (!tg5Var.m && !tg5Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                z71 z71Var2 = this.c;
                z71Var2.setEnabled(false);
                z71 z71Var3 = this.d;
                z71Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    z71Var = z71Var3;
                } else {
                    z71Var = z71Var2;
                }
                z71Var.setLoading(true);
                this.e.e(tg5Var, bool.booleanValue(), new jg5(z71Var2, z71Var3, this.f, this.g, this.h, tg5Var, zArr));
            }
        }
    }
}

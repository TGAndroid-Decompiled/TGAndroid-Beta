package defpackage;
public final class j55 implements gfc {
    public final byte a = 1;
    public final d51 b;
    public final d51 c;
    public final dm7 d;
    public final kqb e;
    public final t55 f;
    public final Object g;
    public final Object h;

    public j55(d51 d51Var, d51 d51Var2, x55 x55Var, t55 t55Var, dm7 dm7Var, kqb kqbVar, of4 of4Var) {
        this.b = d51Var;
        this.c = d51Var2;
        this.g = x55Var;
        this.f = t55Var;
        this.d = dm7Var;
        this.e = kqbVar;
        this.h = of4Var;
    }

    @Override
    public final void a(Object obj) {
        d51 d51Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                x55 x55Var = (x55) obj3;
                of4 of4Var = (of4) obj2;
                Boolean bool = (Boolean) obj;
                d51 d51Var2 = this.b;
                d51Var2.setEnabled(false);
                d51 d51Var3 = this.c;
                d51Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    d51Var = d51Var3;
                } else {
                    d51Var = d51Var2;
                }
                d51Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                dm7 dm7Var = this.d;
                kqb kqbVar = this.e;
                t55 t55Var = this.f;
                x55Var.e(t55Var, booleanValue, new l55(d51Var2, d51Var3, dm7Var, kqbVar, of4Var, t55Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                d51 d51Var4 = this.b;
                d51Var4.setLoading(false);
                d51 d51Var5 = this.c;
                d51Var5.setLoading(false);
                dm7 dm7Var2 = this.d;
                if (str == null) {
                    dm7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    e31.c0(str);
                    return;
                } else {
                    e31.d0(str, dm7Var2.F, this.e);
                    t55 t55Var2 = this.f;
                    if (!t55Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d51Var4.setEnabled(z);
                    if (!t55Var2.n && !t55Var2.o) {
                        z2 = true;
                    }
                    d51Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public j55(d51 d51Var, d51 d51Var2, dm7 dm7Var, boolean[] zArr, kqb kqbVar, t55 t55Var, boolean[] zArr2) {
        this.b = d51Var;
        this.c = d51Var2;
        this.d = dm7Var;
        this.g = zArr;
        this.e = kqbVar;
        this.f = t55Var;
        this.h = zArr2;
    }
}

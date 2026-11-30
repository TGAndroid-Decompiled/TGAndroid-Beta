package defpackage;
public final class m65 implements ngc {
    public final byte a = 0;
    public final d51 b;
    public final d51 c;
    public final fn7 d;
    public final trb e;
    public final w65 f;
    public final Object g;
    public final Object h;

    public m65(d51 d51Var, d51 d51Var2, a75 a75Var, w65 w65Var, fn7 fn7Var, trb trbVar, uf4 uf4Var) {
        this.b = d51Var;
        this.c = d51Var2;
        this.g = a75Var;
        this.f = w65Var;
        this.d = fn7Var;
        this.e = trbVar;
        this.h = uf4Var;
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
                a75 a75Var = (a75) obj3;
                uf4 uf4Var = (uf4) obj2;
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
                fn7 fn7Var = this.d;
                trb trbVar = this.e;
                w65 w65Var = this.f;
                a75Var.e(w65Var, booleanValue, new o65(d51Var2, d51Var3, fn7Var, trbVar, uf4Var, w65Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                d51 d51Var4 = this.b;
                d51Var4.setLoading(false);
                d51 d51Var5 = this.c;
                d51Var5.setLoading(false);
                fn7 fn7Var2 = this.d;
                if (str == null) {
                    fn7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    e31.c0(str);
                    return;
                } else {
                    e31.d0(str, fn7Var2.F, this.e);
                    w65 w65Var2 = this.f;
                    if (!w65Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d51Var4.setEnabled(z);
                    if (!w65Var2.n && !w65Var2.o) {
                        z2 = true;
                    }
                    d51Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public m65(d51 d51Var, d51 d51Var2, fn7 fn7Var, boolean[] zArr, trb trbVar, w65 w65Var, boolean[] zArr2) {
        this.b = d51Var;
        this.c = d51Var2;
        this.d = fn7Var;
        this.g = zArr;
        this.e = trbVar;
        this.f = w65Var;
        this.h = zArr2;
    }
}

package defpackage;
public final class gc5 implements ubf {
    public final byte a = 1;
    public final w61 b;
    public final w61 c;
    public final ts7 d;
    public final ule e;
    public final rc5 f;
    public final Object g;
    public final Object h;

    public gc5(w61 w61Var, w61 w61Var2, uc5 uc5Var, rc5 rc5Var, ts7 ts7Var, ule uleVar, oj4 oj4Var) {
        this.b = w61Var;
        this.c = w61Var2;
        this.g = uc5Var;
        this.f = rc5Var;
        this.d = ts7Var;
        this.e = uleVar;
        this.h = oj4Var;
    }

    @Override
    public final void a(Object obj) {
        w61 w61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                uc5 uc5Var = (uc5) obj3;
                oj4 oj4Var = (oj4) obj2;
                Boolean bool = (Boolean) obj;
                w61 w61Var2 = this.b;
                w61Var2.setEnabled(false);
                w61 w61Var3 = this.c;
                w61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    w61Var = w61Var3;
                } else {
                    w61Var = w61Var2;
                }
                w61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                ts7 ts7Var = this.d;
                ule uleVar = this.e;
                rc5 rc5Var = this.f;
                uc5Var.e(rc5Var, booleanValue, new ic5(w61Var2, w61Var3, ts7Var, uleVar, oj4Var, rc5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                w61 w61Var4 = this.b;
                w61Var4.setLoading(false);
                w61 w61Var5 = this.c;
                w61Var5.setLoading(false);
                ts7 ts7Var2 = this.d;
                if (str == null) {
                    ts7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    v41.c0(str);
                    return;
                } else {
                    v41.d0(str, ts7Var2.H, this.e);
                    rc5 rc5Var2 = this.f;
                    if (!rc5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w61Var4.setEnabled(z);
                    if (!rc5Var2.n && !rc5Var2.o) {
                        z2 = true;
                    }
                    w61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public gc5(w61 w61Var, w61 w61Var2, ts7 ts7Var, boolean[] zArr, ule uleVar, rc5 rc5Var, boolean[] zArr2) {
        this.b = w61Var;
        this.c = w61Var2;
        this.d = ts7Var;
        this.g = zArr;
        this.e = uleVar;
        this.f = rc5Var;
        this.h = zArr2;
    }
}

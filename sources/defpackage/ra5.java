package defpackage;
public final class ra5 implements zmc {
    public final byte a = 0;
    public final o61 b;
    public final o61 c;
    public final hr7 d;
    public final ayb e;
    public final bb5 f;
    public final Object g;
    public final Object h;

    public ra5(o61 o61Var, o61 o61Var2, fb5 fb5Var, bb5 bb5Var, hr7 hr7Var, ayb aybVar, pj4 pj4Var) {
        this.b = o61Var;
        this.c = o61Var2;
        this.g = fb5Var;
        this.f = bb5Var;
        this.d = hr7Var;
        this.e = aybVar;
        this.h = pj4Var;
    }

    @Override
    public final void a(Object obj) {
        o61 o61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                fb5 fb5Var = (fb5) obj3;
                pj4 pj4Var = (pj4) obj2;
                Boolean bool = (Boolean) obj;
                o61 o61Var2 = this.b;
                o61Var2.setEnabled(false);
                o61 o61Var3 = this.c;
                o61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    o61Var = o61Var3;
                } else {
                    o61Var = o61Var2;
                }
                o61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                hr7 hr7Var = this.d;
                ayb aybVar = this.e;
                bb5 bb5Var = this.f;
                fb5Var.e(bb5Var, booleanValue, new ta5(o61Var2, o61Var3, hr7Var, aybVar, pj4Var, bb5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o61 o61Var4 = this.b;
                o61Var4.setLoading(false);
                o61 o61Var5 = this.c;
                o61Var5.setLoading(false);
                hr7 hr7Var2 = this.d;
                if (str == null) {
                    hr7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    m41.c0(str);
                    return;
                } else {
                    m41.d0(str, hr7Var2.E, this.e);
                    bb5 bb5Var2 = this.f;
                    if (!bb5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o61Var4.setEnabled(z);
                    if (!bb5Var2.n && !bb5Var2.o) {
                        z2 = true;
                    }
                    o61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public ra5(o61 o61Var, o61 o61Var2, hr7 hr7Var, boolean[] zArr, ayb aybVar, bb5 bb5Var, boolean[] zArr2) {
        this.b = o61Var;
        this.c = o61Var2;
        this.d = hr7Var;
        this.g = zArr;
        this.e = aybVar;
        this.f = bb5Var;
        this.h = zArr2;
    }
}

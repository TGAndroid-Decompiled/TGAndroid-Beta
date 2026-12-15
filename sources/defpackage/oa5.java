package defpackage;
public final class oa5 implements qmc {
    public final byte a = 0;
    public final o61 b;
    public final o61 c;
    public final dr7 d;
    public final rxb e;
    public final ya5 f;
    public final Object g;
    public final Object h;

    public oa5(o61 o61Var, o61 o61Var2, cb5 cb5Var, ya5 ya5Var, dr7 dr7Var, rxb rxbVar, mj4 mj4Var) {
        this.b = o61Var;
        this.c = o61Var2;
        this.g = cb5Var;
        this.f = ya5Var;
        this.d = dr7Var;
        this.e = rxbVar;
        this.h = mj4Var;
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
                cb5 cb5Var = (cb5) obj3;
                mj4 mj4Var = (mj4) obj2;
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
                dr7 dr7Var = this.d;
                rxb rxbVar = this.e;
                ya5 ya5Var = this.f;
                cb5Var.e(ya5Var, booleanValue, new qa5(o61Var2, o61Var3, dr7Var, rxbVar, mj4Var, ya5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o61 o61Var4 = this.b;
                o61Var4.setLoading(false);
                o61 o61Var5 = this.c;
                o61Var5.setLoading(false);
                dr7 dr7Var2 = this.d;
                if (str == null) {
                    dr7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    m41.c0(str);
                    return;
                } else {
                    m41.d0(str, dr7Var2.E, this.e);
                    ya5 ya5Var2 = this.f;
                    if (!ya5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o61Var4.setEnabled(z);
                    if (!ya5Var2.n && !ya5Var2.o) {
                        z2 = true;
                    }
                    o61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public oa5(o61 o61Var, o61 o61Var2, dr7 dr7Var, boolean[] zArr, rxb rxbVar, ya5 ya5Var, boolean[] zArr2) {
        this.b = o61Var;
        this.c = o61Var2;
        this.d = dr7Var;
        this.g = zArr;
        this.e = rxbVar;
        this.f = ya5Var;
        this.h = zArr2;
    }
}

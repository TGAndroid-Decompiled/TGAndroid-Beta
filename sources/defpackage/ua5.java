package defpackage;
public final class ua5 implements cnc {
    public final byte a = 0;
    public final o61 b;
    public final o61 c;
    public final jr7 d;
    public final cyb e;
    public final eb5 f;
    public final Object g;
    public final Object h;

    public ua5(o61 o61Var, o61 o61Var2, ib5 ib5Var, eb5 eb5Var, jr7 jr7Var, cyb cybVar, pj4 pj4Var) {
        this.b = o61Var;
        this.c = o61Var2;
        this.g = ib5Var;
        this.f = eb5Var;
        this.d = jr7Var;
        this.e = cybVar;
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
                ib5 ib5Var = (ib5) obj3;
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
                jr7 jr7Var = this.d;
                cyb cybVar = this.e;
                eb5 eb5Var = this.f;
                ib5Var.e(eb5Var, booleanValue, new wa5(o61Var2, o61Var3, jr7Var, cybVar, pj4Var, eb5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o61 o61Var4 = this.b;
                o61Var4.setLoading(false);
                o61 o61Var5 = this.c;
                o61Var5.setLoading(false);
                jr7 jr7Var2 = this.d;
                if (str == null) {
                    jr7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    m41.c0(str);
                    return;
                } else {
                    m41.d0(str, jr7Var2.E, this.e);
                    eb5 eb5Var2 = this.f;
                    if (!eb5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o61Var4.setEnabled(z);
                    if (!eb5Var2.n && !eb5Var2.o) {
                        z2 = true;
                    }
                    o61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public ua5(o61 o61Var, o61 o61Var2, jr7 jr7Var, boolean[] zArr, cyb cybVar, eb5 eb5Var, boolean[] zArr2) {
        this.b = o61Var;
        this.c = o61Var2;
        this.d = jr7Var;
        this.g = zArr;
        this.e = cybVar;
        this.f = eb5Var;
        this.h = zArr2;
    }
}

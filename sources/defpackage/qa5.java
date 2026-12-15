package defpackage;
public final class qa5 implements xmc {
    public final byte a = 0;
    public final o61 b;
    public final o61 c;
    public final gr7 d;
    public final yxb e;
    public final ab5 f;
    public final Object g;
    public final Object h;

    public qa5(o61 o61Var, o61 o61Var2, eb5 eb5Var, ab5 ab5Var, gr7 gr7Var, yxb yxbVar, oj4 oj4Var) {
        this.b = o61Var;
        this.c = o61Var2;
        this.g = eb5Var;
        this.f = ab5Var;
        this.d = gr7Var;
        this.e = yxbVar;
        this.h = oj4Var;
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
                eb5 eb5Var = (eb5) obj3;
                oj4 oj4Var = (oj4) obj2;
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
                gr7 gr7Var = this.d;
                yxb yxbVar = this.e;
                ab5 ab5Var = this.f;
                eb5Var.e(ab5Var, booleanValue, new sa5(o61Var2, o61Var3, gr7Var, yxbVar, oj4Var, ab5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o61 o61Var4 = this.b;
                o61Var4.setLoading(false);
                o61 o61Var5 = this.c;
                o61Var5.setLoading(false);
                gr7 gr7Var2 = this.d;
                if (str == null) {
                    gr7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    m41.c0(str);
                    return;
                } else {
                    m41.d0(str, gr7Var2.E, this.e);
                    ab5 ab5Var2 = this.f;
                    if (!ab5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o61Var4.setEnabled(z);
                    if (!ab5Var2.n && !ab5Var2.o) {
                        z2 = true;
                    }
                    o61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public qa5(o61 o61Var, o61 o61Var2, gr7 gr7Var, boolean[] zArr, yxb yxbVar, ab5 ab5Var, boolean[] zArr2) {
        this.b = o61Var;
        this.c = o61Var2;
        this.d = gr7Var;
        this.g = zArr;
        this.e = yxbVar;
        this.f = ab5Var;
        this.h = zArr2;
    }
}

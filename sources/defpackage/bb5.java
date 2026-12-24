package defpackage;
public final class bb5 implements cqc {
    public final byte a = 1;
    public final l61 b;
    public final l61 c;
    public final ls7 d;
    public final k0c e;
    public final lb5 f;
    public final Object g;
    public final Object h;

    public bb5(l61 l61Var, l61 l61Var2, pb5 pb5Var, lb5 lb5Var, ls7 ls7Var, k0c k0cVar, ui4 ui4Var) {
        this.b = l61Var;
        this.c = l61Var2;
        this.g = pb5Var;
        this.f = lb5Var;
        this.d = ls7Var;
        this.e = k0cVar;
        this.h = ui4Var;
    }

    @Override
    public final void a(Object obj) {
        l61 l61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                pb5 pb5Var = (pb5) obj3;
                ui4 ui4Var = (ui4) obj2;
                Boolean bool = (Boolean) obj;
                l61 l61Var2 = this.b;
                l61Var2.setEnabled(false);
                l61 l61Var3 = this.c;
                l61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    l61Var = l61Var3;
                } else {
                    l61Var = l61Var2;
                }
                l61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                ls7 ls7Var = this.d;
                k0c k0cVar = this.e;
                lb5 lb5Var = this.f;
                pb5Var.e(lb5Var, booleanValue, new db5(l61Var2, l61Var3, ls7Var, k0cVar, ui4Var, lb5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                l61 l61Var4 = this.b;
                l61Var4.setLoading(false);
                l61 l61Var5 = this.c;
                l61Var5.setLoading(false);
                ls7 ls7Var2 = this.d;
                if (str == null) {
                    ls7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    j41.c0(str);
                    return;
                } else {
                    j41.d0(str, ls7Var2.E, this.e);
                    lb5 lb5Var2 = this.f;
                    if (!lb5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l61Var4.setEnabled(z);
                    if (!lb5Var2.n && !lb5Var2.o) {
                        z2 = true;
                    }
                    l61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public bb5(l61 l61Var, l61 l61Var2, ls7 ls7Var, boolean[] zArr, k0c k0cVar, lb5 lb5Var, boolean[] zArr2) {
        this.b = l61Var;
        this.c = l61Var2;
        this.d = ls7Var;
        this.g = zArr;
        this.e = k0cVar;
        this.f = lb5Var;
        this.h = zArr2;
    }
}

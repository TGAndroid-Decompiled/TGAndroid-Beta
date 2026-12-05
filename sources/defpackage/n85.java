package defpackage;
public final class n85 implements fkc {
    public final byte a = 0;
    public final b61 b;
    public final b61 c;
    public final gp7 d;
    public final hvb e;
    public final x85 f;
    public final Object g;
    public final Object h;

    public n85(b61 b61Var, b61 b61Var2, b95 b95Var, x85 x85Var, gp7 gp7Var, hvb hvbVar, ai4 ai4Var) {
        this.b = b61Var;
        this.c = b61Var2;
        this.g = b95Var;
        this.f = x85Var;
        this.d = gp7Var;
        this.e = hvbVar;
        this.h = ai4Var;
    }

    @Override
    public final void a(Object obj) {
        b61 b61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                b95 b95Var = (b95) obj3;
                ai4 ai4Var = (ai4) obj2;
                Boolean bool = (Boolean) obj;
                b61 b61Var2 = this.b;
                b61Var2.setEnabled(false);
                b61 b61Var3 = this.c;
                b61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    b61Var = b61Var3;
                } else {
                    b61Var = b61Var2;
                }
                b61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                gp7 gp7Var = this.d;
                hvb hvbVar = this.e;
                x85 x85Var = this.f;
                b95Var.e(x85Var, booleanValue, new p85(b61Var2, b61Var3, gp7Var, hvbVar, ai4Var, x85Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                b61 b61Var4 = this.b;
                b61Var4.setLoading(false);
                b61 b61Var5 = this.c;
                b61Var5.setLoading(false);
                gp7 gp7Var2 = this.d;
                if (str == null) {
                    gp7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    c41.c0(str);
                    return;
                } else {
                    c41.d0(str, gp7Var2.E, this.e);
                    x85 x85Var2 = this.f;
                    if (!x85Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b61Var4.setEnabled(z);
                    if (!x85Var2.n && !x85Var2.o) {
                        z2 = true;
                    }
                    b61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public n85(b61 b61Var, b61 b61Var2, gp7 gp7Var, boolean[] zArr, hvb hvbVar, x85 x85Var, boolean[] zArr2) {
        this.b = b61Var;
        this.c = b61Var2;
        this.d = gp7Var;
        this.g = zArr;
        this.e = hvbVar;
        this.f = x85Var;
        this.h = zArr2;
    }
}

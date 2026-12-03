package defpackage;
public final class f85 implements qic {
    public final byte a = 0;
    public final b61 b;
    public final b61 c;
    public final vo7 d;
    public final stb e;
    public final p85 f;
    public final Object g;
    public final Object h;

    public f85(b61 b61Var, b61 b61Var2, t85 t85Var, p85 p85Var, vo7 vo7Var, stb stbVar, ph4 ph4Var) {
        this.b = b61Var;
        this.c = b61Var2;
        this.g = t85Var;
        this.f = p85Var;
        this.d = vo7Var;
        this.e = stbVar;
        this.h = ph4Var;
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
                t85 t85Var = (t85) obj3;
                ph4 ph4Var = (ph4) obj2;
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
                vo7 vo7Var = this.d;
                stb stbVar = this.e;
                p85 p85Var = this.f;
                t85Var.e(p85Var, booleanValue, new h85(b61Var2, b61Var3, vo7Var, stbVar, ph4Var, p85Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                b61 b61Var4 = this.b;
                b61Var4.setLoading(false);
                b61 b61Var5 = this.c;
                b61Var5.setLoading(false);
                vo7 vo7Var2 = this.d;
                if (str == null) {
                    vo7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    c41.c0(str);
                    return;
                } else {
                    c41.d0(str, vo7Var2.E, this.e);
                    p85 p85Var2 = this.f;
                    if (!p85Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b61Var4.setEnabled(z);
                    if (!p85Var2.n && !p85Var2.o) {
                        z2 = true;
                    }
                    b61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public f85(b61 b61Var, b61 b61Var2, vo7 vo7Var, boolean[] zArr, stb stbVar, p85 p85Var, boolean[] zArr2) {
        this.b = b61Var;
        this.c = b61Var2;
        this.d = vo7Var;
        this.g = zArr;
        this.e = stbVar;
        this.f = p85Var;
        this.h = zArr2;
    }
}

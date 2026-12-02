package defpackage;
public final class e85 implements qic {
    public final byte a = 0;
    public final a61 b;
    public final a61 c;
    public final vo7 d;
    public final stb e;
    public final o85 f;
    public final Object g;
    public final Object h;

    public e85(a61 a61Var, a61 a61Var2, s85 s85Var, o85 o85Var, vo7 vo7Var, stb stbVar, ph4 ph4Var) {
        this.b = a61Var;
        this.c = a61Var2;
        this.g = s85Var;
        this.f = o85Var;
        this.d = vo7Var;
        this.e = stbVar;
        this.h = ph4Var;
    }

    @Override
    public final void a(Object obj) {
        a61 a61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                s85 s85Var = (s85) obj3;
                ph4 ph4Var = (ph4) obj2;
                Boolean bool = (Boolean) obj;
                a61 a61Var2 = this.b;
                a61Var2.setEnabled(false);
                a61 a61Var3 = this.c;
                a61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    a61Var = a61Var3;
                } else {
                    a61Var = a61Var2;
                }
                a61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                vo7 vo7Var = this.d;
                stb stbVar = this.e;
                o85 o85Var = this.f;
                s85Var.e(o85Var, booleanValue, new g85(a61Var2, a61Var3, vo7Var, stbVar, ph4Var, o85Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                a61 a61Var4 = this.b;
                a61Var4.setLoading(false);
                a61 a61Var5 = this.c;
                a61Var5.setLoading(false);
                vo7 vo7Var2 = this.d;
                if (str == null) {
                    vo7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    b41.c0(str);
                    return;
                } else {
                    b41.d0(str, vo7Var2.E, this.e);
                    o85 o85Var2 = this.f;
                    if (!o85Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a61Var4.setEnabled(z);
                    if (!o85Var2.n && !o85Var2.o) {
                        z2 = true;
                    }
                    a61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public e85(a61 a61Var, a61 a61Var2, vo7 vo7Var, boolean[] zArr, stb stbVar, o85 o85Var, boolean[] zArr2) {
        this.b = a61Var;
        this.c = a61Var2;
        this.d = vo7Var;
        this.g = zArr;
        this.e = stbVar;
        this.f = o85Var;
        this.h = zArr2;
    }
}

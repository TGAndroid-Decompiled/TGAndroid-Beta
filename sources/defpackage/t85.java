package defpackage;
public final class t85 implements mkc {
    public final byte a = 0;
    public final g61 b;
    public final g61 c;
    public final mp7 d;
    public final nvb e;
    public final d95 f;
    public final Object g;
    public final Object h;

    public t85(g61 g61Var, g61 g61Var2, h95 h95Var, d95 d95Var, mp7 mp7Var, nvb nvbVar, ei4 ei4Var) {
        this.b = g61Var;
        this.c = g61Var2;
        this.g = h95Var;
        this.f = d95Var;
        this.d = mp7Var;
        this.e = nvbVar;
        this.h = ei4Var;
    }

    @Override
    public final void a(Object obj) {
        g61 g61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                h95 h95Var = (h95) obj3;
                ei4 ei4Var = (ei4) obj2;
                Boolean bool = (Boolean) obj;
                g61 g61Var2 = this.b;
                g61Var2.setEnabled(false);
                g61 g61Var3 = this.c;
                g61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    g61Var = g61Var3;
                } else {
                    g61Var = g61Var2;
                }
                g61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                mp7 mp7Var = this.d;
                nvb nvbVar = this.e;
                d95 d95Var = this.f;
                h95Var.e(d95Var, booleanValue, new v85(g61Var2, g61Var3, mp7Var, nvbVar, ei4Var, d95Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                g61 g61Var4 = this.b;
                g61Var4.setLoading(false);
                g61 g61Var5 = this.c;
                g61Var5.setLoading(false);
                mp7 mp7Var2 = this.d;
                if (str == null) {
                    mp7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    h41.c0(str);
                    return;
                } else {
                    h41.d0(str, mp7Var2.E, this.e);
                    d95 d95Var2 = this.f;
                    if (!d95Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g61Var4.setEnabled(z);
                    if (!d95Var2.n && !d95Var2.o) {
                        z2 = true;
                    }
                    g61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public t85(g61 g61Var, g61 g61Var2, mp7 mp7Var, boolean[] zArr, nvb nvbVar, d95 d95Var, boolean[] zArr2) {
        this.b = g61Var;
        this.c = g61Var2;
        this.d = mp7Var;
        this.g = zArr;
        this.e = nvbVar;
        this.f = d95Var;
        this.h = zArr2;
    }
}

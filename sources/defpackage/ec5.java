package defpackage;
public final class ec5 implements d8f {
    public final byte a = 1;
    public final v61 b;
    public final v61 c;
    public final or7 d;
    public final wie e;
    public final pc5 f;
    public final Object g;
    public final Object h;

    public ec5(v61 v61Var, v61 v61Var2, sc5 sc5Var, pc5 pc5Var, or7 or7Var, wie wieVar, rj4 rj4Var) {
        this.b = v61Var;
        this.c = v61Var2;
        this.g = sc5Var;
        this.f = pc5Var;
        this.d = or7Var;
        this.e = wieVar;
        this.h = rj4Var;
    }

    @Override
    public final void a(Object obj) {
        v61 v61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                sc5 sc5Var = (sc5) obj3;
                rj4 rj4Var = (rj4) obj2;
                Boolean bool = (Boolean) obj;
                v61 v61Var2 = this.b;
                v61Var2.setEnabled(false);
                v61 v61Var3 = this.c;
                v61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    v61Var = v61Var3;
                } else {
                    v61Var = v61Var2;
                }
                v61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                or7 or7Var = this.d;
                wie wieVar = this.e;
                pc5 pc5Var = this.f;
                sc5Var.e(pc5Var, booleanValue, new gc5(v61Var2, v61Var3, or7Var, wieVar, rj4Var, pc5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                v61 v61Var4 = this.b;
                v61Var4.setLoading(false);
                v61 v61Var5 = this.c;
                v61Var5.setLoading(false);
                or7 or7Var2 = this.d;
                if (str == null) {
                    or7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    u41.c0(str);
                    return;
                } else {
                    u41.d0(str, or7Var2.H, this.e);
                    pc5 pc5Var2 = this.f;
                    if (!pc5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v61Var4.setEnabled(z);
                    if (!pc5Var2.n && !pc5Var2.o) {
                        z2 = true;
                    }
                    v61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public ec5(v61 v61Var, v61 v61Var2, or7 or7Var, boolean[] zArr, wie wieVar, pc5 pc5Var, boolean[] zArr2) {
        this.b = v61Var;
        this.c = v61Var2;
        this.d = or7Var;
        this.g = zArr;
        this.e = wieVar;
        this.f = pc5Var;
        this.h = zArr2;
    }
}

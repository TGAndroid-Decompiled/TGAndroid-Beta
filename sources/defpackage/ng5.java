package defpackage;
public final class ng5 implements cxc {
    public final byte a = 0;
    public final d81 b;
    public final d81 c;
    public final jy7 d;
    public final z6c e;
    public final xg5 f;
    public final Object g;
    public final Object h;

    public ng5(d81 d81Var, d81 d81Var2, bh5 bh5Var, xg5 xg5Var, jy7 jy7Var, z6c z6cVar, on4 on4Var) {
        this.b = d81Var;
        this.c = d81Var2;
        this.g = bh5Var;
        this.f = xg5Var;
        this.d = jy7Var;
        this.e = z6cVar;
        this.h = on4Var;
    }

    @Override
    public final void a(Object obj) {
        d81 d81Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                bh5 bh5Var = (bh5) obj3;
                on4 on4Var = (on4) obj2;
                Boolean bool = (Boolean) obj;
                d81 d81Var2 = this.b;
                d81Var2.setEnabled(false);
                d81 d81Var3 = this.c;
                d81Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    d81Var = d81Var3;
                } else {
                    d81Var = d81Var2;
                }
                d81Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                jy7 jy7Var = this.d;
                z6c z6cVar = this.e;
                xg5 xg5Var = this.f;
                bh5Var.e(xg5Var, booleanValue, new pg5(d81Var2, d81Var3, jy7Var, z6cVar, on4Var, xg5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                d81 d81Var4 = this.b;
                d81Var4.setLoading(false);
                d81 d81Var5 = this.c;
                d81Var5.setLoading(false);
                jy7 jy7Var2 = this.d;
                if (str == null) {
                    jy7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    b61.c0(str);
                    return;
                } else {
                    b61.d0(str, jy7Var2.H, this.e);
                    xg5 xg5Var2 = this.f;
                    if (!xg5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d81Var4.setEnabled(z);
                    if (!xg5Var2.n && !xg5Var2.o) {
                        z2 = true;
                    }
                    d81Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public ng5(d81 d81Var, d81 d81Var2, jy7 jy7Var, boolean[] zArr, z6c z6cVar, xg5 xg5Var, boolean[] zArr2) {
        this.b = d81Var;
        this.c = d81Var2;
        this.d = jy7Var;
        this.g = zArr;
        this.e = z6cVar;
        this.f = xg5Var;
        this.h = zArr2;
    }
}

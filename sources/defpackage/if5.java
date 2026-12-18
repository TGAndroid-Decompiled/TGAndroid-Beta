package defpackage;
public final class if5 implements yvc {
    public final byte a = 1;
    public final f71 b;
    public final f71 c;
    public final mx7 d;
    public final f6c e;
    public final sf5 f;
    public final Object g;
    public final Object h;

    public if5(f71 f71Var, f71 f71Var2, wf5 wf5Var, sf5 sf5Var, mx7 mx7Var, f6c f6cVar, dn4 dn4Var) {
        this.b = f71Var;
        this.c = f71Var2;
        this.g = wf5Var;
        this.f = sf5Var;
        this.d = mx7Var;
        this.e = f6cVar;
        this.h = dn4Var;
    }

    @Override
    public final void a(Object obj) {
        f71 f71Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                wf5 wf5Var = (wf5) obj3;
                dn4 dn4Var = (dn4) obj2;
                Boolean bool = (Boolean) obj;
                f71 f71Var2 = this.b;
                f71Var2.setEnabled(false);
                f71 f71Var3 = this.c;
                f71Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    f71Var = f71Var3;
                } else {
                    f71Var = f71Var2;
                }
                f71Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                mx7 mx7Var = this.d;
                f6c f6cVar = this.e;
                sf5 sf5Var = this.f;
                wf5Var.e(sf5Var, booleanValue, new kf5(f71Var2, f71Var3, mx7Var, f6cVar, dn4Var, sf5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                f71 f71Var4 = this.b;
                f71Var4.setLoading(false);
                f71 f71Var5 = this.c;
                f71Var5.setLoading(false);
                mx7 mx7Var2 = this.d;
                if (str == null) {
                    mx7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    d51.c0(str);
                    return;
                } else {
                    d51.d0(str, mx7Var2.H, this.e);
                    sf5 sf5Var2 = this.f;
                    if (!sf5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f71Var4.setEnabled(z);
                    if (!sf5Var2.n && !sf5Var2.o) {
                        z2 = true;
                    }
                    f71Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public if5(f71 f71Var, f71 f71Var2, mx7 mx7Var, boolean[] zArr, f6c f6cVar, sf5 sf5Var, boolean[] zArr2) {
        this.b = f71Var;
        this.c = f71Var2;
        this.d = mx7Var;
        this.g = zArr;
        this.e = f6cVar;
        this.f = sf5Var;
        this.h = zArr2;
    }
}

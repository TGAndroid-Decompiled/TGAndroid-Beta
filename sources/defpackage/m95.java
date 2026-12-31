package defpackage;
public final class m95 implements yjf {
    public final byte a = 0;
    public final k61 b;
    public final k61 c;
    public final no7 d;
    public final wue e;
    public final x95 f;
    public final Object g;
    public final Object h;

    public m95(k61 k61Var, k61 k61Var2, aa5 aa5Var, x95 x95Var, no7 no7Var, wue wueVar, ih4 ih4Var) {
        this.b = k61Var;
        this.c = k61Var2;
        this.g = aa5Var;
        this.f = x95Var;
        this.d = no7Var;
        this.e = wueVar;
        this.h = ih4Var;
    }

    @Override
    public final void a(Object obj) {
        k61 k61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                aa5 aa5Var = (aa5) obj3;
                ih4 ih4Var = (ih4) obj2;
                Boolean bool = (Boolean) obj;
                k61 k61Var2 = this.b;
                k61Var2.setEnabled(false);
                k61 k61Var3 = this.c;
                k61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    k61Var = k61Var3;
                } else {
                    k61Var = k61Var2;
                }
                k61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                no7 no7Var = this.d;
                wue wueVar = this.e;
                x95 x95Var = this.f;
                aa5Var.e(x95Var, booleanValue, new o95(k61Var2, k61Var3, no7Var, wueVar, ih4Var, x95Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                k61 k61Var4 = this.b;
                k61Var4.setLoading(false);
                k61 k61Var5 = this.c;
                k61Var5.setLoading(false);
                no7 no7Var2 = this.d;
                if (str == null) {
                    no7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    j41.d0(str);
                    return;
                } else {
                    j41.e0(str, no7Var2.H, this.e);
                    x95 x95Var2 = this.f;
                    if (!x95Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k61Var4.setEnabled(z);
                    if (!x95Var2.n && !x95Var2.o) {
                        z2 = true;
                    }
                    k61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public m95(k61 k61Var, k61 k61Var2, no7 no7Var, boolean[] zArr, wue wueVar, x95 x95Var, boolean[] zArr2) {
        this.b = k61Var;
        this.c = k61Var2;
        this.d = no7Var;
        this.g = zArr;
        this.e = wueVar;
        this.f = x95Var;
        this.h = zArr2;
    }
}

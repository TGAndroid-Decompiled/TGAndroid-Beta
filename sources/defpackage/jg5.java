package defpackage;
public final class jg5 implements qhe {
    public final byte a = 1;
    public final z71 b;
    public final z71 c;
    public final uy7 d;
    public final krd e;
    public final tg5 f;
    public final Object g;
    public final Object h;

    public jg5(z71 z71Var, z71 z71Var2, wg5 wg5Var, tg5 tg5Var, uy7 uy7Var, krd krdVar, jn4 jn4Var) {
        this.b = z71Var;
        this.c = z71Var2;
        this.g = wg5Var;
        this.f = tg5Var;
        this.d = uy7Var;
        this.e = krdVar;
        this.h = jn4Var;
    }

    @Override
    public final void a(Object obj) {
        z71 z71Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                wg5 wg5Var = (wg5) obj3;
                jn4 jn4Var = (jn4) obj2;
                Boolean bool = (Boolean) obj;
                z71 z71Var2 = this.b;
                z71Var2.setEnabled(false);
                z71 z71Var3 = this.c;
                z71Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    z71Var = z71Var3;
                } else {
                    z71Var = z71Var2;
                }
                z71Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                uy7 uy7Var = this.d;
                krd krdVar = this.e;
                tg5 tg5Var = this.f;
                wg5Var.e(tg5Var, booleanValue, new lg5(z71Var2, z71Var3, uy7Var, krdVar, jn4Var, tg5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                z71 z71Var4 = this.b;
                z71Var4.setLoading(false);
                z71 z71Var5 = this.c;
                z71Var5.setLoading(false);
                uy7 uy7Var2 = this.d;
                if (str == null) {
                    uy7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    x51.c0(str);
                    return;
                } else {
                    x51.d0(str, uy7Var2.H, this.e);
                    tg5 tg5Var2 = this.f;
                    if (!tg5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z71Var4.setEnabled(z);
                    if (!tg5Var2.n && !tg5Var2.o) {
                        z2 = true;
                    }
                    z71Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public jg5(z71 z71Var, z71 z71Var2, uy7 uy7Var, boolean[] zArr, krd krdVar, tg5 tg5Var, boolean[] zArr2) {
        this.b = z71Var;
        this.c = z71Var2;
        this.d = uy7Var;
        this.g = zArr;
        this.e = krdVar;
        this.f = tg5Var;
        this.h = zArr2;
    }
}

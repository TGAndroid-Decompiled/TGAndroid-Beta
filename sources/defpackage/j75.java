package defpackage;
public final class j75 implements vhc {
    public final byte a = 1;
    public final o51 b;
    public final o51 c;
    public final fo7 d;
    public final atb e;
    public final t75 f;
    public final Object g;
    public final Object h;

    public j75(o51 o51Var, o51 o51Var2, x75 x75Var, t75 t75Var, fo7 fo7Var, atb atbVar, tg4 tg4Var) {
        this.b = o51Var;
        this.c = o51Var2;
        this.g = x75Var;
        this.f = t75Var;
        this.d = fo7Var;
        this.e = atbVar;
        this.h = tg4Var;
    }

    @Override
    public final void a(Object obj) {
        o51 o51Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                x75 x75Var = (x75) obj3;
                tg4 tg4Var = (tg4) obj2;
                Boolean bool = (Boolean) obj;
                o51 o51Var2 = this.b;
                o51Var2.setEnabled(false);
                o51 o51Var3 = this.c;
                o51Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    o51Var = o51Var3;
                } else {
                    o51Var = o51Var2;
                }
                o51Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                fo7 fo7Var = this.d;
                atb atbVar = this.e;
                t75 t75Var = this.f;
                x75Var.e(t75Var, booleanValue, new l75(o51Var2, o51Var3, fo7Var, atbVar, tg4Var, t75Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o51 o51Var4 = this.b;
                o51Var4.setLoading(false);
                o51 o51Var5 = this.c;
                o51Var5.setLoading(false);
                fo7 fo7Var2 = this.d;
                if (str == null) {
                    fo7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    p31.c0(str);
                    return;
                } else {
                    p31.d0(str, fo7Var2.E, this.e);
                    t75 t75Var2 = this.f;
                    if (!t75Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o51Var4.setEnabled(z);
                    if (!t75Var2.n && !t75Var2.o) {
                        z2 = true;
                    }
                    o51Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public j75(o51 o51Var, o51 o51Var2, fo7 fo7Var, boolean[] zArr, atb atbVar, t75 t75Var, boolean[] zArr2) {
        this.b = o51Var;
        this.c = o51Var2;
        this.d = fo7Var;
        this.g = zArr;
        this.e = atbVar;
        this.f = t75Var;
        this.h = zArr2;
    }
}

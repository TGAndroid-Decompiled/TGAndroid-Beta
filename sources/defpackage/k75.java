package defpackage;
public final class k75 implements shc {
    public final byte a = 1;
    public final o51 b;
    public final o51 c;
    public final fo7 d;
    public final ysb e;
    public final u75 f;
    public final Object g;
    public final Object h;

    public k75(o51 o51Var, o51 o51Var2, y75 y75Var, u75 u75Var, fo7 fo7Var, ysb ysbVar, ug4 ug4Var) {
        this.b = o51Var;
        this.c = o51Var2;
        this.g = y75Var;
        this.f = u75Var;
        this.d = fo7Var;
        this.e = ysbVar;
        this.h = ug4Var;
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
                y75 y75Var = (y75) obj3;
                ug4 ug4Var = (ug4) obj2;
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
                ysb ysbVar = this.e;
                u75 u75Var = this.f;
                y75Var.e(u75Var, booleanValue, new m75(o51Var2, o51Var3, fo7Var, ysbVar, ug4Var, u75Var));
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
                    u75 u75Var2 = this.f;
                    if (!u75Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o51Var4.setEnabled(z);
                    if (!u75Var2.n && !u75Var2.o) {
                        z2 = true;
                    }
                    o51Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public k75(o51 o51Var, o51 o51Var2, fo7 fo7Var, boolean[] zArr, ysb ysbVar, u75 u75Var, boolean[] zArr2) {
        this.b = o51Var;
        this.c = o51Var2;
        this.d = fo7Var;
        this.g = zArr;
        this.e = ysbVar;
        this.f = u75Var;
        this.h = zArr2;
    }
}

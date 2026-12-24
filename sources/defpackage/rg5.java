package defpackage;
public final class rg5 implements kyc {
    public final byte a = 0;
    public final f81 b;
    public final f81 c;
    public final xy7 d;
    public final h8c e;
    public final bh5 f;
    public final Object g;
    public final Object h;

    public rg5(f81 f81Var, f81 f81Var2, fh5 fh5Var, bh5 bh5Var, xy7 xy7Var, h8c h8cVar, qn4 qn4Var) {
        this.b = f81Var;
        this.c = f81Var2;
        this.g = fh5Var;
        this.f = bh5Var;
        this.d = xy7Var;
        this.e = h8cVar;
        this.h = qn4Var;
    }

    @Override
    public final void a(Object obj) {
        f81 f81Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                fh5 fh5Var = (fh5) obj3;
                qn4 qn4Var = (qn4) obj2;
                Boolean bool = (Boolean) obj;
                f81 f81Var2 = this.b;
                f81Var2.setEnabled(false);
                f81 f81Var3 = this.c;
                f81Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    f81Var = f81Var3;
                } else {
                    f81Var = f81Var2;
                }
                f81Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                xy7 xy7Var = this.d;
                h8c h8cVar = this.e;
                bh5 bh5Var = this.f;
                fh5Var.e(bh5Var, booleanValue, new tg5(f81Var2, f81Var3, xy7Var, h8cVar, qn4Var, bh5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                f81 f81Var4 = this.b;
                f81Var4.setLoading(false);
                f81 f81Var5 = this.c;
                f81Var5.setLoading(false);
                xy7 xy7Var2 = this.d;
                if (str == null) {
                    xy7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    d61.c0(str);
                    return;
                } else {
                    d61.d0(str, xy7Var2.H, this.e);
                    bh5 bh5Var2 = this.f;
                    if (!bh5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f81Var4.setEnabled(z);
                    if (!bh5Var2.n && !bh5Var2.o) {
                        z2 = true;
                    }
                    f81Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public rg5(f81 f81Var, f81 f81Var2, xy7 xy7Var, boolean[] zArr, h8c h8cVar, bh5 bh5Var, boolean[] zArr2) {
        this.b = f81Var;
        this.c = f81Var2;
        this.d = xy7Var;
        this.g = zArr;
        this.e = h8cVar;
        this.f = bh5Var;
        this.h = zArr2;
    }
}

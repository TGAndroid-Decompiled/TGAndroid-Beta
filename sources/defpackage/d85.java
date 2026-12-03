package defpackage;
public final class d85 implements pic {
    public final byte a = 0;
    public final a61 b;
    public final a61 c;
    public final uo7 d;
    public final rtb e;
    public final n85 f;
    public final Object g;
    public final Object h;

    public d85(a61 a61Var, a61 a61Var2, r85 r85Var, n85 n85Var, uo7 uo7Var, rtb rtbVar, oh4 oh4Var) {
        this.b = a61Var;
        this.c = a61Var2;
        this.g = r85Var;
        this.f = n85Var;
        this.d = uo7Var;
        this.e = rtbVar;
        this.h = oh4Var;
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
                r85 r85Var = (r85) obj3;
                oh4 oh4Var = (oh4) obj2;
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
                uo7 uo7Var = this.d;
                rtb rtbVar = this.e;
                n85 n85Var = this.f;
                r85Var.e(n85Var, booleanValue, new f85(a61Var2, a61Var3, uo7Var, rtbVar, oh4Var, n85Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                a61 a61Var4 = this.b;
                a61Var4.setLoading(false);
                a61 a61Var5 = this.c;
                a61Var5.setLoading(false);
                uo7 uo7Var2 = this.d;
                if (str == null) {
                    uo7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    b41.c0(str);
                    return;
                } else {
                    b41.d0(str, uo7Var2.E, this.e);
                    n85 n85Var2 = this.f;
                    if (!n85Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a61Var4.setEnabled(z);
                    if (!n85Var2.n && !n85Var2.o) {
                        z2 = true;
                    }
                    a61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public d85(a61 a61Var, a61 a61Var2, uo7 uo7Var, boolean[] zArr, rtb rtbVar, n85 n85Var, boolean[] zArr2) {
        this.b = a61Var;
        this.c = a61Var2;
        this.d = uo7Var;
        this.g = zArr;
        this.e = rtbVar;
        this.f = n85Var;
        this.h = zArr2;
    }
}

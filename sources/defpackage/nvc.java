package defpackage;

import android.text.TextUtils;
public final class nvc implements pic {
    public final byte a;
    public final a61 b;
    public final ky0 c;
    public final rtb d;

    public nvc(a61 a61Var, ky0 ky0Var, rtb rtbVar, byte b) {
        this.a = b;
        this.b = a61Var;
        this.c = ky0Var;
        this.d = rtbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rtb rtbVar = this.d;
        ky0 ky0Var = this.c;
        a61 a61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                a61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new b41(ky0Var.E, rtbVar).f0(str, false);
                    return;
                } else {
                    ky0Var.dismiss();
                    return;
                }
            default:
                a61Var.setLoading(false);
                if (str != null) {
                    new b41(ky0Var.E, rtbVar).f0(str, false);
                    return;
                } else {
                    ky0Var.dismiss();
                    return;
                }
        }
    }
}

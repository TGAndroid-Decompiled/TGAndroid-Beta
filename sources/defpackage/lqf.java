package defpackage;

import android.text.TextUtils;
public final class lqf implements ubf {
    public final byte a;
    public final w61 b;
    public final dz0 c;
    public final ule d;

    public lqf(w61 w61Var, dz0 dz0Var, ule uleVar, byte b) {
        this.a = b;
        this.b = w61Var;
        this.c = dz0Var;
        this.d = uleVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ule uleVar = this.d;
        dz0 dz0Var = this.c;
        w61 w61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                w61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new v41(dz0Var.H, uleVar).f0(str, false);
                    return;
                } else {
                    dz0Var.dismiss();
                    return;
                }
            default:
                w61Var.setLoading(false);
                if (str != null) {
                    new v41(dz0Var.H, uleVar).f0(str, false);
                    return;
                } else {
                    dz0Var.dismiss();
                    return;
                }
        }
    }
}

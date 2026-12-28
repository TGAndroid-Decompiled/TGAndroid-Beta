package defpackage;

import android.text.TextUtils;
public final class rmf implements d8f {
    public final byte a;
    public final v61 b;
    public final dz0 c;
    public final wie d;

    public rmf(v61 v61Var, dz0 dz0Var, wie wieVar, byte b) {
        this.a = b;
        this.b = v61Var;
        this.c = dz0Var;
        this.d = wieVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wie wieVar = this.d;
        dz0 dz0Var = this.c;
        v61 v61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                v61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new u41(dz0Var.H, wieVar).f0(str, false);
                    return;
                } else {
                    dz0Var.dismiss();
                    return;
                }
            default:
                v61Var.setLoading(false);
                if (str != null) {
                    new u41(dz0Var.H, wieVar).f0(str, false);
                    return;
                } else {
                    dz0Var.dismiss();
                    return;
                }
        }
    }
}

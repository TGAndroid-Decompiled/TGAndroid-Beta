package defpackage;

import android.text.TextUtils;
public final class exc implements fkc {
    public final byte a;
    public final b61 b;
    public final ly0 c;
    public final hvb d;

    public exc(b61 b61Var, ly0 ly0Var, hvb hvbVar, byte b) {
        this.a = b;
        this.b = b61Var;
        this.c = ly0Var;
        this.d = hvbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hvb hvbVar = this.d;
        ly0 ly0Var = this.c;
        b61 b61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                b61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new c41(ly0Var.E, hvbVar).f0(str, false);
                    return;
                } else {
                    ly0Var.dismiss();
                    return;
                }
            default:
                b61Var.setLoading(false);
                if (str != null) {
                    new c41(ly0Var.E, hvbVar).f0(str, false);
                    return;
                } else {
                    ly0Var.dismiss();
                    return;
                }
        }
    }
}

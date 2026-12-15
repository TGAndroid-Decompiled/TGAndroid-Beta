package defpackage;

import android.text.TextUtils;
public final class ozc implements qmc {
    public final byte a;
    public final o61 b;
    public final vy0 c;
    public final rxb d;

    public ozc(o61 o61Var, vy0 vy0Var, rxb rxbVar, byte b) {
        this.a = b;
        this.b = o61Var;
        this.c = vy0Var;
        this.d = rxbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rxb rxbVar = this.d;
        vy0 vy0Var = this.c;
        o61 o61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new m41(vy0Var.E, rxbVar).f0(str, false);
                    return;
                } else {
                    vy0Var.dismiss();
                    return;
                }
            default:
                o61Var.setLoading(false);
                if (str != null) {
                    new m41(vy0Var.E, rxbVar).f0(str, false);
                    return;
                } else {
                    vy0Var.dismiss();
                    return;
                }
        }
    }
}

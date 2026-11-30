package defpackage;

import android.text.TextUtils;
public final class otc implements ngc {
    public final byte a;
    public final d51 b;
    public final nx0 c;
    public final trb d;

    public otc(d51 d51Var, nx0 nx0Var, trb trbVar, byte b) {
        this.a = b;
        this.b = d51Var;
        this.c = nx0Var;
        this.d = trbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        trb trbVar = this.d;
        nx0 nx0Var = this.c;
        d51 d51Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                d51Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new e31(nx0Var.F, trbVar).f0(str, false);
                    return;
                } else {
                    nx0Var.dismiss();
                    return;
                }
            default:
                d51Var.setLoading(false);
                if (str != null) {
                    new e31(nx0Var.F, trbVar).f0(str, false);
                    return;
                } else {
                    nx0Var.dismiss();
                    return;
                }
        }
    }
}

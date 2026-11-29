package defpackage;

import android.text.TextUtils;
public final class ksc implements rfc {
    public final byte a;
    public final c61 b;
    public final my0 c;
    public final wqb d;

    public ksc(c61 c61Var, my0 my0Var, wqb wqbVar, byte b) {
        this.a = b;
        this.b = c61Var;
        this.c = my0Var;
        this.d = wqbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wqb wqbVar = this.d;
        my0 my0Var = this.c;
        c61 c61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                c61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new d41(my0Var.F, wqbVar).f0(str, false);
                    return;
                } else {
                    my0Var.dismiss();
                    return;
                }
            default:
                c61Var.setLoading(false);
                if (str != null) {
                    new d41(my0Var.F, wqbVar).f0(str, false);
                    return;
                } else {
                    my0Var.dismiss();
                    return;
                }
        }
    }
}

package defpackage;

import android.text.TextUtils;
public final class asc implements gfc {
    public final byte a;
    public final d51 b;
    public final nx0 c;
    public final kqb d;

    public asc(d51 d51Var, nx0 nx0Var, kqb kqbVar, byte b) {
        this.a = b;
        this.b = d51Var;
        this.c = nx0Var;
        this.d = kqbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kqb kqbVar = this.d;
        nx0 nx0Var = this.c;
        d51 d51Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                d51Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new e31(nx0Var.F, kqbVar).f0(str, false);
                    return;
                } else {
                    nx0Var.dismiss();
                    return;
                }
            default:
                d51Var.setLoading(false);
                if (str != null) {
                    new e31(nx0Var.F, kqbVar).f0(str, false);
                    return;
                } else {
                    nx0Var.dismiss();
                    return;
                }
        }
    }
}

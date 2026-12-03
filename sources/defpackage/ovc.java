package defpackage;

import android.text.TextUtils;
public final class ovc implements qic {
    public final byte a;
    public final b61 b;
    public final ly0 c;
    public final stb d;

    public ovc(b61 b61Var, ly0 ly0Var, stb stbVar, byte b) {
        this.a = b;
        this.b = b61Var;
        this.c = ly0Var;
        this.d = stbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        stb stbVar = this.d;
        ly0 ly0Var = this.c;
        b61 b61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                b61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new c41(ly0Var.E, stbVar).f0(str, false);
                    return;
                } else {
                    ly0Var.dismiss();
                    return;
                }
            default:
                b61Var.setLoading(false);
                if (str != null) {
                    new c41(ly0Var.E, stbVar).f0(str, false);
                    return;
                } else {
                    ly0Var.dismiss();
                    return;
                }
        }
    }
}

package defpackage;

import android.text.TextUtils;
public final class ruc implements shc {
    public final byte a;
    public final o51 b;
    public final yx0 c;
    public final ysb d;

    public ruc(o51 o51Var, yx0 yx0Var, ysb ysbVar, byte b) {
        this.a = b;
        this.b = o51Var;
        this.c = yx0Var;
        this.d = ysbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ysb ysbVar = this.d;
        yx0 yx0Var = this.c;
        o51 o51Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o51Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new p31(yx0Var.E, ysbVar).f0(str, false);
                    return;
                } else {
                    yx0Var.dismiss();
                    return;
                }
            default:
                o51Var.setLoading(false);
                if (str != null) {
                    new p31(yx0Var.E, ysbVar).f0(str, false);
                    return;
                } else {
                    yx0Var.dismiss();
                    return;
                }
        }
    }
}

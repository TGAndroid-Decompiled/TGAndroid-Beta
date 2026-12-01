package defpackage;

import android.text.TextUtils;
public final class tuc implements vhc {
    public final byte a;
    public final o51 b;
    public final yx0 c;
    public final atb d;

    public tuc(o51 o51Var, yx0 yx0Var, atb atbVar, byte b) {
        this.a = b;
        this.b = o51Var;
        this.c = yx0Var;
        this.d = atbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        atb atbVar = this.d;
        yx0 yx0Var = this.c;
        o51 o51Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o51Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new p31(yx0Var.E, atbVar).f0(str, false);
                    return;
                } else {
                    yx0Var.dismiss();
                    return;
                }
            default:
                o51Var.setLoading(false);
                if (str != null) {
                    new p31(yx0Var.E, atbVar).f0(str, false);
                    return;
                } else {
                    yx0Var.dismiss();
                    return;
                }
        }
    }
}

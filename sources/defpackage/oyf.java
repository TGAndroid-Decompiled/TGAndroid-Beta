package defpackage;

import android.text.TextUtils;
public final class oyf implements yjf {
    public final byte a;
    public final k61 b;
    public final sy0 c;
    public final wue d;

    public oyf(k61 k61Var, sy0 sy0Var, wue wueVar, byte b) {
        this.a = b;
        this.b = k61Var;
        this.c = sy0Var;
        this.d = wueVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wue wueVar = this.d;
        sy0 sy0Var = this.c;
        k61 k61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                k61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new j41(sy0Var.H, wueVar).g0(str, false);
                    return;
                } else {
                    sy0Var.dismiss();
                    return;
                }
            default:
                k61Var.setLoading(false);
                if (str != null) {
                    new j41(sy0Var.H, wueVar).g0(str, false);
                    return;
                } else {
                    sy0Var.dismiss();
                    return;
                }
        }
    }
}

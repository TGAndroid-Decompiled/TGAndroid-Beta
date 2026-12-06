package defpackage;

import android.text.TextUtils;
public final class lxc implements mkc {
    public final byte a;
    public final g61 b;
    public final qy0 c;
    public final nvb d;

    public lxc(g61 g61Var, qy0 qy0Var, nvb nvbVar, byte b) {
        this.a = b;
        this.b = g61Var;
        this.c = qy0Var;
        this.d = nvbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nvb nvbVar = this.d;
        qy0 qy0Var = this.c;
        g61 g61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                g61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new h41(qy0Var.E, nvbVar).f0(str, false);
                    return;
                } else {
                    qy0Var.dismiss();
                    return;
                }
            default:
                g61Var.setLoading(false);
                if (str != null) {
                    new h41(qy0Var.E, nvbVar).f0(str, false);
                    return;
                } else {
                    qy0Var.dismiss();
                    return;
                }
        }
    }
}

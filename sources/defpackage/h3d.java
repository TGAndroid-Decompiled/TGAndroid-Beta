package defpackage;

import android.text.TextUtils;
public final class h3d implements cqc {
    public final byte a;
    public final l61 b;
    public final ry0 c;
    public final k0c d;

    public h3d(l61 l61Var, ry0 ry0Var, k0c k0cVar, byte b) {
        this.a = b;
        this.b = l61Var;
        this.c = ry0Var;
        this.d = k0cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k0c k0cVar = this.d;
        ry0 ry0Var = this.c;
        l61 l61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                l61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new j41(ry0Var.E, k0cVar).f0(str, false);
                    return;
                } else {
                    ry0Var.dismiss();
                    return;
                }
            default:
                l61Var.setLoading(false);
                if (str != null) {
                    new j41(ry0Var.E, k0cVar).f0(str, false);
                    return;
                } else {
                    ry0Var.dismiss();
                    return;
                }
        }
    }
}

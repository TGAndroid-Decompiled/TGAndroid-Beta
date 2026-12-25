package defpackage;

import android.text.TextUtils;
public final class nbd implements cxc {
    public final byte a;
    public final d81 b;
    public final h01 c;
    public final z6c d;

    public nbd(d81 d81Var, h01 h01Var, z6c z6cVar, byte b) {
        this.a = b;
        this.b = d81Var;
        this.c = h01Var;
        this.d = z6cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        z6c z6cVar = this.d;
        h01 h01Var = this.c;
        d81 d81Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                d81Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new b61(h01Var.H, z6cVar).f0(str, false);
                    return;
                } else {
                    h01Var.dismiss();
                    return;
                }
            default:
                d81Var.setLoading(false);
                if (str != null) {
                    new b61(h01Var.H, z6cVar).f0(str, false);
                    return;
                } else {
                    h01Var.dismiss();
                    return;
                }
        }
    }
}

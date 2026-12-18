package defpackage;

import android.text.TextUtils;
public final class kad implements yvc {
    public final byte a;
    public final f71 b;
    public final jz0 c;
    public final f6c d;

    public kad(f71 f71Var, jz0 jz0Var, f6c f6cVar, byte b) {
        this.a = b;
        this.b = f71Var;
        this.c = jz0Var;
        this.d = f6cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        f6c f6cVar = this.d;
        jz0 jz0Var = this.c;
        f71 f71Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                f71Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new d51(jz0Var.H, f6cVar).f0(str, false);
                    return;
                } else {
                    jz0Var.dismiss();
                    return;
                }
            default:
                f71Var.setLoading(false);
                if (str != null) {
                    new d51(jz0Var.H, f6cVar).f0(str, false);
                    return;
                } else {
                    jz0Var.dismiss();
                    return;
                }
        }
    }
}

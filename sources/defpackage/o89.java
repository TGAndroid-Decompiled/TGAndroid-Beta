package defpackage;

import android.text.TextUtils;
public final class o89 implements d8f {
    public final byte a;
    public final w89 b;
    public final String c;

    public o89(w89 w89Var, String str, byte b) {
        this.a = b;
        this.b = w89Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        w89 w89Var = this.b;
        f79 f79Var = (f79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(w89Var.d, str)) {
                    if (w89Var.x0 == null) {
                        z = true;
                    }
                    w89Var.x0 = f79Var;
                    if (!w89Var.z0) {
                        if (z) {
                            w89Var.w0.a(f79Var);
                            w89Var.invalidate();
                            return;
                        }
                        w89Var.i1(f79Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(w89Var.e, str)) {
                    w89Var.y0 = f79Var;
                    if (w89Var.z0 && w89Var.A0 && w89Var.E0) {
                        w89Var.E0 = false;
                        w89Var.D0 = System.currentTimeMillis() + 60000;
                        w89Var.F2 = -1;
                    }
                    if (w89Var.z0) {
                        w89Var.i1(f79Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

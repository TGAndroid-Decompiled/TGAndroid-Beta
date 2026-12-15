package defpackage;

import android.text.TextUtils;
public final class b99 implements xmc {
    public final byte a;
    public final j99 b;
    public final String c;

    public b99(j99 j99Var, String str, byte b) {
        this.a = b;
        this.b = j99Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        j99 j99Var = this.b;
        u79 u79Var = (u79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(j99Var.d, str)) {
                    if (j99Var.u0 == null) {
                        z = true;
                    }
                    j99Var.u0 = u79Var;
                    if (!j99Var.w0) {
                        if (z) {
                            j99Var.t0.a(u79Var);
                            j99Var.invalidate();
                            return;
                        }
                        j99Var.i1(u79Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(j99Var.e, str)) {
                    j99Var.v0 = u79Var;
                    if (j99Var.w0 && j99Var.x0 && j99Var.B0) {
                        j99Var.B0 = false;
                        j99Var.A0 = System.currentTimeMillis() + 60000;
                        j99Var.C2 = -1;
                    }
                    if (j99Var.w0) {
                        j99Var.i1(u79Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

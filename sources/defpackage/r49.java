package defpackage;

import android.text.TextUtils;
public final class r49 implements vhc {
    public final byte a;
    public final z49 b;
    public final String c;

    public r49(z49 z49Var, String str, byte b) {
        this.a = b;
        this.b = z49Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        z49 z49Var = this.b;
        j39 j39Var = (j39) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(z49Var.d, str)) {
                    if (z49Var.u0 == null) {
                        z = true;
                    }
                    z49Var.u0 = j39Var;
                    if (!z49Var.w0) {
                        if (z) {
                            z49Var.t0.a(j39Var);
                            z49Var.invalidate();
                            return;
                        }
                        z49Var.i1(j39Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(z49Var.e, str)) {
                    z49Var.v0 = j39Var;
                    if (z49Var.w0 && z49Var.x0 && z49Var.B0) {
                        z49Var.B0 = false;
                        z49Var.A0 = System.currentTimeMillis() + 60000;
                        z49Var.C2 = -1;
                    }
                    if (z49Var.w0) {
                        z49Var.i1(j39Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

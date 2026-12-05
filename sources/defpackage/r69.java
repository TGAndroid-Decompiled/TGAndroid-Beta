package defpackage;

import android.text.TextUtils;
public final class r69 implements fkc {
    public final byte a;
    public final z69 b;
    public final String c;

    public r69(z69 z69Var, String str, byte b) {
        this.a = b;
        this.b = z69Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        z69 z69Var = this.b;
        k59 k59Var = (k59) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(z69Var.d, str)) {
                    if (z69Var.u0 == null) {
                        z = true;
                    }
                    z69Var.u0 = k59Var;
                    if (!z69Var.w0) {
                        if (z) {
                            z69Var.t0.a(k59Var);
                            z69Var.invalidate();
                            return;
                        }
                        z69Var.i1(k59Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(z69Var.e, str)) {
                    z69Var.v0 = k59Var;
                    if (z69Var.w0 && z69Var.x0 && z69Var.B0) {
                        z69Var.B0 = false;
                        z69Var.A0 = System.currentTimeMillis() + 60000;
                        z69Var.C2 = -1;
                    }
                    if (z69Var.w0) {
                        z69Var.i1(k59Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

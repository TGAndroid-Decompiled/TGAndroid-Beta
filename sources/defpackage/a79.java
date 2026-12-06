package defpackage;

import android.text.TextUtils;
public final class a79 implements mkc {
    public final byte a;
    public final i79 b;
    public final String c;

    public a79(i79 i79Var, String str, byte b) {
        this.a = b;
        this.b = i79Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        i79 i79Var = this.b;
        t59 t59Var = (t59) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(i79Var.d, str)) {
                    if (i79Var.u0 == null) {
                        z = true;
                    }
                    i79Var.u0 = t59Var;
                    if (!i79Var.w0) {
                        if (z) {
                            i79Var.t0.a(t59Var);
                            i79Var.invalidate();
                            return;
                        }
                        i79Var.i1(t59Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(i79Var.e, str)) {
                    i79Var.v0 = t59Var;
                    if (i79Var.w0 && i79Var.x0 && i79Var.B0) {
                        i79Var.B0 = false;
                        i79Var.A0 = System.currentTimeMillis() + 60000;
                        i79Var.C2 = -1;
                    }
                    if (i79Var.w0) {
                        i79Var.i1(t59Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

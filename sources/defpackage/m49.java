package defpackage;

import android.text.TextUtils;
public final class m49 implements phc {
    public final byte a;
    public final u49 b;
    public final String c;

    public m49(u49 u49Var, String str, byte b) {
        this.a = b;
        this.b = u49Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        u49 u49Var = this.b;
        f39 f39Var = (f39) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(u49Var.d, str)) {
                    if (u49Var.u0 == null) {
                        z = true;
                    }
                    u49Var.u0 = f39Var;
                    if (!u49Var.w0) {
                        if (z) {
                            u49Var.t0.a(f39Var);
                            u49Var.invalidate();
                            return;
                        }
                        u49Var.i1(f39Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(u49Var.e, str)) {
                    u49Var.v0 = f39Var;
                    if (u49Var.w0 && u49Var.x0 && u49Var.B0) {
                        u49Var.B0 = false;
                        u49Var.A0 = System.currentTimeMillis() + 60000;
                        u49Var.C2 = -1;
                    }
                    if (u49Var.w0) {
                        u49Var.i1(f39Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

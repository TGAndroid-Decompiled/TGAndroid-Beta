package defpackage;

import android.text.TextUtils;
public final class e99 implements cnc {
    public final byte a;
    public final m99 b;
    public final String c;

    public e99(m99 m99Var, String str, byte b) {
        this.a = b;
        this.b = m99Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        m99 m99Var = this.b;
        x79 x79Var = (x79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(m99Var.d, str)) {
                    if (m99Var.u0 == null) {
                        z = true;
                    }
                    m99Var.u0 = x79Var;
                    if (!m99Var.w0) {
                        if (z) {
                            m99Var.t0.a(x79Var);
                            m99Var.invalidate();
                            return;
                        }
                        m99Var.i1(x79Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(m99Var.e, str)) {
                    m99Var.v0 = x79Var;
                    if (m99Var.w0 && m99Var.x0 && m99Var.B0) {
                        m99Var.B0 = false;
                        m99Var.A0 = System.currentTimeMillis() + 60000;
                        m99Var.C2 = -1;
                    }
                    if (m99Var.w0) {
                        m99Var.i1(x79Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

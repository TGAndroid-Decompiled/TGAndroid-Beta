package defpackage;

import android.view.View;
public final class bc6 implements View.OnClickListener {
    public final byte a;
    public final jc6 b;

    public bc6(jc6 jc6Var, byte b) {
        this.a = b;
        this.b = jc6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jc6 jc6Var = this.b;
        switch (b) {
            case 0:
                m8 m8Var = jc6Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                jc6Var.r.c();
                return;
            case 1:
                jc6Var.g();
                return;
            case 2:
                m8 m8Var2 = jc6Var.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                jc6Var.d();
                return;
            default:
                jc6Var.r.i();
                return;
        }
    }
}

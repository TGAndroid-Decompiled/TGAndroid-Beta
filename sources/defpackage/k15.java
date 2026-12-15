package defpackage;

import android.view.View;
public final class k15 implements View.OnClickListener {
    public final byte a;
    public final m15 b;

    public k15(m15 m15Var, byte b) {
        this.a = b;
        this.b = m15Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                m15Var.c(null);
                return;
            default:
                m15Var.d();
                return;
        }
    }
}

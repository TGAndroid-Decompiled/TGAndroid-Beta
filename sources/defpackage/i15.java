package defpackage;

import android.view.View;
public final class i15 implements View.OnClickListener {
    public final byte a;
    public final m15 b;
    public final Runnable c;

    public i15(m15 m15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = m15Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                m15Var.c(runnable);
                return;
            default:
                m15Var.c(runnable);
                return;
        }
    }
}

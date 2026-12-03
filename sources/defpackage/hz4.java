package defpackage;

import android.view.View;
public final class hz4 implements View.OnClickListener {
    public final byte a;
    public final jz4 b;

    public hz4(jz4 jz4Var, byte b) {
        this.a = b;
        this.b = jz4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                jz4Var.c(null);
                return;
            default:
                jz4Var.d();
                return;
        }
    }
}

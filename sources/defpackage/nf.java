package defpackage;

import android.view.View;
public final class nf implements View.OnClickListener {
    public final byte a;
    public final hl2 b;

    public nf(hl2 hl2Var, byte b) {
        this.a = b;
        this.b = hl2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hl2 hl2Var = this.b;
        switch (b) {
            case 0:
                hl2Var.c(!hl2Var.b(), true);
                return;
            case 1:
                hl2Var.c(!hl2Var.b(), true);
                return;
            case 2:
                hl2Var.c(!hl2Var.b(), true);
                return;
            case 3:
                hl2Var.c(!hl2Var.b(), true);
                return;
            case 4:
                hl2Var.c(!hl2Var.b(), true);
                return;
            default:
                hl2Var.c(!hl2Var.b(), true);
                return;
        }
    }
}

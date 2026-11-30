package defpackage;

import android.view.View;
public final class pd implements View.OnClickListener {
    public final byte a;
    public final bh2 b;

    public pd(bh2 bh2Var, byte b) {
        this.a = b;
        this.b = bh2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bh2 bh2Var = this.b;
        switch (b) {
            case 0:
                bh2Var.c(!bh2Var.b(), true);
                return;
            case 1:
                bh2Var.c(!bh2Var.b(), true);
                return;
            case 2:
                bh2Var.c(!bh2Var.b(), true);
                return;
            case 3:
                bh2Var.c(!bh2Var.b(), true);
                return;
            case 4:
                bh2Var.c(!bh2Var.b(), true);
                return;
            default:
                bh2Var.c(!bh2Var.b(), true);
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class uw4 implements View.OnClickListener {
    public final byte a;
    public final ww4 b;

    public uw4(ww4 ww4Var, byte b) {
        this.a = b;
        this.b = ww4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                ww4Var.c(null);
                return;
            default:
                ww4Var.d();
                return;
        }
    }
}

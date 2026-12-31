package defpackage;

import android.view.View;
public final class bz6 implements View.OnClickListener {
    public final byte a;
    public final lz6 b;

    public bz6(lz6 lz6Var, byte b) {
        this.a = b;
        this.b = lz6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lz6 lz6Var = this.b;
        switch (b) {
            case 0:
                lz6Var.dismiss();
                return;
            default:
                if (lz6Var.r.g()) {
                    lz6Var.f.getClass();
                    zz6.j(2);
                }
                lz6Var.dismiss();
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class iz6 implements View.OnClickListener {
    public final byte a;
    public final sz6 b;

    public iz6(sz6 sz6Var, byte b) {
        this.a = b;
        this.b = sz6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sz6 sz6Var = this.b;
        switch (b) {
            case 0:
                sz6Var.dismiss();
                return;
            default:
                if (sz6Var.r.g()) {
                    sz6Var.f.getClass();
                    h07.j(2);
                }
                sz6Var.dismiss();
                return;
        }
    }
}

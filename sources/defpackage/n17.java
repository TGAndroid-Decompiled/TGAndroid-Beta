package defpackage;

import android.view.View;
public final class n17 implements View.OnClickListener {
    public final byte a;
    public final x17 b;

    public n17(x17 x17Var, byte b) {
        this.a = b;
        this.b = x17Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        x17 x17Var = this.b;
        switch (b) {
            case 0:
                x17Var.dismiss();
                return;
            default:
                if (x17Var.r.g()) {
                    x17Var.f.getClass();
                    l27.j(2);
                }
                x17Var.dismiss();
                return;
        }
    }
}

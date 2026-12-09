package defpackage;

import android.view.View;
public final class f17 implements View.OnClickListener {
    public final byte a;
    public final p17 b;

    public f17(p17 p17Var, byte b) {
        this.a = b;
        this.b = p17Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        p17 p17Var = this.b;
        switch (b) {
            case 0:
                p17Var.dismiss();
                return;
            default:
                if (p17Var.r.g()) {
                    p17Var.f.getClass();
                    d27.j(2);
                }
                p17Var.dismiss();
                return;
        }
    }
}

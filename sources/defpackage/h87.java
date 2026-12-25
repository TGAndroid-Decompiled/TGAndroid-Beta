package defpackage;

import android.view.View;
public final class h87 implements View.OnClickListener {
    public final byte a;
    public final r87 b;

    public h87(r87 r87Var, byte b) {
        this.a = b;
        this.b = r87Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        r87 r87Var = this.b;
        switch (b) {
            case 0:
                r87Var.dismiss();
                return;
            default:
                if (r87Var.r.g()) {
                    r87Var.f.getClass();
                    g97.j(2);
                }
                r87Var.dismiss();
                return;
        }
    }
}

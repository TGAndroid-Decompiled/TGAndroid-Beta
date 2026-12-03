package defpackage;

import android.view.View;
public final class jz6 implements View.OnClickListener {
    public final byte a;
    public final tz6 b;

    public jz6(tz6 tz6Var, byte b) {
        this.a = b;
        this.b = tz6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tz6 tz6Var = this.b;
        switch (b) {
            case 0:
                tz6Var.dismiss();
                return;
            default:
                if (tz6Var.r.g()) {
                    tz6Var.f.getClass();
                    i07.j(2);
                }
                tz6Var.dismiss();
                return;
        }
    }
}

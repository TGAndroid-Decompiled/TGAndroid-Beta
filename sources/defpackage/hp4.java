package defpackage;

import android.view.View;
public final class hp4 implements View.OnClickListener {
    public final byte a;
    public final rp4 b;

    public hp4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rp4 rp4Var = this.b;
        switch (b) {
            case 0:
                rp4Var.f();
                return;
            case 1:
                rp4Var.f();
                return;
            default:
                rp4Var.f();
                return;
        }
    }
}

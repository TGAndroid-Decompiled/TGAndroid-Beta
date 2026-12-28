package defpackage;

import android.view.View;
public final class rq4 implements View.OnClickListener {
    public final byte a;
    public final br4 b;

    public rq4(br4 br4Var, byte b) {
        this.a = b;
        this.b = br4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        br4 br4Var = this.b;
        switch (b) {
            case 0:
                br4Var.f();
                return;
            case 1:
                br4Var.f();
                return;
            default:
                br4Var.f();
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class jp7 implements View.OnClickListener {
    public final byte a;
    public final hq7 b;

    public jp7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.e1();
                return;
            default:
                hq7Var.finishPreviewFragment();
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class pp7 implements View.OnClickListener {
    public final byte a;
    public final rq7 b;

    public pp7(rq7 rq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.k1();
                return;
            default:
                rq7Var.finishPreviewFragment();
                return;
        }
    }
}

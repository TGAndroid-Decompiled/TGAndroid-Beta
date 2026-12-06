package defpackage;

import android.view.View;
public final class pq7 implements View.OnClickListener {
    public final byte a;
    public final rr7 b;

    public pq7(rr7 rr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.d1();
                return;
            default:
                rr7Var.finishPreviewFragment();
                return;
        }
    }
}

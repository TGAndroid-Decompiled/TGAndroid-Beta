package defpackage;

import android.view.View;
public final class kr7 implements View.OnClickListener {
    public final byte a;
    public final ms7 b;

    public kr7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.h1();
                return;
            default:
                ms7Var.finishPreviewFragment();
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class vt7 implements View.OnClickListener {
    public final byte a;
    public final xu7 b;

    public vt7(xu7 xu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.k1();
                return;
            default:
                xu7Var.finishPreviewFragment();
                return;
        }
    }
}

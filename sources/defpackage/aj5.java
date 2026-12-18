package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class aj5 extends Paint {
    public final rk5 a;

    public aj5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override
    public final void setAlpha(int i) {
        super.setAlpha(i);
        ViewGroup viewGroup = this.a.b;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}

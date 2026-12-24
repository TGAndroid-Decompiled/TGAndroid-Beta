package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class hk5 extends Paint {
    public final yl5 a;

    public hk5(yl5 yl5Var) {
        this.a = yl5Var;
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

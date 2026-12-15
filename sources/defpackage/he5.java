package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class he5 extends Paint {
    public final xf5 a;

    public he5(xf5 xf5Var) {
        this.a = xf5Var;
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

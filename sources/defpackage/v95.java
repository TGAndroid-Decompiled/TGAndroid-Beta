package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class v95 extends Paint {
    public final lb5 a;

    public v95(lb5 lb5Var) {
        this.a = lb5Var;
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

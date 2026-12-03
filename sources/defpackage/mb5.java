package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class mb5 extends Paint {
    public final dd5 a;

    public mb5(dd5 dd5Var) {
        this.a = dd5Var;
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

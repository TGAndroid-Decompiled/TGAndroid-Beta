package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class nb5 extends Paint {
    public final ed5 a;

    public nb5(ed5 ed5Var) {
        this.a = ed5Var;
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

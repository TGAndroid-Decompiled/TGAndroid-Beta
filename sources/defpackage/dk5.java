package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class dk5 extends Paint {
    public final ul5 a;

    public dk5(ul5 ul5Var) {
        this.a = ul5Var;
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

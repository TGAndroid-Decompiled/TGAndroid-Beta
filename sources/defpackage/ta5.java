package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class ta5 extends Paint {
    public final jc5 a;

    public ta5(jc5 jc5Var) {
        this.a = jc5Var;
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

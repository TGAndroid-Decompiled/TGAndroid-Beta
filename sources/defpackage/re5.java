package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class re5 extends Paint {
    public final jg5 a;

    public re5(jg5 jg5Var) {
        this.a = jg5Var;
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

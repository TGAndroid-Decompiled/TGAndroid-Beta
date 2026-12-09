package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class hd5 extends Paint {
    public final xe5 a;

    public hd5(xe5 xe5Var) {
        this.a = xe5Var;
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

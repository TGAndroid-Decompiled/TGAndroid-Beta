package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class ee5 extends Paint {
    public final uf5 a;

    public ee5(uf5 uf5Var) {
        this.a = uf5Var;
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

package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class fe5 extends Paint {
    public final vf5 a;

    public fe5(vf5 vf5Var) {
        this.a = vf5Var;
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

package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class cc5 extends Paint {
    public final td5 a;

    public cc5(td5 td5Var) {
        this.a = td5Var;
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

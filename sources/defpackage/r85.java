package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class r85 extends Paint {
    public final ha5 a;

    public r85(ha5 ha5Var) {
        this.a = ha5Var;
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

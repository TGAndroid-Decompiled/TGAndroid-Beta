package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class ce5 extends Paint {
    public final sf5 a;

    public ce5(sf5 sf5Var) {
        this.a = sf5Var;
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

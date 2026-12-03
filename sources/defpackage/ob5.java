package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class ob5 extends Paint {
    public final fd5 a;

    public ob5(fd5 fd5Var) {
        this.a = fd5Var;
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

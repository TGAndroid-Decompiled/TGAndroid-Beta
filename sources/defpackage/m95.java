package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
public final class m95 extends Paint {
    public final db5 a;

    public m95(db5 db5Var) {
        this.a = db5Var;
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

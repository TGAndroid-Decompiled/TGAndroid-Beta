package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class lu9 extends ViewOutlineProvider {
    public final vu9 a;

    public lu9(vu9 vu9Var) {
        this.a = vu9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * hl.M(12.0f));
    }
}

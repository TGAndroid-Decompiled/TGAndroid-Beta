package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class ky9 extends ViewOutlineProvider {
    public final uy9 a;

    public ky9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * am.M(12.0f));
    }
}

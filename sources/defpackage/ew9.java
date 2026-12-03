package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class ew9 extends ViewOutlineProvider {
    public final ow9 a;

    public ew9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * pl.M(12.0f));
    }
}

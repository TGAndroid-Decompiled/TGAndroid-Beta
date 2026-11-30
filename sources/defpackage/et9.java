package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class et9 extends ViewOutlineProvider {
    public final ot9 a;

    public et9(ot9 ot9Var) {
        this.a = ot9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * gl.M(12.0f));
    }
}

package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class dw9 extends ViewOutlineProvider {
    public final nw9 a;

    public dw9(nw9 nw9Var) {
        this.a = nw9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * ol.M(12.0f));
    }
}

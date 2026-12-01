package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class nv9 extends ViewOutlineProvider {
    public final xv9 a;

    public nv9(xv9 xv9Var) {
        this.a = xv9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * gl.M(12.0f));
    }
}

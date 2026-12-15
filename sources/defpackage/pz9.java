package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class pz9 extends ViewOutlineProvider {
    public final zz9 a;

    public pz9(zz9 zz9Var) {
        this.a = zz9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * bm.M(12.0f));
    }
}

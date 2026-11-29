package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class mt9 extends ViewOutlineProvider {
    public final wt9 a;

    public mt9(wt9 wt9Var) {
        this.a = wt9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * hm.L(12.0f));
    }
}

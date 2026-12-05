package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class mx9 extends ViewOutlineProvider {
    public final wx9 a;

    public mx9(wx9 wx9Var) {
        this.a = wx9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * pl.M(12.0f));
    }
}

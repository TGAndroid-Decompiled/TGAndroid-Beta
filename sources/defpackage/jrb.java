package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class jrb extends rrb {
    public final prb Q;

    public jrb(prb prbVar, Context context, f6c f6cVar, frb frbVar) {
        super(context, f6cVar, frbVar);
        this.Q = prbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        prb prbVar = this.Q;
        og5 og5Var = prbVar.H;
        float y = getY();
        FrameLayout frameLayout = prbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        og5Var.setTranslationY((Math.min(cm.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        prb prbVar = this.Q;
        og5 og5Var = prbVar.H;
        float y = getY();
        FrameLayout frameLayout = prbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        og5Var.setTranslationY((Math.min(cm.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class rhb extends zhb {
    public final xhb Q;

    public rhb(xhb xhbVar, Context context, wie wieVar, ohb ohbVar) {
        super(context, wieVar, ohbVar);
        this.Q = xhbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        xhb xhbVar = this.Q;
        id5 id5Var = xhbVar.H;
        float y = getY();
        FrameLayout frameLayout = xhbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        id5Var.setTranslationY((Math.min(nm.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        xhb xhbVar = this.Q;
        id5 id5Var = xhbVar.H;
        float y = getY();
        FrameLayout frameLayout = xhbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        id5Var.setTranslationY((Math.min(nm.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

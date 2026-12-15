package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class rjb extends akb {
    public final xjb N;

    public rjb(xjb xjbVar, Context context, cyb cybVar, ojb ojbVar) {
        super(context, cybVar, ojbVar);
        this.N = xjbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        xjb xjbVar = this.N;
        yb5 yb5Var = xjbVar.E;
        float y = getY();
        FrameLayout frameLayout = xjbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        yb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        xjb xjbVar = this.N;
        yb5 yb5Var = xjbVar.E;
        float y = getY();
        FrameLayout frameLayout = xjbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        yb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

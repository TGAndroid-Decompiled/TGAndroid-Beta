package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class mjb extends vjb {
    public final sjb N;

    public mjb(sjb sjbVar, Context context, yxb yxbVar, jjb jjbVar) {
        super(context, yxbVar, jjbVar);
        this.N = sjbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        sjb sjbVar = this.N;
        ub5 ub5Var = sjbVar.E;
        float y = getY();
        FrameLayout frameLayout = sjbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        ub5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        sjb sjbVar = this.N;
        ub5 ub5Var = sjbVar.E;
        float y = getY();
        FrameLayout frameLayout = sjbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        ub5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

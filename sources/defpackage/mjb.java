package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class mjb extends ujb {
    public final sjb Q;

    public mjb(sjb sjbVar, Context context, ule uleVar, jjb jjbVar) {
        super(context, uleVar, jjbVar);
        this.Q = sjbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        sjb sjbVar = this.Q;
        kd5 kd5Var = sjbVar.H;
        float y = getY();
        FrameLayout frameLayout = sjbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        kd5Var.setTranslationY((Math.min(nm.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        sjb sjbVar = this.Q;
        kd5 kd5Var = sjbVar.H;
        float y = getY();
        FrameLayout frameLayout = sjbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        kd5Var.setTranslationY((Math.min(nm.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

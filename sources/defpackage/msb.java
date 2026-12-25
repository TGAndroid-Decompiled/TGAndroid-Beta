package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class msb extends vsb {
    public final ssb Q;

    public msb(ssb ssbVar, Context context, z6c z6cVar, jsb jsbVar) {
        super(context, z6cVar, jsbVar);
        this.Q = ssbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        ssb ssbVar = this.Q;
        rh5 rh5Var = ssbVar.H;
        float y = getY();
        FrameLayout frameLayout = ssbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        rh5Var.setTranslationY((Math.min(cn.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        ssb ssbVar = this.Q;
        rh5 rh5Var = ssbVar.H;
        float y = getY();
        FrameLayout frameLayout = ssbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        rh5Var.setTranslationY((Math.min(cn.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

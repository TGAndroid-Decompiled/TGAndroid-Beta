package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class fjb extends ojb {
    public final ljb N;

    public fjb(ljb ljbVar, Context context, rxb rxbVar, cjb cjbVar) {
        super(context, rxbVar, cjbVar);
        this.N = ljbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        ljb ljbVar = this.N;
        sb5 sb5Var = ljbVar.E;
        float y = getY();
        FrameLayout frameLayout = ljbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        sb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        ljb ljbVar = this.N;
        sb5 sb5Var = ljbVar.E;
        float y = getY();
        FrameLayout frameLayout = ljbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        sb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

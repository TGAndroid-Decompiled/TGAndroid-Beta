package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class ugb extends chb {
    public final ahb N;

    public ugb(ahb ahbVar, Context context, hvb hvbVar, rgb rgbVar) {
        super(context, hvbVar, rgbVar);
        this.N = ahbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        ahb ahbVar = this.N;
        q95 q95Var = ahbVar.E;
        float y = getY();
        FrameLayout frameLayout = ahbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        q95Var.setTranslationY((Math.min(pl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        ahb ahbVar = this.N;
        q95 q95Var = ahbVar.E;
        float y = getY();
        FrameLayout frameLayout = ahbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        q95Var.setTranslationY((Math.min(pl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

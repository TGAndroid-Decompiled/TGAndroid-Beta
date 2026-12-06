package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class dhb extends lhb {
    public final jhb N;

    public dhb(jhb jhbVar, Context context, nvb nvbVar, ahb ahbVar) {
        super(context, nvbVar, ahbVar);
        this.N = jhbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        jhb jhbVar = this.N;
        w95 w95Var = jhbVar.E;
        float y = getY();
        FrameLayout frameLayout = jhbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        w95Var.setTranslationY((Math.min(ul.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        jhb jhbVar = this.N;
        w95 w95Var = jhbVar.E;
        float y = getY();
        FrameLayout frameLayout = jhbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        w95Var.setTranslationY((Math.min(ul.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

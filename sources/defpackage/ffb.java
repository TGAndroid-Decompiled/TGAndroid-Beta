package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class ffb extends ofb {
    public final mfb N;

    public ffb(mfb mfbVar, Context context, rtb rtbVar, cfb cfbVar) {
        super(context, rtbVar, cfbVar);
        this.N = mfbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        mfb mfbVar = this.N;
        g95 g95Var = mfbVar.E;
        float y = getY();
        FrameLayout frameLayout = mfbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        g95Var.setTranslationY((Math.min(ol.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        mfb mfbVar = this.N;
        g95 g95Var = mfbVar.E;
        float y = getY();
        FrameLayout frameLayout = mfbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        g95Var.setTranslationY((Math.min(ol.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

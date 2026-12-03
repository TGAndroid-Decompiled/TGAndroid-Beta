package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class gfb extends pfb {
    public final nfb N;

    public gfb(nfb nfbVar, Context context, stb stbVar, dfb dfbVar) {
        super(context, stbVar, dfbVar);
        this.N = nfbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        nfb nfbVar = this.N;
        i95 i95Var = nfbVar.E;
        float y = getY();
        FrameLayout frameLayout = nfbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        i95Var.setTranslationY((Math.min(pl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        nfb nfbVar = this.N;
        i95 i95Var = nfbVar.E;
        float y = getY();
        FrameLayout frameLayout = nfbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        i95Var.setTranslationY((Math.min(pl.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

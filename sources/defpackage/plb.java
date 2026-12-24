package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class plb extends ylb {
    public final vlb N;

    public plb(vlb vlbVar, Context context, k0c k0cVar, mlb mlbVar) {
        super(context, k0cVar, mlbVar);
        this.N = vlbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        vlb vlbVar = this.N;
        ec5 ec5Var = vlbVar.E;
        float y = getY();
        FrameLayout frameLayout = vlbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        ec5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        vlb vlbVar = this.N;
        ec5 ec5Var = vlbVar.E;
        float y = getY();
        FrameLayout frameLayout = vlbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        ec5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

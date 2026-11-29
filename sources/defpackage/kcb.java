package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class kcb extends tcb {
    public final rcb N;

    public kcb(rcb rcbVar, Context context, wqb wqbVar, hcb hcbVar) {
        super(context, wqbVar, hcbVar);
        this.N = rcbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        rcb rcbVar = this.N;
        h75 h75Var = rcbVar.E;
        float y = getY();
        FrameLayout frameLayout = rcbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        h75Var.setTranslationY((Math.min(hm.L(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        rcb rcbVar = this.N;
        h75 h75Var = rcbVar.E;
        float y = getY();
        FrameLayout frameLayout = rcbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        h75Var.setTranslationY((Math.min(hm.L(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

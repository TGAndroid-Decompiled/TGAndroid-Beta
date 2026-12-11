package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class thb extends bib {
    public final zhb N;

    public thb(zhb zhbVar, Context context, ewb ewbVar, qhb qhbVar) {
        super(context, ewbVar, qhbVar);
        this.N = zhbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        zhb zhbVar = this.N;
        ab5 ab5Var = zhbVar.E;
        float y = getY();
        FrameLayout frameLayout = zhbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        ab5Var.setTranslationY((Math.min(am.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        zhb zhbVar = this.N;
        ab5 ab5Var = zhbVar.E;
        float y = getY();
        FrameLayout frameLayout = zhbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        ab5Var.setTranslationY((Math.min(am.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

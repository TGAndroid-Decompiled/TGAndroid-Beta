package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class hcb extends qcb {
    public final ncb Q;

    public hcb(ncb ncbVar, Context context, wue wueVar, ecb ecbVar) {
        super(context, wueVar, ecbVar);
        this.Q = ncbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        ncb ncbVar = this.Q;
        qa5 qa5Var = ncbVar.H;
        float y = getY();
        FrameLayout frameLayout = ncbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        qa5Var.setTranslationY((Math.min(pm.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        ncb ncbVar = this.Q;
        qa5 qa5Var = ncbVar.H;
        float y = getY();
        FrameLayout frameLayout = ncbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        qa5Var.setTranslationY((Math.min(pm.M(150.0f), this.N) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

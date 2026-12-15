package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class pjb extends yjb {
    public final vjb N;

    public pjb(vjb vjbVar, Context context, ayb aybVar, mjb mjbVar) {
        super(context, aybVar, mjbVar);
        this.N = vjbVar;
    }

    @Override
    public final void setContainerHeight(float f) {
        int paddingTop;
        super.setContainerHeight(f);
        vjb vjbVar = this.N;
        vb5 vb5Var = vjbVar.E;
        float y = getY();
        FrameLayout frameLayout = vjbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        vb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        int paddingTop;
        super.setTranslationY(f);
        vjb vjbVar = this.N;
        vb5 vb5Var = vjbVar.E;
        float y = getY();
        FrameLayout frameLayout = vjbVar.e;
        if (frameLayout == null) {
            paddingTop = 0;
        } else {
            paddingTop = frameLayout.getPaddingTop();
        }
        vb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - paddingTop)) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}

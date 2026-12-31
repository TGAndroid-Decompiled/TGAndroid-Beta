package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class tx0 extends l22 {
    public final byte g0;
    public final Object h0;

    public tx0(byte b, Context context, Object obj) {
        super(context);
        this.g0 = b;
        this.h0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((cy0) this.h0).K) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.g0) {
            case 0:
                super.setTranslationY(f);
                cy0 cy0Var = (cy0) this.h0;
                mr0 mr0Var = cy0Var.r0;
                if (mr0Var != null) {
                    mr0Var.setTranslationY(pm.M(24.0f) + f);
                }
                FrameLayout frameLayout = cy0Var.u0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - pm.M(24.0f);
                    int M = pm.M(70.0f) + cy0Var.n.top;
                    frameLayout.setTranslationY(cy0Var.x.getTranslationY() + pm.Y1(cy0Var.k0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

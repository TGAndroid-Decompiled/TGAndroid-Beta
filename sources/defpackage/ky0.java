package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ky0 extends w42 {
    public final byte g0;
    public final Object h0;

    public ky0(byte b, Context context, Object obj) {
        super(context);
        this.g0 = b;
        this.h0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((ty0) this.h0).K) {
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
                ty0 ty0Var = (ty0) this.h0;
                xr0 xr0Var = ty0Var.r0;
                if (xr0Var != null) {
                    xr0Var.setTranslationY(cm.M(24.0f) + f);
                }
                FrameLayout frameLayout = ty0Var.u0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - cm.M(24.0f);
                    int M = cm.M(70.0f) + ty0Var.n.top;
                    frameLayout.setTranslationY(ty0Var.x.getTranslationY() + cm.X1(ty0Var.k0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class lx0 extends q32 {
    public final byte d0;
    public final Object e0;

    public lx0(byte b, Context context, Object obj) {
        super(context);
        this.d0 = b;
        this.e0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((ux0) this.e0).H) {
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
        switch (this.d0) {
            case 0:
                super.setTranslationY(f);
                ux0 ux0Var = (ux0) this.e0;
                vq0 vq0Var = ux0Var.o0;
                if (vq0Var != null) {
                    vq0Var.setTranslationY(ol.M(24.0f) + f);
                }
                FrameLayout frameLayout = ux0Var.r0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - ol.M(24.0f);
                    int M = ol.M(70.0f) + ux0Var.n.top;
                    frameLayout.setTranslationY(ux0Var.x.getTranslationY() + ol.V1(ux0Var.h0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

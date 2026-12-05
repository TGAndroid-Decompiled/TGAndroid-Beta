package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class mx0 extends q32 {
    public final byte d0;
    public final Object e0;

    public mx0(byte b, Context context, Object obj) {
        super(context);
        this.d0 = b;
        this.e0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mx0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((vx0) this.e0).H) {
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
                vx0 vx0Var = (vx0) this.e0;
                wq0 wq0Var = vx0Var.o0;
                if (wq0Var != null) {
                    wq0Var.setTranslationY(pl.M(24.0f) + f);
                }
                FrameLayout frameLayout = vx0Var.r0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - pl.M(24.0f);
                    int M = pl.M(70.0f) + vx0Var.n.top;
                    frameLayout.setTranslationY(vx0Var.x.getTranslationY() + pl.W1(vx0Var.h0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ez0 extends m52 {
    public final byte g0;
    public final Object h0;

    public ez0(byte b, Context context, Object obj) {
        super(context);
        this.g0 = b;
        this.h0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((nz0) this.h0).K) {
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
                nz0 nz0Var = (nz0) this.h0;
                ss0 ss0Var = nz0Var.r0;
                if (ss0Var != null) {
                    ss0Var.setTranslationY(an.M(24.0f) + f);
                }
                FrameLayout frameLayout = nz0Var.u0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - an.M(24.0f);
                    int M = an.M(70.0f) + nz0Var.n.top;
                    frameLayout.setTranslationY(nz0Var.x.getTranslationY() + an.Y1(nz0Var.k0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

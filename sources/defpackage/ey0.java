package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ey0 extends o32 {
    public final byte g0;
    public final Object h0;

    public ey0(byte b, Context context, Object obj) {
        super(context);
        this.g0 = b;
        this.h0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((ny0) this.h0).K) {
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
                ny0 ny0Var = (ny0) this.h0;
                ur0 ur0Var = ny0Var.r0;
                if (ur0Var != null) {
                    ur0Var.setTranslationY(nm.M(24.0f) + f);
                }
                FrameLayout frameLayout = ny0Var.u0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - nm.M(24.0f);
                    int M = nm.M(70.0f) + ny0Var.n.top;
                    frameLayout.setTranslationY(ny0Var.x.getTranslationY() + nm.Y1(ny0Var.k0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

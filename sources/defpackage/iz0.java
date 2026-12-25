package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class iz0 extends r52 {
    public final byte g0;
    public final Object h0;

    public iz0(byte b, Context context, Object obj) {
        super(context);
        this.g0 = b;
        this.h0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((rz0) this.h0).K) {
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
                rz0 rz0Var = (rz0) this.h0;
                ws0 ws0Var = rz0Var.r0;
                if (ws0Var != null) {
                    ws0Var.setTranslationY(cn.M(24.0f) + f);
                }
                FrameLayout frameLayout = rz0Var.u0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - cn.M(24.0f);
                    int M = cn.M(70.0f) + rz0Var.n.top;
                    frameLayout.setTranslationY(rz0Var.x.getTranslationY() + cn.Y1(rz0Var.k0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

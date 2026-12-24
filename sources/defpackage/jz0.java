package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class jz0 extends t52 {
    public final byte g0;
    public final Object h0;

    public jz0(byte b, Context context, Object obj) {
        super(context);
        this.g0 = b;
        this.h0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.g0) {
            case 0:
                if (!((sz0) this.h0).K) {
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
                sz0 sz0Var = (sz0) this.h0;
                xs0 xs0Var = sz0Var.r0;
                if (xs0Var != null) {
                    xs0Var.setTranslationY(cn.M(24.0f) + f);
                }
                FrameLayout frameLayout = sz0Var.u0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - cn.M(24.0f);
                    int M = cn.M(70.0f) + sz0Var.n.top;
                    frameLayout.setTranslationY(sz0Var.x.getTranslationY() + cn.Y1(sz0Var.k0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

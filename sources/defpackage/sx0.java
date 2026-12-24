package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class sx0 extends o32 {
    public final byte d0;
    public final Object e0;

    public sx0(byte b, Context context, Object obj) {
        super(context);
        this.d0 = b;
        this.e0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((by0) this.e0).H) {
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
                by0 by0Var = (by0) this.e0;
                fr0 fr0Var = by0Var.o0;
                if (fr0Var != null) {
                    fr0Var.setTranslationY(bm.M(24.0f) + f);
                }
                FrameLayout frameLayout = by0Var.r0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - bm.M(24.0f);
                    int M = bm.M(70.0f) + by0Var.n.top;
                    frameLayout.setTranslationY(by0Var.x.getTranslationY() + bm.Y1(by0Var.h0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

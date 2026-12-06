package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class rx0 extends v32 {
    public final byte d0;
    public final Object e0;

    public rx0(byte b, Context context, Object obj) {
        super(context);
        this.d0 = b;
        this.e0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((ay0) this.e0).H) {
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
                ay0 ay0Var = (ay0) this.e0;
                br0 br0Var = ay0Var.o0;
                if (br0Var != null) {
                    br0Var.setTranslationY(ul.M(24.0f) + f);
                }
                FrameLayout frameLayout = ay0Var.r0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - ul.M(24.0f);
                    int M = ul.M(70.0f) + ay0Var.n.top;
                    frameLayout.setTranslationY(ay0Var.x.getTranslationY() + ul.W1(ay0Var.h0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}

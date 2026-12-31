package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class rm extends FrameLayout {
    public boolean a;
    public int b;
    public xo c;
    public xo d;

    public xo getSubtitleTextView() {
        return this.d;
    }

    public xo getTitle() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xo xoVar = this.d;
        xo xoVar2 = this.c;
        int E = qp8.E(42.0f, a.getCurrentActionBarHeight(), 2);
        if (this.a) {
            i5 = pm.m;
        } else {
            i5 = 0;
        }
        int i6 = E + i5;
        int i7 = this.b;
        if (xoVar.getVisibility() != 8) {
            xoVar2.layout(i7, (pm.M(1.0f) + i6) - xoVar2.getPaddingTop(), xoVar2.getMeasuredWidth() + i7, xoVar2.getPaddingBottom() + ((pm.M(1.3f) + (xoVar2.getTextHeight() + i6)) - xoVar2.getPaddingTop()));
        } else {
            xoVar2.layout(i7, (pm.M(11.0f) + i6) - xoVar2.getPaddingTop(), xoVar2.getMeasuredWidth() + i7, xoVar2.getPaddingBottom() + ((pm.M(11.0f) + (xoVar2.getTextHeight() + i6)) - xoVar2.getPaddingTop()));
        }
        xoVar.layout(i7, pm.M(20.0f) + i6, xoVar.getMeasuredWidth() + i7, pm.M(24.0f) + xoVar.getTextHeight() + i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        xo xoVar = this.c;
        int paddingRight = xoVar.getPaddingRight() + size;
        int M = paddingRight - pm.M(16.0f);
        xoVar.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(xoVar.getPaddingRight() + pm.M(32.0f), Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), Integer.MIN_VALUE));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}

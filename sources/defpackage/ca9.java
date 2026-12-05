package defpackage;

import android.view.View;
import android.widget.LinearLayout;
public final class ca9 extends LinearLayout {
    public boolean a;

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        y99 y99Var = null;
        if (!this.a) {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof ga9) {
                    y99Var = ((ga9) getChildAt(i4)).e;
                    if (y99Var.getAdapter().b() == y99Var.getChildCount()) {
                        int childCount = y99Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            y99Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), 0), i2);
                            if (y99Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = y99Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += pl.M(16.0f);
                    }
                }
            }
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < pl.M(240.0f)) {
            size = pl.M(240.0f);
        }
        if (size > pl.M(280.0f)) {
            size = pl.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (y99Var != null) {
            for (int i6 = 0; i6 < y99Var.getChildCount(); i6++) {
                y99Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
    }
}

package defpackage;

import android.view.View;
import android.widget.LinearLayout;
public final class pc9 extends LinearLayout {
    public boolean a;

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        lc9 lc9Var = null;
        if (!this.a) {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof tc9) {
                    lc9Var = ((tc9) getChildAt(i4)).e;
                    if (lc9Var.getAdapter().b() == lc9Var.getChildCount()) {
                        int childCount = lc9Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            lc9Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), 0), i2);
                            if (lc9Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = lc9Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += bm.M(16.0f);
                    }
                }
            }
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < bm.M(240.0f)) {
            size = bm.M(240.0f);
        }
        if (size > bm.M(280.0f)) {
            size = bm.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (lc9Var != null) {
            for (int i6 = 0; i6 < lc9Var.getChildCount(); i6++) {
                lc9Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
    }
}

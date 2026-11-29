package defpackage;

import android.view.View;
import android.widget.LinearLayout;
public final class a69 extends LinearLayout {
    public boolean a;

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        w59 w59Var = null;
        if (!this.a) {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof e69) {
                    w59Var = ((e69) getChildAt(i4)).e;
                    if (w59Var.getAdapter().b() == w59Var.getChildCount()) {
                        int childCount = w59Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            w59Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), 0), i2);
                            if (w59Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = w59Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += hm.L(16.0f);
                    }
                }
            }
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < hm.L(240.0f)) {
            size = hm.L(240.0f);
        }
        if (size > hm.L(280.0f)) {
            size = hm.L(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (w59Var != null) {
            for (int i6 = 0; i6 < w59Var.getChildCount(); i6++) {
                w59Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
    }
}

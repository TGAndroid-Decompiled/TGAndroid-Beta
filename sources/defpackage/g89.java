package defpackage;

import android.view.View;
import android.widget.LinearLayout;
public final class g89 extends LinearLayout {
    public boolean a;

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        u98 u98Var = null;
        if (!this.a) {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof k89) {
                    u98Var = ((k89) getChildAt(i4)).e;
                    if (u98Var.getAdapter().b() == u98Var.getChildCount()) {
                        int childCount = u98Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            u98Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), 0), i2);
                            if (u98Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = u98Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += pm.M(16.0f);
                    }
                }
            }
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < pm.M(240.0f)) {
            size = pm.M(240.0f);
        }
        if (size > pm.M(280.0f)) {
            size = pm.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (u98Var != null) {
            for (int i6 = 0; i6 < u98Var.getChildCount(); i6++) {
                u98Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
    }
}

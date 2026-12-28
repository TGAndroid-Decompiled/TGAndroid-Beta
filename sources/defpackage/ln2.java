package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class ln2 extends kp4 {
    public static int c0;
    public final byte b0;

    public ln2(Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.b0 = b;
    }

    public static int g(View view) {
        int i = 0;
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int i2 = 0;
            while (i < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof upf) && childAt.getMeasuredHeight() > 0) {
                    i2 = Math.max(i2, childAt.getMeasuredHeight());
                }
                i++;
            }
            i = i2;
        }
        if (i > 0) {
            return i;
        }
        return c0;
    }

    @Override
    public final int getColumnsCount() {
        switch (this.b0) {
            case 1:
            case 3:
                return 3;
            case 2:
            default:
                return super.getColumnsCount();
        }
    }

    @Override
    public final int getViewType() {
        switch (this.b0) {
            case 3:
                return 2;
            default:
                return super.getViewType();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.b0) {
            case 0:
                int g = g(this);
                if (g <= 0) {
                    super.onMeasure(i, i2);
                    return;
                } else {
                    setMeasuredDimension(View.MeasureSpec.getSize(i), g);
                    return;
                }
            case 1:
            default:
                super.onMeasure(i, i2);
                return;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(104.0f));
                return;
        }
    }
}

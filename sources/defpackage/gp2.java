package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class gp2 extends js4 {
    public static int c0;
    public final byte b0;

    public gp2(Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.b0 = b;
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
                int i3 = 0;
                if (getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int i4 = 0;
                    while (i3 < viewGroup.getChildCount()) {
                        View childAt = viewGroup.getChildAt(i3);
                        if ((childAt instanceof mdd) && childAt.getMeasuredHeight() > 0) {
                            i4 = Math.max(i4, childAt.getMeasuredHeight());
                        }
                        i3++;
                    }
                    i3 = i4;
                }
                if (i3 <= 0) {
                    i3 = c0;
                }
                if (i3 <= 0) {
                    super.onMeasure(i, i2);
                    return;
                } else {
                    setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
                    return;
                }
            case 1:
            default:
                super.onMeasure(i, i2);
                return;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(104.0f));
                return;
        }
    }
}

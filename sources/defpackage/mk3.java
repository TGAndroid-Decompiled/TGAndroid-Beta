package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
public final class mk3 extends ScrollView {
    public final byte a;

    public mk3(Context context, byte b) {
        super(context);
        this.a = b;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                if (motionEvent.getActionMasked() == 0 && getParent() != null && (canScrollVertically(1) || canScrollVertically(-1))) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) Math.min(View.MeasureSpec.getSize(i2), Math.min(pm.q.y * 0.35f, pm.M(400.0f))), View.MeasureSpec.getMode(i2)));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), pm.M(320.0f)), Integer.MIN_VALUE));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), pm.M(360.0f)), Integer.MIN_VALUE));
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(260.0f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(260.0f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 7:
                int M = (int) (pm.M(48.0f) * 6.5f);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    M = Math.min(M, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
                return;
        }
    }

    @Override
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return super.onRequestFocusInDescendants(i, rect);
        }
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        switch (this.a) {
            case 5:
                rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
                rect.top = pm.M(20.0f) + rect.top;
                rect.bottom = pm.M(50.0f) + rect.bottom;
                return super.requestChildRectangleOnScreen(view, rect, z);
            default:
                return super.requestChildRectangleOnScreen(view, rect, z);
        }
    }
}

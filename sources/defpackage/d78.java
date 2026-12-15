package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
public final class d78 extends nwa {
    public final FrameLayout U;
    public final PasscodeActivity V;

    public d78(PasscodeActivity passcodeActivity, Context context, FrameLayout frameLayout) {
        super(context, null);
        this.V = passcodeActivity;
        this.U = frameLayout;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        cva cvaVar;
        PasscodeActivity passcodeActivity = this.V;
        int visibility = passcodeActivity.w.getVisibility();
        FrameLayout frameLayout = this.U;
        if (visibility != 8 && J() >= bm.M(20.0f)) {
            if (passcodeActivity.p0()) {
                int measuredWidth = getMeasuredWidth();
                measuredHeight = J() + (getMeasuredHeight() - bm.M(230.0f));
                frameLayout.layout(0, 0, measuredWidth, measuredHeight);
            } else {
                int measuredWidth2 = getMeasuredWidth();
                measuredHeight = getMeasuredHeight();
                frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
            }
        } else if (passcodeActivity.w.getVisibility() != 8) {
            int measuredWidth3 = getMeasuredWidth();
            measuredHeight = getMeasuredHeight() - bm.M(230.0f);
            frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
        } else {
            int measuredWidth4 = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
            frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
        }
        cvaVar = ((e) passcodeActivity).simpleActionBar;
        View view = cvaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view != null && view.getParent() == this) {
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
        passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), bm.M(230.0f) + measuredHeight);
        K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        cva cvaVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        PasscodeActivity passcodeActivity = this.V;
        if (passcodeActivity.w.getVisibility() != 8 && J() < bm.M(20.0f)) {
            i3 = size2 - bm.M(230.0f);
        } else {
            i3 = size2;
        }
        this.U.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
        passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(230.0f), 1073741824));
        cvaVar = ((e) passcodeActivity).simpleActionBar;
        View view = cvaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view != null && view.getParent() == this) {
            view.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
    }
}

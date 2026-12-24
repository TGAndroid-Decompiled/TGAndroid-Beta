package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
public final class if8 extends i6b {
    public final FrameLayout a0;
    public final PasscodeActivity b0;

    public if8(PasscodeActivity passcodeActivity, Context context, FrameLayout frameLayout) {
        super(context, null);
        this.b0 = passcodeActivity;
        this.a0 = frameLayout;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        v4b v4bVar;
        PasscodeActivity passcodeActivity = this.b0;
        int visibility = passcodeActivity.w.getVisibility();
        FrameLayout frameLayout = this.a0;
        if (visibility != 8 && J() >= cn.M(20.0f)) {
            if (passcodeActivity.w0()) {
                int measuredWidth = getMeasuredWidth();
                measuredHeight = J() + (getMeasuredHeight() - cn.M(230.0f));
                frameLayout.layout(0, 0, measuredWidth, measuredHeight);
            } else {
                int measuredWidth2 = getMeasuredWidth();
                measuredHeight = getMeasuredHeight();
                frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
            }
        } else if (passcodeActivity.w.getVisibility() != 8) {
            int measuredWidth3 = getMeasuredWidth();
            measuredHeight = getMeasuredHeight() - cn.M(230.0f);
            frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
        } else {
            int measuredWidth4 = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
            frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
        }
        v4bVar = ((e) passcodeActivity).simpleActionBar;
        View view = v4bVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view != null && view.getParent() == this) {
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
        passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), cn.M(230.0f) + measuredHeight);
        K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        v4b v4bVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        PasscodeActivity passcodeActivity = this.b0;
        if (passcodeActivity.w.getVisibility() != 8 && J() < cn.M(20.0f)) {
            i3 = size2 - cn.M(230.0f);
        } else {
            i3 = size2;
        }
        this.a0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
        passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(230.0f), 1073741824));
        v4bVar = ((e) passcodeActivity).simpleActionBar;
        View view = v4bVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view != null && view.getParent() == this) {
            view.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
    }
}

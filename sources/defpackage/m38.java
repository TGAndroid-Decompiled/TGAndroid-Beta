package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
public final class m38 extends osa {
    public final byte q0;
    public final FrameLayout r0;
    public final e s0;

    public m38(e eVar, Context context, FrameLayout frameLayout, byte b) {
        super(context, null);
        this.q0 = b;
        this.s0 = eVar;
        this.r0 = frameLayout;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        ara araVar;
        int measuredHeight2;
        byte b = this.q0;
        e eVar = this.s0;
        FrameLayout frameLayout = this.r0;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() != 8 && R() >= ol.M(20.0f)) {
                    if (passcodeActivity.o0()) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = R() + (getMeasuredHeight() - ol.M(230.0f));
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.w.getVisibility() != 8) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight() - ol.M(230.0f);
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                araVar = ((e) passcodeActivity).simpleActionBar;
                View view = araVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), ol.M(230.0f) + measuredHeight);
                S();
                return;
            default:
                aeb aebVar = (aeb) frameLayout;
                odc odcVar = (odc) eVar;
                if (odcVar.f0.getVisibility() != 8 && R() >= ol.M(20.0f)) {
                    if (odcVar.m0()) {
                        int measuredWidth5 = getMeasuredWidth();
                        measuredHeight2 = R() + (getMeasuredHeight() - ol.M(230.0f));
                        aebVar.layout(0, 0, measuredWidth5, measuredHeight2);
                    } else {
                        int measuredWidth6 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight();
                        aebVar.layout(0, 0, measuredWidth6, measuredHeight2);
                    }
                } else if (odcVar.f0.getVisibility() != 8) {
                    int measuredWidth7 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight() - ol.M(230.0f);
                    aebVar.layout(0, 0, measuredWidth7, measuredHeight2);
                } else {
                    int measuredWidth8 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight();
                    aebVar.layout(0, 0, measuredWidth8, measuredHeight2);
                }
                odcVar.f0.layout(0, measuredHeight2, getMeasuredWidth(), ol.M(230.0f) + measuredHeight2);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        ara araVar;
        byte b = this.q0;
        FrameLayout frameLayout = this.r0;
        e eVar = this.s0;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() != 8 && R() < ol.M(20.0f)) {
                    i3 = size2 - ol.M(230.0f);
                } else {
                    i3 = size2;
                }
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(230.0f), 1073741824));
                araVar = ((e) passcodeActivity).simpleActionBar;
                View view = araVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                    return;
                }
                return;
            default:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                odc odcVar = (odc) eVar;
                if (odcVar.f0.getVisibility() != 8 && R() < ol.M(20.0f)) {
                    size4 -= ol.M(230.0f);
                }
                ((aeb) frameLayout).measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                odcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(230.0f), 1073741824));
                return;
        }
    }
}

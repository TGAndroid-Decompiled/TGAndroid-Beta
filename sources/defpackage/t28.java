package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
public final class t28 extends sra {
    public final byte m0;
    public final FrameLayout n0;
    public final e o0;

    public t28(e eVar, Context context, FrameLayout frameLayout, byte b) {
        super(context, null);
        this.m0 = b;
        this.o0 = eVar;
        this.n0 = frameLayout;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        hqa hqaVar;
        int measuredHeight2;
        byte b = this.m0;
        e eVar = this.o0;
        FrameLayout frameLayout = this.n0;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() != 8 && Q() >= gl.M(20.0f)) {
                    if (passcodeActivity.n0()) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = Q() + (getMeasuredHeight() - gl.M(230.0f));
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.w.getVisibility() != 8) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight() - gl.M(230.0f);
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                hqaVar = ((e) passcodeActivity).simpleActionBar;
                View view = hqaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), gl.M(230.0f) + measuredHeight);
                R();
                return;
            default:
                edb edbVar = (edb) frameLayout;
                pcc pccVar = (pcc) eVar;
                if (pccVar.f0.getVisibility() != 8 && Q() >= gl.M(20.0f)) {
                    if (pccVar.l0()) {
                        int measuredWidth5 = getMeasuredWidth();
                        measuredHeight2 = Q() + (getMeasuredHeight() - gl.M(230.0f));
                        edbVar.layout(0, 0, measuredWidth5, measuredHeight2);
                    } else {
                        int measuredWidth6 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight();
                        edbVar.layout(0, 0, measuredWidth6, measuredHeight2);
                    }
                } else if (pccVar.f0.getVisibility() != 8) {
                    int measuredWidth7 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight() - gl.M(230.0f);
                    edbVar.layout(0, 0, measuredWidth7, measuredHeight2);
                } else {
                    int measuredWidth8 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight();
                    edbVar.layout(0, 0, measuredWidth8, measuredHeight2);
                }
                pccVar.f0.layout(0, measuredHeight2, getMeasuredWidth(), gl.M(230.0f) + measuredHeight2);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        hqa hqaVar;
        byte b = this.m0;
        FrameLayout frameLayout = this.n0;
        e eVar = this.o0;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() != 8 && Q() < gl.M(20.0f)) {
                    i3 = size2 - gl.M(230.0f);
                } else {
                    i3 = size2;
                }
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(230.0f), 1073741824));
                hqaVar = ((e) passcodeActivity).simpleActionBar;
                View view = hqaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                    return;
                }
                return;
            default:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                pcc pccVar = (pcc) eVar;
                if (pccVar.f0.getVisibility() != 8 && Q() < gl.M(20.0f)) {
                    size4 -= gl.M(230.0f);
                }
                ((edb) frameLayout).measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                pccVar.f0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(230.0f), 1073741824));
                return;
        }
    }
}

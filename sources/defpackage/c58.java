package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
public final class c58 extends kua {
    public final byte T;
    public final FrameLayout U;
    public final e V;

    public c58(e eVar, Context context, FrameLayout frameLayout, byte b) {
        super(context, null);
        this.T = b;
        this.V = eVar;
        this.U = frameLayout;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        ata ataVar;
        int measuredHeight2;
        byte b = this.T;
        e eVar = this.V;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() != 8 && J() >= ul.M(20.0f)) {
                    if (passcodeActivity.o0()) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = J() + (getMeasuredHeight() - ul.M(230.0f));
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.w.getVisibility() != 8) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight() - ul.M(230.0f);
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                ataVar = ((e) passcodeActivity).simpleActionBar;
                View view = ataVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), ul.M(230.0f) + measuredHeight);
                K();
                return;
            default:
                zfb zfbVar = (zfb) frameLayout;
                lfc lfcVar = (lfc) eVar;
                if (lfcVar.f0.getVisibility() != 8 && J() >= ul.M(20.0f)) {
                    if (lfcVar.m0()) {
                        int measuredWidth5 = getMeasuredWidth();
                        measuredHeight2 = J() + (getMeasuredHeight() - ul.M(230.0f));
                        zfbVar.layout(0, 0, measuredWidth5, measuredHeight2);
                    } else {
                        int measuredWidth6 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight();
                        zfbVar.layout(0, 0, measuredWidth6, measuredHeight2);
                    }
                } else if (lfcVar.f0.getVisibility() != 8) {
                    int measuredWidth7 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight() - ul.M(230.0f);
                    zfbVar.layout(0, 0, measuredWidth7, measuredHeight2);
                } else {
                    int measuredWidth8 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight();
                    zfbVar.layout(0, 0, measuredWidth8, measuredHeight2);
                }
                lfcVar.f0.layout(0, measuredHeight2, getMeasuredWidth(), ul.M(230.0f) + measuredHeight2);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        ata ataVar;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        e eVar = this.V;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() != 8 && J() < ul.M(20.0f)) {
                    i3 = size2 - ul.M(230.0f);
                } else {
                    i3 = size2;
                }
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(230.0f), 1073741824));
                ataVar = ((e) passcodeActivity).simpleActionBar;
                View view = ataVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                    return;
                }
                return;
            default:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                lfc lfcVar = (lfc) eVar;
                if (lfcVar.f0.getVisibility() != 8 && J() < ul.M(20.0f)) {
                    size4 -= ul.M(230.0f);
                }
                ((zfb) frameLayout).measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                lfcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(230.0f), 1073741824));
                return;
        }
    }
}

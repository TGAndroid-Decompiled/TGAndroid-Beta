package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
public final class j78 extends zua {
    public final byte a0 = 1;
    public final Object b0;
    public final uv7 c0;

    public j78(Context context, zt0 zt0Var) {
        super(context, null);
        this.c0 = zt0Var;
        this.b0 = new bl2((byte) 17);
    }

    @Override
    public final boolean H() {
        switch (this.a0) {
            case 1:
                return false;
            default:
                return super.H();
        }
    }

    @Override
    public final boolean I() {
        switch (this.a0) {
            case 1:
                return false;
            default:
                return super.I();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a0) {
            case 1:
                if (view == ((zt0) this.c0)) {
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.save();
                    RectF rectF = nm.P;
                    rectF.set(0.0f, 0.0f, nm.M(45.0f), getHeight());
                    ((bl2) this.b0).l(canvas, rectF, 0, 1.0f);
                    canvas.restore();
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        mta mtaVar;
        switch (this.a0) {
            case 0:
                FrameLayout frameLayout = (FrameLayout) this.b0;
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.c0;
                if (passcodeActivity.w.getVisibility() != 8 && J() >= nm.M(20.0f)) {
                    if (passcodeActivity.w0()) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = J() + (getMeasuredHeight() - nm.M(230.0f));
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.w.getVisibility() != 8) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight() - nm.M(230.0f);
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                mtaVar = ((e) passcodeActivity).simpleActionBar;
                View view = mtaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), nm.M(230.0f) + measuredHeight);
                K();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        mta mtaVar;
        byte b = this.a0;
        uv7 uv7Var = this.c0;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) uv7Var;
                if (passcodeActivity.w.getVisibility() != 8 && J() < nm.M(20.0f)) {
                    i3 = size2 - nm.M(230.0f);
                } else {
                    i3 = size2;
                }
                ((FrameLayout) this.b0).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(230.0f), 1073741824));
                mtaVar = ((e) passcodeActivity).simpleActionBar;
                View view = mtaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                zt0 zt0Var = (zt0) uv7Var;
                zt0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, 1073741824), i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), zt0Var.getMeasuredHeight() + nm.M(24.0f));
                return;
        }
    }

    public j78(PasscodeActivity passcodeActivity, Context context, FrameLayout frameLayout) {
        super(context, null);
        this.c0 = passcodeActivity;
        this.b0 = frameLayout;
    }
}

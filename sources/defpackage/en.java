package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class en extends FrameLayout {
    public boolean a;
    public int b;
    public kp c;
    public kp d;

    public kp getSubtitleTextView() {
        return this.d;
    }

    public kp getTitle() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        kp kpVar = this.d;
        kp kpVar2 = this.c;
        int E = k09.E(42.0f, a.getCurrentActionBarHeight(), 2);
        if (this.a) {
            i5 = cn.m;
        } else {
            i5 = 0;
        }
        int i6 = E + i5;
        int i7 = this.b;
        if (kpVar.getVisibility() != 8) {
            kpVar2.layout(i7, (cn.M(1.0f) + i6) - kpVar2.getPaddingTop(), kpVar2.getMeasuredWidth() + i7, kpVar2.getPaddingBottom() + ((cn.M(1.3f) + (kpVar2.getTextHeight() + i6)) - kpVar2.getPaddingTop()));
        } else {
            kpVar2.layout(i7, (cn.M(11.0f) + i6) - kpVar2.getPaddingTop(), kpVar2.getMeasuredWidth() + i7, kpVar2.getPaddingBottom() + ((cn.M(11.0f) + (kpVar2.getTextHeight() + i6)) - kpVar2.getPaddingTop()));
        }
        kpVar.layout(i7, cn.M(20.0f) + i6, kpVar.getMeasuredWidth() + i7, cn.M(24.0f) + kpVar.getTextHeight() + i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        kp kpVar = this.c;
        int paddingRight = kpVar.getPaddingRight() + size;
        int M = paddingRight - cn.M(16.0f);
        kpVar.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(kpVar.getPaddingRight() + cn.M(32.0f), Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), Integer.MIN_VALUE));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}

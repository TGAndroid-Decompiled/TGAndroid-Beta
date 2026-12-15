package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class dm extends FrameLayout {
    public boolean a;
    public int b;
    public jo c;
    public jo d;

    public jo getSubtitleTextView() {
        return this.d;
    }

    public jo getTitle() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        jo joVar = this.d;
        jo joVar2 = this.c;
        int E = dt8.E(42.0f, a.getCurrentActionBarHeight(), 2);
        if (this.a) {
            i5 = bm.m;
        } else {
            i5 = 0;
        }
        int i6 = E + i5;
        int i7 = this.b;
        if (joVar.getVisibility() != 8) {
            joVar2.layout(i7, (bm.M(1.0f) + i6) - joVar2.getPaddingTop(), joVar2.getMeasuredWidth() + i7, joVar2.getPaddingBottom() + ((bm.M(1.3f) + (joVar2.getTextHeight() + i6)) - joVar2.getPaddingTop()));
        } else {
            joVar2.layout(i7, (bm.M(11.0f) + i6) - joVar2.getPaddingTop(), joVar2.getMeasuredWidth() + i7, joVar2.getPaddingBottom() + ((bm.M(11.0f) + (joVar2.getTextHeight() + i6)) - joVar2.getPaddingTop()));
        }
        joVar.layout(i7, bm.M(20.0f) + i6, joVar.getMeasuredWidth() + i7, bm.M(24.0f) + joVar.getTextHeight() + i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        jo joVar = this.c;
        int paddingRight = joVar.getPaddingRight() + size;
        int M = paddingRight - bm.M(16.0f);
        joVar.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(joVar.getPaddingRight() + bm.M(32.0f), Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), Integer.MIN_VALUE));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}

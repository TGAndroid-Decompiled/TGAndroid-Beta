package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class rl extends FrameLayout {
    public boolean a;
    public int b;
    public vn c;
    public vn d;

    public vn getSubtitleTextView() {
        return this.d;
    }

    public vn getTitle() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        vn vnVar = this.d;
        vn vnVar2 = this.c;
        int D = op8.D(42.0f, a.getCurrentActionBarHeight(), 2);
        if (this.a) {
            i5 = pl.m;
        } else {
            i5 = 0;
        }
        int i6 = D + i5;
        int i7 = this.b;
        if (vnVar.getVisibility() != 8) {
            vnVar2.layout(i7, (pl.M(1.0f) + i6) - vnVar2.getPaddingTop(), vnVar2.getMeasuredWidth() + i7, vnVar2.getPaddingBottom() + ((pl.M(1.3f) + (vnVar2.getTextHeight() + i6)) - vnVar2.getPaddingTop()));
        } else {
            vnVar2.layout(i7, (pl.M(11.0f) + i6) - vnVar2.getPaddingTop(), vnVar2.getMeasuredWidth() + i7, vnVar2.getPaddingBottom() + ((pl.M(11.0f) + (vnVar2.getTextHeight() + i6)) - vnVar2.getPaddingTop()));
        }
        vnVar.layout(i7, pl.M(20.0f) + i6, vnVar.getMeasuredWidth() + i7, pl.M(24.0f) + vnVar.getTextHeight() + i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        vn vnVar = this.c;
        int paddingRight = vnVar.getPaddingRight() + size;
        int M = paddingRight - pl.M(16.0f);
        vnVar.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(vnVar.getPaddingRight() + pl.M(32.0f), Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), Integer.MIN_VALUE));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}

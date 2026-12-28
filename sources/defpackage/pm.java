package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class pm extends FrameLayout {
    public boolean a;
    public int b;
    public vo c;
    public vo d;

    public vo getSubtitleTextView() {
        return this.d;
    }

    public vo getTitle() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        vo voVar = this.d;
        vo voVar2 = this.c;
        int E = vs8.E(42.0f, a.getCurrentActionBarHeight(), 2);
        if (this.a) {
            i5 = nm.m;
        } else {
            i5 = 0;
        }
        int i6 = E + i5;
        int i7 = this.b;
        if (voVar.getVisibility() != 8) {
            voVar2.layout(i7, (nm.M(1.0f) + i6) - voVar2.getPaddingTop(), voVar2.getMeasuredWidth() + i7, voVar2.getPaddingBottom() + ((nm.M(1.3f) + (voVar2.getTextHeight() + i6)) - voVar2.getPaddingTop()));
        } else {
            voVar2.layout(i7, (nm.M(11.0f) + i6) - voVar2.getPaddingTop(), voVar2.getMeasuredWidth() + i7, voVar2.getPaddingBottom() + ((nm.M(11.0f) + (voVar2.getTextHeight() + i6)) - voVar2.getPaddingTop()));
        }
        voVar.layout(i7, nm.M(20.0f) + i6, voVar.getMeasuredWidth() + i7, nm.M(24.0f) + voVar.getTextHeight() + i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        vo voVar = this.c;
        int paddingRight = voVar.getPaddingRight() + size;
        int M = paddingRight - nm.M(16.0f);
        voVar.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(voVar.getPaddingRight() + nm.M(32.0f), Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), Integer.MIN_VALUE));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}

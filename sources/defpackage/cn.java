package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class cn extends FrameLayout {
    public boolean a;
    public int b;
    public ip c;
    public ip d;

    public ip getSubtitleTextView() {
        return this.d;
    }

    public ip getTitle() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ip ipVar = this.d;
        ip ipVar2 = this.c;
        int E = g19.E(42.0f, a.getCurrentActionBarHeight(), 2);
        if (this.a) {
            i5 = an.m;
        } else {
            i5 = 0;
        }
        int i6 = E + i5;
        int i7 = this.b;
        if (ipVar.getVisibility() != 8) {
            ipVar2.layout(i7, (an.M(1.0f) + i6) - ipVar2.getPaddingTop(), ipVar2.getMeasuredWidth() + i7, ipVar2.getPaddingBottom() + ((an.M(1.3f) + (ipVar2.getTextHeight() + i6)) - ipVar2.getPaddingTop()));
        } else {
            ipVar2.layout(i7, (an.M(11.0f) + i6) - ipVar2.getPaddingTop(), ipVar2.getMeasuredWidth() + i7, ipVar2.getPaddingBottom() + ((an.M(11.0f) + (ipVar2.getTextHeight() + i6)) - ipVar2.getPaddingTop()));
        }
        ipVar.layout(i7, an.M(20.0f) + i6, ipVar.getMeasuredWidth() + i7, an.M(24.0f) + ipVar.getTextHeight() + i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        ip ipVar = this.c;
        int paddingRight = ipVar.getPaddingRight() + size;
        int M = paddingRight - an.M(16.0f);
        ipVar.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ipVar.getPaddingRight() + an.M(32.0f), Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), Integer.MIN_VALUE));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}

package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class em extends FrameLayout {
    public boolean a;
    public int b;
    public ko c;
    public ko d;

    public ko getSubtitleTextView() {
        return this.d;
    }

    public ko getTitle() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ko koVar = this.d;
        ko koVar2 = this.c;
        int E = wz8.E(42.0f, a.getCurrentActionBarHeight(), 2);
        if (this.a) {
            i5 = cm.m;
        } else {
            i5 = 0;
        }
        int i6 = E + i5;
        int i7 = this.b;
        if (koVar.getVisibility() != 8) {
            koVar2.layout(i7, (cm.M(1.0f) + i6) - koVar2.getPaddingTop(), koVar2.getMeasuredWidth() + i7, koVar2.getPaddingBottom() + ((cm.M(1.3f) + (koVar2.getTextHeight() + i6)) - koVar2.getPaddingTop()));
        } else {
            koVar2.layout(i7, (cm.M(11.0f) + i6) - koVar2.getPaddingTop(), koVar2.getMeasuredWidth() + i7, koVar2.getPaddingBottom() + ((cm.M(11.0f) + (koVar2.getTextHeight() + i6)) - koVar2.getPaddingTop()));
        }
        koVar.layout(i7, cm.M(20.0f) + i6, koVar.getMeasuredWidth() + i7, cm.M(24.0f) + koVar.getTextHeight() + i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        ko koVar = this.c;
        int paddingRight = koVar.getPaddingRight() + size;
        int M = paddingRight - cm.M(16.0f);
        koVar.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(koVar.getPaddingRight() + cm.M(32.0f), Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), Integer.MIN_VALUE));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}

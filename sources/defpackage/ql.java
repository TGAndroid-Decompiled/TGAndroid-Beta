package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ql extends FrameLayout {
    public boolean a;
    public int b;
    public un c;
    public un d;

    public un getSubtitleTextView() {
        return this.d;
    }

    public un getTitle() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        un unVar = this.d;
        un unVar2 = this.c;
        int D = np8.D(42.0f, a.getCurrentActionBarHeight(), 2);
        if (this.a) {
            i5 = ol.m;
        } else {
            i5 = 0;
        }
        int i6 = D + i5;
        int i7 = this.b;
        if (unVar.getVisibility() != 8) {
            unVar2.layout(i7, (ol.M(1.0f) + i6) - unVar2.getPaddingTop(), unVar2.getMeasuredWidth() + i7, unVar2.getPaddingBottom() + ((ol.M(1.3f) + (unVar2.getTextHeight() + i6)) - unVar2.getPaddingTop()));
        } else {
            unVar2.layout(i7, (ol.M(11.0f) + i6) - unVar2.getPaddingTop(), unVar2.getMeasuredWidth() + i7, unVar2.getPaddingBottom() + ((ol.M(11.0f) + (unVar2.getTextHeight() + i6)) - unVar2.getPaddingTop()));
        }
        unVar.layout(i7, ol.M(20.0f) + i6, unVar.getMeasuredWidth() + i7, ol.M(24.0f) + unVar.getTextHeight() + i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        un unVar = this.c;
        int paddingRight = unVar.getPaddingRight() + size;
        int M = paddingRight - ol.M(16.0f);
        unVar.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(unVar.getPaddingRight() + ol.M(32.0f), Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), Integer.MIN_VALUE));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class qnf extends FrameLayout {
    public View a;
    public float b;
    public int c;
    public final ec d;
    public final cof e;

    public qnf(cof cofVar, Context context) {
        super(context);
        this.e = cofVar;
        this.d = new ec(this, (byte) 13);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.d);
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this.d);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.m1();
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class nwc extends FrameLayout {
    public View a;
    public float b;
    public int c;
    public final ft1 d;
    public final ywc e;

    public nwc(ywc ywcVar, Context context) {
        super(context);
        this.e = ywcVar;
        this.d = new ft1(this, (byte) 9);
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
        this.e.b1();
    }
}

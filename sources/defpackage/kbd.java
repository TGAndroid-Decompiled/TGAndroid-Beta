package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class kbd extends FrameLayout {
    public View a;
    public float b;
    public int c;
    public final od d;
    public final vbd e;

    public kbd(vbd vbdVar, Context context) {
        super(context);
        this.e = vbdVar;
        this.d = new od(this, (byte) 11);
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
        this.e.j1();
    }
}

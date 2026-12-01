package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class b7b extends FrameLayout {
    public final float a;
    public final c7b b;

    public b7b(c7b c7bVar, Context context, float f) {
        super(context);
        this.b = c7bVar;
        this.a = f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h31.a(this.b.c, new fy(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h31.h(this.b.c);
    }
}

package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class f7b extends FrameLayout {
    public final float a;
    public final g7b b;

    public f7b(g7b g7bVar, Context context, float f) {
        super(context);
        this.b = g7bVar;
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

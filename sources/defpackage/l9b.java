package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class l9b extends FrameLayout {
    public final float a;
    public final m9b b;

    public l9b(m9b m9bVar, Context context, float f) {
        super(context);
        this.b = m9bVar;
        this.a = f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u31.a(this.b.c, new ty(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u31.h(this.b.c);
    }
}

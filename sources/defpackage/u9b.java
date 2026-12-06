package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class u9b extends FrameLayout {
    public final float a;
    public final v9b b;

    public u9b(v9b v9bVar, Context context, float f) {
        super(context);
        this.b = v9bVar;
        this.a = f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z31.a(this.b.c, new yy(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z31.h(this.b.c);
    }
}

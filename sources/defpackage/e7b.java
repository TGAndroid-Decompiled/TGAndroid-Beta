package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class e7b extends FrameLayout {
    public final float a;
    public final f7b b;

    public e7b(f7b f7bVar, Context context, float f) {
        super(context);
        this.b = f7bVar;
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

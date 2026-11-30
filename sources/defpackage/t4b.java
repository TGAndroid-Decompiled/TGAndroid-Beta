package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class t4b extends FrameLayout {
    public final float a;
    public final u4b b;

    public t4b(u4b u4bVar, Context context, float f) {
        super(context);
        this.b = u4bVar;
        this.a = f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w21.a(this.b.c, new s10(this, (byte) 19));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w21.h(this.b.c);
    }
}

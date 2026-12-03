package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class jxc extends no2 {
    public final lxc M;

    public jxc(lxc lxcVar) {
        super(2131232846, 0);
        this.M = lxcVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        lxc lxcVar = this.M;
        FrameLayout.LayoutParams layoutParams = lxcVar.Q;
        if (!lxcVar.j0) {
            this.x = 1.0f;
            if (lxcVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, lxcVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * lxcVar.b;
                    float f2 = lxcVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((lxcVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    lxcVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (lxcVar.i0 == null) {
                        lxcVar.i0 = new uxc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        lxcVar.m();
                    }
                    Drawable drawable = this.c;
                    lxcVar.i0.setBounds(drawable.getBounds());
                    uxc uxcVar = lxcVar.i0;
                    uxcVar.i = lxcVar.g0.c;
                    this.c = uxcVar;
                    this.d = false;
                    this.x = 1.0f - max;
                    super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                    this.c = drawable;
                    this.d = true;
                }
                this.x = max;
                if (i6 == 0) {
                    return;
                }
            }
            super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        }
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class s1d extends ip2 {
    public final u1d M;

    public s1d(u1d u1dVar) {
        super(2131232853, 0);
        this.M = u1dVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        u1d u1dVar = this.M;
        FrameLayout.LayoutParams layoutParams = u1dVar.Q;
        if (!u1dVar.j0) {
            this.x = 1.0f;
            if (u1dVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, u1dVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * u1dVar.b;
                    float f2 = u1dVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((u1dVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    u1dVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (u1dVar.i0 == null) {
                        u1dVar.i0 = new d2d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        u1dVar.m();
                    }
                    Drawable drawable = this.c;
                    u1dVar.i0.setBounds(drawable.getBounds());
                    d2d d2dVar = u1dVar.i0;
                    d2dVar.i = u1dVar.g0.c;
                    this.c = d2dVar;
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

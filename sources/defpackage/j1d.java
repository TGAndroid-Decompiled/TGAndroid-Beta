package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class j1d extends ip2 {
    public final l1d M;

    public j1d(l1d l1dVar) {
        super(2131232853, 0);
        this.M = l1dVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        l1d l1dVar = this.M;
        FrameLayout.LayoutParams layoutParams = l1dVar.Q;
        if (!l1dVar.j0) {
            this.x = 1.0f;
            if (l1dVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, l1dVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * l1dVar.b;
                    float f2 = l1dVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((l1dVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    l1dVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (l1dVar.i0 == null) {
                        l1dVar.i0 = new u1d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        l1dVar.m();
                    }
                    Drawable drawable = this.c;
                    l1dVar.i0.setBounds(drawable.getBounds());
                    u1d u1dVar = l1dVar.i0;
                    u1dVar.i = l1dVar.g0.c;
                    this.c = u1dVar;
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

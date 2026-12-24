package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class d5d extends gp2 {
    public final f5d M;

    public d5d(f5d f5dVar) {
        super(2131232857, 0);
        this.M = f5dVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        f5d f5dVar = this.M;
        FrameLayout.LayoutParams layoutParams = f5dVar.R;
        if (!f5dVar.k0) {
            this.x = 1.0f;
            if (f5dVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, f5dVar.V));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * f5dVar.b;
                    float f2 = f5dVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((f5dVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    f5dVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (f5dVar.j0 == null) {
                        f5dVar.j0 = new o5d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        f5dVar.n();
                    }
                    Drawable drawable = this.c;
                    f5dVar.j0.setBounds(drawable.getBounds());
                    o5d o5dVar = f5dVar.j0;
                    o5dVar.i = f5dVar.h0.c;
                    this.c = o5dVar;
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

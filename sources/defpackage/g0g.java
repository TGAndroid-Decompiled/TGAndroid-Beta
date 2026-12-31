package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class g0g extends fn2 {
    public final i0g P;

    public g0g(i0g i0gVar) {
        super(2131232858, 0);
        this.P = i0gVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        i0g i0gVar = this.P;
        FrameLayout.LayoutParams layoutParams = i0gVar.U;
        if (!i0gVar.n0) {
            this.x = 1.0f;
            if (i0gVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, i0gVar.b0));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * i0gVar.b;
                    float f2 = i0gVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((i0gVar.R.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    i0gVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (i0gVar.m0 == null) {
                        i0gVar.m0 = new r0g(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        i0gVar.n();
                    }
                    Drawable drawable = this.c;
                    i0gVar.m0.setBounds(drawable.getBounds());
                    r0g r0gVar = i0gVar.m0;
                    r0gVar.i = i0gVar.k0.c;
                    this.c = r0gVar;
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

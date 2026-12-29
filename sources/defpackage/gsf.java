package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class gsf extends to2 {
    public final isf P;

    public gsf(isf isfVar) {
        super(2131232858, 0);
        this.P = isfVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        isf isfVar = this.P;
        FrameLayout.LayoutParams layoutParams = isfVar.U;
        if (!isfVar.n0) {
            this.x = 1.0f;
            if (isfVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, isfVar.b0));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * isfVar.b;
                    float f2 = isfVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((isfVar.R.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    isfVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (isfVar.m0 == null) {
                        isfVar.m0 = new rsf(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        isfVar.n();
                    }
                    Drawable drawable = this.c;
                    isfVar.m0.setBounds(drawable.getBounds());
                    rsf rsfVar = isfVar.m0;
                    rsfVar.i = isfVar.k0.c;
                    this.c = rsfVar;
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

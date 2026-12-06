package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class hzc extends ro2 {
    public final jzc M;

    public hzc(jzc jzcVar) {
        super(2131232850, 0);
        this.M = jzcVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        jzc jzcVar = this.M;
        FrameLayout.LayoutParams layoutParams = jzcVar.Q;
        if (!jzcVar.j0) {
            this.x = 1.0f;
            if (jzcVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, jzcVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * jzcVar.b;
                    float f2 = jzcVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((jzcVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    jzcVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (jzcVar.i0 == null) {
                        jzcVar.i0 = new szc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        jzcVar.m();
                    }
                    Drawable drawable = this.c;
                    jzcVar.i0.setBounds(drawable.getBounds());
                    szc szcVar = jzcVar.i0;
                    szcVar.i = jzcVar.g0.c;
                    this.c = szcVar;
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

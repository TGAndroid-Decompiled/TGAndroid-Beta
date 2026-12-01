package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class nwc extends zn2 {
    public final pwc M;

    public nwc(pwc pwcVar) {
        super(2131232846, 0);
        this.M = pwcVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        pwc pwcVar = this.M;
        FrameLayout.LayoutParams layoutParams = pwcVar.Q;
        if (!pwcVar.j0) {
            this.x = 1.0f;
            if (pwcVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, pwcVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * pwcVar.b;
                    float f2 = pwcVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((pwcVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    pwcVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (pwcVar.i0 == null) {
                        pwcVar.i0 = new ywc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        pwcVar.m();
                    }
                    Drawable drawable = this.c;
                    pwcVar.i0.setBounds(drawable.getBounds());
                    ywc ywcVar = pwcVar.i0;
                    ywcVar.i = pwcVar.g0.c;
                    this.c = ywcVar;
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

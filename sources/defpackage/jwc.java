package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class jwc extends zn2 {
    public final lwc M;

    public jwc(lwc lwcVar) {
        super(2131232845, 0);
        this.M = lwcVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        lwc lwcVar = this.M;
        FrameLayout.LayoutParams layoutParams = lwcVar.Q;
        if (!lwcVar.j0) {
            this.x = 1.0f;
            if (lwcVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, lwcVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * lwcVar.b;
                    float f2 = lwcVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((lwcVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    lwcVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (lwcVar.i0 == null) {
                        lwcVar.i0 = new uwc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        lwcVar.m();
                    }
                    Drawable drawable = this.c;
                    lwcVar.i0.setBounds(drawable.getBounds());
                    uwc uwcVar = lwcVar.i0;
                    uwcVar.i = lwcVar.g0.c;
                    this.c = uwcVar;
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

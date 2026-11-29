package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class tjc extends View implements ul4 {
    public Paint a;
    public Paint b;
    public io c;
    public boolean d;
    public mn e;

    public final void a(long j, boolean z) {
        long j2 = j % 60;
        long j3 = (j - j2) / 60;
        StringBuilder sb = new StringBuilder(5);
        if (j3 < 10) {
            sb.append('0');
        }
        sb.append(j3);
        sb.append(':');
        if (j2 < 10) {
            sb.append('0');
        }
        sb.append(j2);
        this.c.t(sb, z, true);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.d = z;
        if (!z2) {
            mn mnVar = this.e;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            mnVar.e(true, f);
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        Paint paint = this.b;
        io ioVar = this.c;
        super.onDraw(canvas);
        mn mnVar = this.e;
        if (this.d) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = mnVar.e(false, f);
        float L = hm.L(12.66f) * e;
        float c = ioVar.c() + L;
        RectF rectF = hm.P;
        rectF.set(((getWidth() - c) / 2.0f) - hm.L(8.0f), hm.L(18.0f), ((getWidth() + c) / 2.0f) + hm.L(8.0f), hm.L(40.0f));
        canvas.drawRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), this.a);
        if (e > 0.0f) {
            paint.setAlpha((int) (Utilities.i((((float) Math.sin((((float) (System.currentTimeMillis() % 2000)) / 1000.0f) * 3.141592653589793d)) / 4.0f) + 0.75f, 1.0f, 0.0f) * 255.0f));
            invalidate();
            canvas.drawCircle(rectF.left + hm.L(10.66f), rectF.centerY(), hm.L(4.0f) * e, paint);
        }
        ioVar.setBounds((int) (rectF.left + L), ((int) rectF.top) - hm.L(1.0f), (int) rectF.right, (int) rectF.bottom);
        ioVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(45.0f), 1073741824));
    }

    @Override
    public void setInvert(float f) {
        this.a.setColor(co2.f(f, 1056964608, 268435456));
        this.c.u(co2.f(f, -1, -16777216));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

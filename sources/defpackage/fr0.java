package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class fr0 extends Drawable {
    public final ImageView a;
    public final Paint b;
    public final RectF c;
    public final long d;
    public final Drawable e;
    public boolean f;
    public float g;
    public boolean h;
    public final sn i;
    public final sn j;
    public final sn k;
    public ic9 l;

    public fr0(Context context, ImageView imageView) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new RectF();
        this.h = false;
        qz qzVar = new qz(this, (byte) 23);
        i63 i63Var = i63.h;
        this.i = new sn(qzVar, 320L, i63Var, 0);
        this.j = new sn(new qz(this, (byte) 23), 320L, i63Var, 0);
        this.k = new sn(new qz(this, (byte) 23), 320L, i63Var, 0);
        this.a = imageView;
        this.d = System.currentTimeMillis();
        this.e = h50.e(context, 2131232717);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        ic9 ic9Var;
        int i;
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        int centerX = bounds.centerX();
        int centerY = bounds.centerY();
        float e = this.k.e(this.h);
        float f3 = 0.0f;
        char c = 2;
        if (e < 1.0f) {
            float f4 = 1.0f - e;
            float f5 = (0.4f * f4) + 0.6f;
            canvas2.save();
            float f6 = centerX;
            float f7 = centerY;
            canvas2.scale(f5, f5, f6, f7);
            Drawable drawable = this.e;
            drawable.setBounds(oq1.z(2, centerX, drawable), oq1.y(2, centerY, drawable), oq1.w(2, centerX, drawable), oq1.j(2, centerY, drawable));
            drawable.setAlpha((int) (f4 * 255.0f));
            drawable.draw(canvas2);
            float M = nm.M(14.0f);
            int q1 = yle.q1(0.2f * f4, -1);
            Paint paint = this.b;
            paint.setColor(q1);
            canvas2.drawCircle(f6, f7, M, paint);
            float f8 = f4 * 1.0f;
            paint.setColor(yle.q1(f8, -1));
            float f9 = f6 - M;
            f2 = 255.0f;
            float f10 = f7 - M;
            float f11 = f6 + M;
            float f12 = f7 + M;
            RectF rectF = this.c;
            rectF.set(f9, f10, f11, f12);
            float e2 = this.i.e(this.f);
            paint.setColor(yle.q1((1.0f - e2) * f4 * 0.15f, -1));
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.d;
            canvas2.drawArc(rectF, (-(((((float) ((currentTimeMillis - j) % 600)) / 600.0f) - 1.0f) * 360.0f)) - 90.0f, -90.0f, false, paint);
            float currentTimeMillis2 = (((float) (System.currentTimeMillis() - j)) * 0.45f) % 5400.0f;
            float max = Math.max(0.0f, ((1520.0f * currentTimeMillis2) / 5400.0f) - 20.0f);
            int i2 = 0;
            while (i2 < 4) {
                qc4 qc4Var = yj2.h;
                float f13 = f3;
                qc4Var.getInterpolation((currentTimeMillis2 - (i2 * 1350)) / 667.0f);
                max += qc4Var.getInterpolation((currentTimeMillis2 - (i + 667)) / 667.0f) * 250.0f;
                i2++;
                f3 = f13;
                c = c;
            }
            f = f3;
            paint.setColor(yle.q1(f8, -1));
            canvas2 = canvas;
            canvas2.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, this.j.f(false, this.g)) * (-360.0f) * e2, false, paint);
            invalidateSelf();
            canvas2.restore();
        } else {
            f = 0.0f;
            f2 = 255.0f;
        }
        if (e > f && (ic9Var = this.l) != null) {
            int i3 = ic9Var.b / 2;
            int i4 = ic9Var.c / 2;
            ic9Var.setBounds(centerX - i3, centerY - i4, i3 + centerX, i4 + centerY);
            this.l.setAlpha((int) (e * f2));
            this.l.draw(canvas2);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return nm.M(40.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return nm.M(40.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

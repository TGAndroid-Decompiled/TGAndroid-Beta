package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import java.util.Arrays;
public final class hh0 {
    public int a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public hh0(vu vuVar) {
        this.h = vuVar;
        jo joVar = new jo(true, true, true);
        this.d = joVar;
        jo joVar2 = new jo(true, true, true);
        this.e = joVar2;
        this.f = new hn(vuVar, 0L, 300L, i83.h);
        this.b = false;
        joVar.L = true;
        joVar.w(cm.M(18.33f));
        joVar.B = 0.6f;
        joVar.x(cm.o());
        joVar.q(false);
        joVar.setCallback(vuVar);
        joVar.N = 9999999;
        joVar2.L = true;
        joVar2.w(cm.M(14.0f));
        joVar2.q(false);
        joVar2.setCallback(vuVar);
        joVar2.N = 9999999;
        this.g = vuVar.getContext().getResources().getDrawable(2131232889).mutate();
    }

    public final void a(long j, long j2, float[] fArr) {
        int i = this.a;
        int i2 = this.c;
        long[] jArr = (long[]) this.e;
        if (i2 == jArr.length) {
            int i3 = i2 << 1;
            this.e = Arrays.copyOf(jArr, i3);
            this.f = Arrays.copyOf((long[]) this.f, i3);
            int i4 = i3 * i;
            this.g = Arrays.copyOf((float[]) this.g, i4);
            this.h = Arrays.copyOf((float[]) this.h, i4);
        }
        float[] fArr2 = new float[Math.max(i, 1)];
        e(j, fArr2);
        System.arraycopy(fArr2, 0, (float[]) this.g, this.c * i, i);
        System.arraycopy(fArr, 0, (float[]) this.h, this.c * i, i);
        int i5 = this.c;
        ((long[]) this.e)[i5] = j;
        ((long[]) this.f)[i5] = j2;
        this.c = i5 + 1;
    }

    public final void b(Canvas canvas, float f, float f2, float f3) {
        Drawable drawable = (Drawable) this.g;
        vu vuVar = (vu) this.h;
        RectF rectF = vuVar.a;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.saveLayerAlpha(rectF, (int) (f3 * 255.0f), 31);
        jo joVar = (jo) this.d;
        float i = joVar.i();
        jo joVar2 = (jo) this.e;
        float i2 = joVar2.i();
        TextPaint textPaint = joVar2.a;
        float f4 = i2 * i;
        canvas.save();
        float f5 = 0.82f * f2;
        canvas.translate(0.0f, nk4.z(1.0f, vuVar.K, f5, -cm.M(1.0f)));
        canvas.translate(0.0f, (-cm.M(4.0f)) * f4);
        float U1 = cm.U1(1.0f, 0.86f, f4) * vuVar.K;
        canvas.scale(U1, U1, 0.0f, 0.0f);
        joVar.o(0.0f, 0.0f, f, f2);
        joVar.draw(canvas);
        canvas.restore();
        float d = ((hn) this.f).d(this.b);
        canvas.save();
        canvas.translate(0.0f, le9.e(1.0f, f4, cm.M(4.0f), (cm.M(14.0f) * f4) + ((1.0f - vuVar.K) * f5 * f4) + (-cm.M(1.0f))));
        float U12 = cm.U1(1.15f, 0.9f, f4) * vuVar.K;
        canvas.scale(U12, U12, 0.0f, 0.0f);
        joVar2.u(lq2.f(d, this.a, j6c.v0(null, j6c.k7, false)));
        if (d > 0.0f) {
            if (this.c != textPaint.getColor()) {
                int color = textPaint.getColor();
                this.c = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            drawable.setAlpha((int) (d * 255.0f));
            drawable.setBounds(0, ((int) (f2 - cm.M(16.0f))) / 2, cm.M(16.0f), ((int) (cm.M(16.0f) + f2)) / 2);
            drawable.draw(canvas);
        }
        joVar2.o(cm.M(20.0f) * d, 0.0f, f, f2);
        joVar2.draw(canvas);
        canvas.restore();
        rectF.set(f - cm.M(12.0f), 0.0f, f, f2);
        vuVar.v0.n(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }

    public final Bitmap c(int i, int i2) {
        Canvas canvas;
        Paint paint = (Paint) this.g;
        RectF rectF = (RectF) this.f;
        int u0 = j6c.u0(j6c.X5, (f6c) this.h);
        int i3 = (i + i2) << 10;
        if (i3 == this.a && !this.b) {
            if (u0 != this.c && (canvas = (Canvas) this.e) != null && ((Bitmap) this.d) != null) {
                this.c = u0;
                canvas.drawColor(u0, PorterDuff.Mode.SRC);
                ((Canvas) this.e).drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
            }
        } else {
            this.b = false;
            this.a = i3;
            this.d = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            this.e = new Canvas((Bitmap) this.d);
            rectF.set(0.0f, 0.0f, i2, i);
            this.c = u0;
            ((Canvas) this.e).drawColor(u0);
            ((Canvas) this.e).drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
        }
        return (Bitmap) this.d;
    }

    public final void d(float[] fArr) {
        int i = this.a;
        int i2 = this.c;
        if (i2 == 0) {
            System.arraycopy((float[]) this.d, 0, fArr, 0, i);
        } else {
            System.arraycopy((float[]) this.h, (i2 - 1) * i, fArr, 0, i);
        }
    }

    public final float[] e(long j, float[] fArr) {
        float f;
        float d;
        int i = this.a;
        int i2 = this.c - 1;
        int i3 = -1;
        int i4 = 0;
        while (i4 <= i2) {
            int i5 = (i4 + i2) >>> 1;
            if (((long[]) this.e)[i5] <= j) {
                i4 = i5 + 1;
                i3 = i5;
            } else {
                i2 = i5 - 1;
            }
        }
        if (i3 < 0) {
            System.arraycopy((float[]) this.d, 0, fArr, 0, i);
            return fArr;
        }
        long j2 = ((long[]) this.f)[i3];
        if (j2 <= 0) {
            f = 1.0f;
        } else {
            f = ((float) (j - ((long[]) this.e)[i3])) / ((float) j2);
        }
        if (this.b) {
            d = z5a.d(f, 0.3f, 0.0f, 0.2f);
        } else {
            d = z5a.d(f, 0.25f, 0.1f, 0.25f);
        }
        int i6 = i3 * i;
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = i6 + i7;
            float f2 = ((float[]) this.g)[i8];
            fArr[i7] = nk4.z(((float[]) this.h)[i8], f2, d, f2);
        }
        return fArr;
    }

    public hh0(boolean z, float[] fArr) {
        this.e = new long[4];
        this.f = new long[4];
        int length = fArr.length;
        this.a = length;
        this.d = fArr;
        this.b = z;
        int i = length << 2;
        this.g = new float[i];
        this.h = new float[i];
    }

    public hh0(f6c f6cVar) {
        this.f = new RectF();
        Paint paint = new Paint(1);
        this.g = paint;
        this.a = 0;
        this.b = true;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.h = f6cVar;
    }
}

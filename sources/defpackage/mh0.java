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
public final class mh0 {
    public int a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public mh0(fv fvVar) {
        this.h = fvVar;
        uo uoVar = new uo(true, true, true);
        this.d = uoVar;
        uo uoVar2 = new uo(true, true, true);
        this.e = uoVar2;
        this.f = new sn(fvVar, 0L, 300L, i63.h);
        this.b = false;
        uoVar.L = true;
        uoVar.w(nm.M(18.33f));
        uoVar.B = 0.6f;
        uoVar.x(nm.o());
        uoVar.q(false);
        uoVar.setCallback(fvVar);
        uoVar.N = 9999999;
        uoVar2.L = true;
        uoVar2.w(nm.M(14.0f));
        uoVar2.q(false);
        uoVar2.setCallback(fvVar);
        uoVar2.N = 9999999;
        this.g = fvVar.getContext().getResources().getDrawable(2131232890).mutate();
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
        fv fvVar = (fv) this.h;
        RectF rectF = fvVar.a;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.saveLayerAlpha(rectF, (int) (f3 * 255.0f), 31);
        uo uoVar = (uo) this.d;
        float i = uoVar.i();
        uo uoVar2 = (uo) this.e;
        float i2 = uoVar2.i();
        TextPaint textPaint = uoVar2.a;
        float f4 = i2 * i;
        canvas.save();
        float f5 = 0.82f * f2;
        canvas.translate(0.0f, sh4.z(1.0f, fvVar.K, f5, -nm.M(1.0f)));
        canvas.translate(0.0f, (-nm.M(4.0f)) * f4);
        float V1 = nm.V1(1.0f, 0.86f, f4) * fvVar.K;
        canvas.scale(V1, V1, 0.0f, 0.0f);
        uoVar.o(0.0f, 0.0f, f, f2);
        uoVar.draw(canvas);
        canvas.restore();
        float e = ((sn) this.f).e(this.b);
        canvas.save();
        canvas.translate(0.0f, y69.d(1.0f, f4, nm.M(4.0f), (nm.M(14.0f) * f4) + ((1.0f - fvVar.K) * f5 * f4) + (-nm.M(1.0f))));
        float V12 = nm.V1(1.15f, 0.9f, f4) * fvVar.K;
        canvas.scale(V12, V12, 0.0f, 0.0f);
        uoVar2.u(so2.f(e, this.a, yle.v0(null, yle.k7, false)));
        if (e > 0.0f) {
            if (this.c != textPaint.getColor()) {
                int color = textPaint.getColor();
                this.c = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            drawable.setAlpha((int) (e * 255.0f));
            drawable.setBounds(0, ((int) (f2 - nm.M(16.0f))) / 2, nm.M(16.0f), ((int) (nm.M(16.0f) + f2)) / 2);
            drawable.draw(canvas);
        }
        uoVar2.o(nm.M(20.0f) * e, 0.0f, f, f2);
        uoVar2.draw(canvas);
        canvas.restore();
        rectF.set(f - nm.M(12.0f), 0.0f, f, f2);
        fvVar.v0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }

    public final Bitmap c(int i, int i2) {
        Canvas canvas;
        Paint paint = (Paint) this.g;
        RectF rectF = (RectF) this.f;
        int u0 = yle.u0(yle.X5, (ule) this.h);
        int i3 = (i + i2) << 10;
        if (i3 == this.a && !this.b) {
            if (u0 != this.c && (canvas = (Canvas) this.e) != null && ((Bitmap) this.d) != null) {
                this.c = u0;
                canvas.drawColor(u0, PorterDuff.Mode.SRC);
                ((Canvas) this.e).drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
            }
        } else {
            this.b = false;
            this.a = i3;
            this.d = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            this.e = new Canvas((Bitmap) this.d);
            rectF.set(0.0f, 0.0f, i2, i);
            this.c = u0;
            ((Canvas) this.e).drawColor(u0);
            ((Canvas) this.e).drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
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
            d = qz9.d(f, 0.3f, 0.0f, 0.2f);
        } else {
            d = qz9.d(f, 0.25f, 0.1f, 0.25f);
        }
        int i6 = i3 * i;
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = i6 + i7;
            float f2 = ((float[]) this.g)[i8];
            fArr[i7] = sh4.z(((float[]) this.h)[i8], f2, d, f2);
        }
        return fArr;
    }

    public mh0(boolean z, float[] fArr) {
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

    public mh0(ule uleVar) {
        this.f = new RectF();
        Paint paint = new Paint(1);
        this.g = paint;
        this.a = 0;
        this.b = true;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.h = uleVar;
    }
}

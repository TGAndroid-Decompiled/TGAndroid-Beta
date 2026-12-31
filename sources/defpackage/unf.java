package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
public final class unf extends View {
    public float H;
    public float I;
    public float J;
    public boolean K;
    public boolean L;
    public final snf M;
    public final snf N;
    public float[] O;
    private final Path P;
    public final Paint a;
    public final Paint b;
    public final TextPaint c;
    private final Path d;
    public final ArrayList e;
    public tnf f;
    public float h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public long y;

    public unf(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.d = new Path();
        this.e = new ArrayList();
        this.h = 1.0f;
        this.n = 1.0f;
        this.J = Float.NaN;
        this.M = new Runnable(this) {
            public final unf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                unf unfVar = this.b;
                switch (b) {
                    case 0:
                        unfVar.setShown(false);
                        return;
                    default:
                        unfVar.x = false;
                        unfVar.invalidate();
                        return;
                }
            }
        };
        this.N = new Runnable(this) {
            public final unf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                unf unfVar = this.b;
                switch (b) {
                    case 0:
                        unfVar.setShown(false);
                        return;
                    default:
                        unfVar.x = false;
                        unfVar.invalidate();
                        return;
                }
            }
        };
        this.P = new Path();
        textPaint.setTypeface(Typeface.create("sans-serif", 0));
        textPaint.setTextAlign(Paint.Align.CENTER);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1795162112);
    }

    public static String c(float f) {
        if (Math.abs(f - Math.round(f)) < 0.05f) {
            Locale locale = Locale.US;
            return vp1.o(Math.round(f), "×");
        }
        return String.format(Locale.US, "%.1f×", Float.valueOf(f));
    }

    public static float e(float f) {
        return (float) (Math.log(f) / 0.6931471805599453d);
    }

    public static String f(float f) {
        if (Math.abs(f - Math.round(f)) < 0.05f) {
            return String.valueOf(Math.round(f));
        }
        Locale locale = Locale.US;
        return loa.k(Math.round(f * 10.0f) % 10, ".");
    }

    public final float a(float f) {
        float[] fArr = this.O;
        if (fArr == null) {
            return 1.0f;
        }
        int length = fArr.length;
        float f2 = ((float) ((((f / 6.283185307179586d) % 1.0d) + 1.0d) % 1.0d)) * length;
        int i = (int) f2;
        int i2 = i % length;
        int i3 = (i2 + 1) % length;
        float f3 = f2 - i;
        float f4 = fArr[i2];
        return of4.A(fArr[i3], f4, f3, f4);
    }

    public final float b(float f, float f2, float f3) {
        if (this.O == null) {
            return 1.0f;
        }
        float max = f2 / Math.max(1.0f, f3);
        return Math.min(a(f), Math.min(a(f - max), a(f + max)));
    }

    public final boolean d(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.unf.d(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float min;
        float f;
        float f2;
        boolean z;
        Paint paint;
        boolean z2;
        int i;
        int i2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        boolean z3;
        Canvas canvas2 = canvas;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.y;
        if (j == 0) {
            min = 0.016666668f;
        } else {
            min = Math.min(0.033f, ((float) (uptimeMillis - j)) / 1000.0f);
        }
        this.y = uptimeMillis;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.x) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float f8 = this.r;
        this.r = (Math.min(1.0f, min * 14.0f) * (f - f8)) + f8;
        float f9 = this.s;
        this.s = (Math.min(1.0f, min * 16.0f) * (f2 - f9)) + f9;
        if (Math.abs(this.r - f) <= 0.004f && Math.abs(this.s - f2) <= 0.004f) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.r = f;
            this.s = f2;
        }
        if (this.r > 0.004f && this.h > 1.01f) {
            float width = getWidth();
            float height = getHeight();
            float min2 = Math.min(width, height) / 2.0f;
            float f10 = width / 2.0f;
            float f11 = height / 2.0f;
            float M = pm.M(1.0f);
            float e = e(this.n);
            float f12 = 20.0f * M;
            float f13 = min2 - f12;
            float f14 = (1.0f - this.s) * this.r;
            int i3 = (f14 > 0.01f ? 1 : (f14 == 0.01f ? 0 : -1));
            TextPaint textPaint = this.c;
            if (i3 > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList = this.e;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    float floatValue = ((Float) arrayList.get(i4)).floatValue();
                    float e2 = (e(floatValue) - e) * 34.0f * M;
                    float f15 = (float) (1.5707963267948966d - (e2 / f13));
                    float f16 = 19.0f * M;
                    float b = (b(f15, f16, f13) * min2) - f12;
                    float f17 = f12;
                    float f18 = f13;
                    double d = f15;
                    float cos = (((float) Math.cos(d)) * b) + f10;
                    float sin = (((float) Math.sin(d)) * b) + f11;
                    float max = Math.max(0.0f, 1.0f - (Math.abs(e2) / (0.9f * f18)));
                    if (max <= 0.0f) {
                        f6 = f10;
                        f7 = f14;
                    } else {
                        float f19 = Float.MAX_VALUE;
                        f6 = f10;
                        f7 = f14;
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < arrayList.size()) {
                            int i7 = i5;
                            float abs = Math.abs(e(((Float) arrayList.get(i5)).floatValue()) - e(this.n));
                            if (abs < f19) {
                                f19 = abs;
                                i6 = i7;
                            }
                            i5 = i7 + 1;
                        }
                        if (i4 == i6 && Math.abs(e2) < 17.0f * M) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        canvas2.save();
                        canvas2.rotate((float) Math.toDegrees(1.5707963267948966d - d), cos, sin);
                        float f20 = (0.15f * max) + 0.85f;
                        canvas2.scale(f20, f20, cos, sin);
                        if (z3) {
                            Paint paint2 = this.b;
                            paint2.setAlpha((int) (f7 * 107.0f));
                            canvas2.drawCircle(cos, sin, f16, paint2);
                            textPaint.setTextSize(M * 16.0f);
                            textPaint.setColor(-9390);
                            textPaint.setAlpha((int) (f7 * 255.0f * max));
                            canvas2.drawText(c(this.n), cos, (5.5f * M) + sin, textPaint);
                        } else {
                            textPaint.setTextSize(15.0f * M);
                            textPaint.setColor(-1);
                            textPaint.setAlpha((int) (f7 * 230.0f * max));
                            textPaint.setShadowLayer(3.0f * M, 0.0f, M, 1711276032);
                            canvas2.drawText(f(floatValue), cos, (M * 5.0f) + sin, textPaint);
                            textPaint.clearShadowLayer();
                        }
                        canvas2.restore();
                    }
                    i4++;
                    f12 = f17;
                    f13 = f18;
                    f10 = f6;
                    f14 = f7;
                }
            }
            float f21 = f10;
            float f22 = this.s;
            if (f22 > 0.01f) {
                float f23 = 5.0f * M;
                float f24 = min2 - f23;
                float f25 = f22 * this.r;
                float e3 = e(this.h);
                int i8 = 0;
                while (true) {
                    int round = Math.round(e3 * 10.0f);
                    paint = this.a;
                    if (i8 > round) {
                        break;
                    }
                    float f26 = i8 / 10.0f;
                    float g = of4.g(f26, e, 30.0f, M);
                    float f27 = min2;
                    float f28 = (float) (1.5707963267948966d - (g / f24));
                    float f29 = 1.1f;
                    float max2 = Math.max(0.0f, 1.0f - (Math.abs(g) / (f24 * 1.1f)));
                    if (max2 <= 0.0f) {
                        f3 = M;
                        f4 = e;
                        f5 = f21;
                    } else {
                        if (i8 % 10 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i = 12;
                        } else {
                            i = 7;
                        }
                        float f30 = i * M * max2;
                        if (z2) {
                            f29 = 1.6f;
                        }
                        paint.setStrokeWidth(f29 * M);
                        paint.setColor(-1);
                        if (z2) {
                            i2 = 255;
                        } else {
                            i2 = 170;
                        }
                        paint.setAlpha((int) (i2 * f25 * max2));
                        double d2 = f28;
                        float cos2 = (float) Math.cos(d2);
                        float sin2 = (float) Math.sin(d2);
                        float a = (a(f28) * f27) - f23;
                        float f31 = a - f30;
                        f3 = M;
                        f4 = e;
                        f5 = f21;
                        canvas2 = canvas;
                        canvas2.drawLine((cos2 * a) + f21, (sin2 * a) + f11, (cos2 * f31) + f21, (f31 * sin2) + f11, paint);
                        if (z2 && Math.abs(g) > f3 * 30.0f) {
                            textPaint.setTextSize(f3 * 11.0f);
                            textPaint.setColor(-1);
                            textPaint.setAlpha((int) (220.0f * f25 * max2));
                            float b2 = ((b(f28, 8.0f * f3, f24) * f27) - f23) - (24.0f * f3);
                            canvas2.drawText(f((float) Math.pow(2.0d, f26)), (cos2 * b2) + f5, (4.0f * f3) + (sin2 * b2) + f11, textPaint);
                        }
                    }
                    i8++;
                    f21 = f5;
                    min2 = f27;
                    M = f3;
                    e = f4;
                }
                float f32 = M;
                float f33 = min2;
                float f34 = f21;
                this.d.rewind();
                float b3 = ((b(1.5707964f, f32 * 12.0f, f24) * f33) + f11) - f23;
                float f35 = (f32 * 2.0f) + b3;
                this.d.moveTo(f34 - f23, f35);
                this.d.lineTo(f34 + f23, f35);
                this.d.lineTo(f34, b3 - f23);
                this.d.close();
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(-9390);
                int i9 = (int) (f25 * 255.0f);
                paint.setAlpha(i9);
                canvas2.drawPath(this.d, paint);
                paint.setStyle(Paint.Style.STROKE);
                textPaint.setTextSize(f32 * 14.0f);
                textPaint.setColor(-9390);
                textPaint.setAlpha(i9);
                canvas2.drawText(c(this.n), f34, b3 - (22.0f * f32), textPaint);
            }
            if (z) {
                invalidate();
            }
        } else if (z) {
            invalidate();
        }
    }

    public void setListener(tnf tnfVar) {
        this.f = tnfVar;
    }

    public void setMaxRatio(float f) {
        this.h = Math.max(1.0f, f);
        ArrayList arrayList = this.e;
        arrayList.clear();
        for (float f2 = 1.0f; f2 <= this.h + 0.01f; f2 *= 2.0f) {
            arrayList.add(Float.valueOf(f2));
        }
        invalidate();
    }

    public void setRatio(float f) {
        this.n = f;
        invalidate();
    }

    public void setShape(float[] fArr) {
        this.O = fArr;
        invalidate();
    }

    public void setShown(boolean z) {
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (!z) {
            this.x = false;
        }
        snf snfVar = this.M;
        removeCallbacks(snfVar);
        if (z) {
            postDelayed(snfVar, 5000L);
        }
        this.y = 0L;
        invalidate();
    }
}

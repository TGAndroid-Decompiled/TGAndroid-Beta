package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
public final class lsa extends View {
    public final String E;
    public final gk0 F;
    public final gk0 G;
    public long H;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    private final Path f;
    public final Paint h;
    public final Drawable n;
    public final int r;
    public final boolean s;
    public LinearGradient w;
    public LinearGradient x;
    public int y;

    public lsa(int i, trb trbVar, Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.b = paint3;
        Paint paint4 = new Paint(1);
        this.c = paint4;
        this.d = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        this.f = new Path();
        this.h = new Paint(1);
        this.E = xd6.M0(2131744946, null).concat(" · ");
        this.F = new gk0(12, -1);
        this.G = new gk0(11, -1);
        int v0 = xrb.v0(i, trbVar);
        this.r = v0;
        this.s = hl.B(xrb.v0(xrb.d6, trbVar)) >= 0.5f;
        xrb.v0(xrb.j5, trbVar);
        paint.setColor(v0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(hl.O(1.6f));
        paint3.setColor(v0);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeWidth(hl.O(3.0f));
        textPaint.setTextSize(hl.M(17.0f));
        Drawable mutate = activity.getResources().getDrawable(2131231514).mutate();
        this.n = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public static float a(float f) {
        return dp1.g((((float) Math.sin((f * 0.113f) + 0.4f)) * 0.5f) + 0.5f, 0.2f, (((((float) Math.sin((0.053f * f) + 1.7f)) * 0.5f) + 0.5f) * 0.35f) + (((((float) Math.sin(0.021f * f)) * 0.5f) + 0.5f) * 0.45f), 0.82f, 0.18f);
    }

    public final int b() {
        boolean z = this.s;
        int i = this.r;
        if (z) {
            return fn2.f(0.18f, i, -16777216);
        }
        return fn2.f(0.22f, i, -1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        long min;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        boolean z;
        float f16;
        float f17;
        float f18;
        int i2;
        float M;
        float M2;
        float f19;
        int f20;
        boolean z2;
        float f21;
        float e;
        float f22;
        float f23;
        int i3;
        float f24;
        float f25;
        float f26;
        float f27;
        int i4;
        int i5;
        float f28;
        float f29;
        float f30;
        float f31;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0) {
            return;
        }
        float uptimeMillis = ((float) (SystemClock.uptimeMillis() % 1000000)) / 1000.0f;
        float f32 = width;
        float f33 = f32 / 2.0f;
        float f34 = height;
        float f35 = f34 / 2.0f;
        float M3 = hl.M(36.0f);
        float M4 = uptimeMillis * hl.M(36.3f);
        float M5 = (f33 - M3) - hl.M(6.0f);
        float M6 = f33 + M3 + hl.M(10.0f);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f32, f34, null);
        float M7 = hl.M(6.0f);
        float f36 = (M5 - M7) + (M4 % M7);
        while (true) {
            float f37 = f36;
            f = f33;
            f2 = M4;
            float f38 = 0.5f;
            if (f36 <= (-M7)) {
                break;
            }
            float f39 = f37 - f2;
            float f40 = M5 - f37;
            float x = uv6.x(f40, hl.M(34.0f), 1.0f, 0.0f);
            float A = irb.A(x, 0.5f, 0.5f, (a(f39) * hl.M(24.0f)) + hl.M(5.0f));
            Paint paint = this.b;
            paint.setAlpha((int) irb.A(x, 0.8f, 0.2f, 255.0f));
            if (x > 0.35f) {
                float max = Math.max(0.0f, Math.min(1.0f, 1.0f - (f40 / hl.M(30.0f))));
                float B = irb.B(max, 2.0f, 3.0f, max * max);
                if (B < 0.01f) {
                    float f41 = A / 2.0f;
                    f30 = M7;
                    canvas.drawLine(f37, f35 - f41, f37, f35 + f41, paint);
                    f29 = f37;
                    f28 = uptimeMillis;
                } else {
                    f29 = f37;
                    f30 = M7;
                    float max2 = Math.max(hl.M(8.0f), f - f29);
                    this.f.rewind();
                    int i6 = 0;
                    while (i6 <= 8) {
                        float f42 = ((i6 / 8.0f) - f38) * A;
                        float f43 = f38;
                        float f44 = uptimeMillis;
                        double d = f42 / max2;
                        int i7 = i6;
                        float A2 = se4.A(f - (((float) Math.cos(d)) * max2), f29, B, f29);
                        float sin = (((((((float) Math.sin(d)) * max2) + f35) - f35) - f42) * B) + f35 + f42;
                        Path path = this.f;
                        if (i7 == 0) {
                            path.moveTo(A2, sin);
                        } else {
                            path.lineTo(A2, sin);
                        }
                        i6 = i7 + 1;
                        f38 = f43;
                        uptimeMillis = f44;
                    }
                    f28 = uptimeMillis;
                    Paint paint2 = this.h;
                    paint2.set(paint);
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeCap(Paint.Cap.ROUND);
                    paint2.setStrokeJoin(Paint.Join.ROUND);
                    canvas.drawPath(this.f, paint2);
                }
            } else {
                f28 = uptimeMillis;
                f29 = f37;
                f30 = M7;
                float f45 = 1.0f - (x / 0.35f);
                float f46 = 2.0f;
                float B2 = irb.B(f45, 2.0f, 3.0f, f45 * f45);
                float alpha = paint.getAlpha();
                float max3 = Math.max(hl.O(0.8f), (paint.getStrokeWidth() / 2.0f) * (1.0f - (B2 * 0.5f)));
                int i8 = 0;
                while (i8 < 5) {
                    float f47 = i8;
                    float f48 = ((f47 / 4.0f) * f46) - 1.0f;
                    float signum = Math.signum(f48);
                    int i9 = i8;
                    float f49 = A;
                    float x2 = b00.x((float) Math.sin((f47 * 2.1f) + (0.37f * f39)), hl.M(1.5f), B2, (((Math.abs(f48) * hl.M(6.0f)) + hl.M(10.0f)) * signum * B2) + uv6.d(f48, A, 2.0f, f35));
                    float abs = (((Math.abs(f48) * 0.4f) + 0.6f) * hl.M(4.0f) * B2) + f29;
                    if (f48 == 0.0f) {
                        f31 = 1.0f - B2;
                    } else {
                        f31 = 1.0f - (B2 * 0.6f);
                    }
                    paint.setAlpha((int) (f31 * alpha));
                    canvas.drawCircle(abs, x2, max3, paint);
                    i8 = i9 + 1;
                    A = f49;
                    f46 = 2.0f;
                }
                paint.setAlpha((int) alpha);
            }
            f36 = f29 - f30;
            M7 = f30;
            f33 = f;
            M4 = f2;
            uptimeMillis = f28;
        }
        Canvas canvas2 = canvas;
        float f50 = uptimeMillis;
        LinearGradient linearGradient = this.x;
        TextPaint textPaint = this.e;
        if (linearGradient != null && this.y == width) {
            f3 = M6;
        } else {
            LinearGradient linearGradient2 = new LinearGradient(M6, 0.0f, M6 + 1.0f, 0.0f, b(), b(), Shader.TileMode.CLAMP);
            f3 = M6;
            this.x = linearGradient2;
            textPaint.setShader(linearGradient2);
        }
        canvas2.save();
        canvas2.clipRect(f3, 0.0f, f32, f34);
        String str = this.E;
        float measureText = textPaint.measureText(str);
        float descent = f35 - ((textPaint.descent() + textPaint.ascent()) / 2.0f);
        for (float M8 = (f3 + hl.M(4.0f)) - (measureText - ((hl.M(55.0f) * f50) % measureText)); M8 < f32; M8 += measureText) {
            canvas2.drawText(str, M8, descent, textPaint);
        }
        canvas2.restore();
        LinearGradient linearGradient3 = this.w;
        Paint paint3 = this.c;
        if (linearGradient3 != null && this.y == width) {
            f10 = f3;
            f6 = f35;
            i = saveLayer;
            f4 = f34;
            f5 = M3;
            f7 = f2;
            f8 = 2.0f;
            f9 = descent;
        } else {
            this.y = width;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            f4 = f34;
            f5 = M3;
            i = saveLayer;
            f6 = f35;
            f7 = f2;
            f8 = 2.0f;
            f9 = descent;
            LinearGradient linearGradient4 = new LinearGradient(0.0f, 0.0f, f32, 0.0f, new int[]{0, -16777216, -16777216, 0}, new float[]{0.0f, 0.22f, 0.78f, 1.0f}, tileMode);
            this.w = linearGradient4;
            paint3.setShader(linearGradient4);
            f10 = f3;
            LinearGradient linearGradient5 = new LinearGradient(f10, 0.0f, f3 + 1.0f, 0.0f, b(), b(), tileMode);
            this.x = linearGradient5;
            textPaint.setShader(linearGradient5);
        }
        float f51 = f6;
        canvas2.drawRect(0.0f, 0.0f, f32, f4, paint3);
        canvas2.restoreToCount(i);
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.H;
        if (j == 0) {
            min = 16;
        } else {
            min = Math.min(64L, uptimeMillis2 - j);
        }
        this.H = uptimeMillis2;
        gk0 gk0Var = this.F;
        float f52 = gk0Var.a;
        Paint paint4 = gk0Var.d;
        int i10 = (f52 > 0.0f ? 1 : (f52 == 0.0f ? 0 : -1));
        int i11 = this.r;
        boolean z3 = this.s;
        gk0 gk0Var2 = this.G;
        if (i10 == 0) {
            gk0Var2.a = hl.M(1.0f) + f5;
            f11 = 1.0f;
            f12 = 0.6f;
            gk0Var2.b = (hl.M(12.0f) * 0.6f) + hl.M(1.0f) + f5;
            gk0Var.a = hl.M(7.0f) + f5;
            gk0Var.b = (hl.M(12.0f) * 0.6f) + hl.M(7.0f) + f5;
            gk0Var2.b();
            gk0Var.b();
            if (z3) {
                i4 = 20;
            } else {
                i4 = 48;
            }
            paint4.setColor(fn2.o(i11, i4));
            Paint paint5 = gk0Var2.d;
            if (z3) {
                i5 = 32;
            } else {
                i5 = 72;
            }
            paint5.setColor(fn2.o(i11, i5));
        } else {
            f11 = 1.0f;
            f12 = 0.6f;
        }
        float a = (a(-f7) * f12) + 0.25f;
        gk0Var.d(true, a);
        gk0Var2.d(false, a);
        gk0Var.f(min);
        gk0Var2.f(min);
        float f53 = 0.5f;
        gk0Var.e(gk0Var.t, 0.5f);
        gk0Var2.e(gk0Var2.t, 0.5f);
        canvas2.save();
        float f54 = (gk0Var.t * 0.5f) + 0.878f;
        canvas2.scale(f54, f54, f, f51);
        gk0Var.a(f, f51, canvas2, paint4);
        canvas2.restore();
        canvas2.save();
        float f55 = (gk0Var2.t * 0.5f) + 0.926f;
        canvas2.scale(f55, f55, f, f51);
        gk0Var2.a(f, f51, canvas2, gk0Var2.d);
        canvas2.restore();
        int i12 = 0;
        while (i12 < 96) {
            double d2 = i12;
            float abs2 = (float) (Math.abs(Math.sin(78.233d * d2) * 43758.5453d) % 1.0d);
            float abs3 = (float) (Math.abs(Math.sin((d2 * 12.9898d) + 4.1d) * 43758.5453d) % 1.0d);
            float f56 = (((abs3 * 7.0f) + f50) / ((1.6f * abs2) + 2.4f)) % f11;
            if (abs3 > f53) {
                f13 = f11;
            } else {
                f13 = -1.0f;
            }
            int i13 = (f56 > 0.55f ? 1 : (f56 == 0.55f ? 0 : -1));
            float f57 = f53;
            if (i13 < 0) {
                float f58 = f56 / 0.55f;
                f15 = 0.55f;
                float f59 = f58 * f58;
                f16 = 0.45f;
                z = z3;
                float g = dp1.g(abs2, 0.4f, f12, ((1.25f * f59) + 0.15f) * f13 * 3.1415927f, 3.1415927f);
                float A3 = se4.A(f11, f59, (hl.M(18.0f) * abs2) + hl.M(34.0f), hl.M(4.0f) + f5);
                float f60 = f5;
                double d3 = g;
                float sin2 = f51 - (((abs2 * 0.2f) + 0.62f) * (((float) Math.sin(d3)) * A3));
                float M9 = (M5 - hl.M(f8)) - (hl.M(10.0f) * abs2);
                float g2 = dp1.g(hl.M(12.0f), abs3, hl.M(f8), f13, f51);
                float min2 = Math.min(1.0f, f58 / 0.35f);
                float f61 = f8;
                f17 = f60;
                f14 = abs3;
                float B3 = irb.B(min2, f61, 3.0f, min2 * min2);
                float A4 = se4.A((((float) Math.cos(d3)) * A3) + f, M9, B3, M9);
                M2 = se4.A(sin2, g2, B3, g2);
                M = A4;
                f18 = f61;
                i2 = i12;
            } else {
                f14 = abs3;
                f15 = 0.55f;
                z = z3;
                float f62 = f8;
                f16 = 0.45f;
                f17 = f5;
                float f63 = (f56 - 0.55f) / 0.45f;
                float f64 = f11 - f63;
                float f65 = f11 - (f64 * f64);
                float M10 = (hl.M(16.0f) * f65) + f17 + hl.M(3.0f);
                double d4 = (f11 - f65) * f13 * 0.55f * 3.1415927f;
                f18 = f62;
                i2 = i12;
                float cos = (((float) Math.cos(d4)) * M10) + f;
                float v = dp1.v((float) Math.sin(d4), M10, 0.7f, f51);
                float f66 = f63 * f63;
                M = cos + ((((hl.M(26.0f) * abs2) + (f10 + hl.M(8.0f))) - cos) * f66);
                M2 = (((((f14 - f57) * hl.M(4.0f)) + (f9 - hl.M(6.0f))) - v) * f66) + v;
            }
            float sin3 = (float) Math.sin(f56 * 3.141592653589793d);
            if (i13 < 0) {
                f19 = 1.0f;
                f11 = 1.0f;
            } else {
                f11 = 1.0f;
                f19 = 1.0f - (((f56 - f15) / f16) * f57);
            }
            float f67 = sin3 * f19;
            if (z) {
                f20 = fn2.f(f14 * 0.15f, i11, -16777216);
            } else {
                f20 = fn2.f((f14 * 0.25f) + 0.12f, i11, -1);
            }
            Paint paint6 = this.d;
            paint6.setColor(f20);
            if (abs2 > 0.87f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                e = hl.O(1.1f);
                f21 = 0.6f;
            } else {
                f21 = 0.6f;
                e = dp1.e(0.6f, abs2, hl.O(f57));
            }
            if (z2) {
                i3 = i2;
                float sin4 = (((float) Math.sin((f50 * 6.0f) + i2)) * 0.4f) + f21;
                if (!z) {
                    paint6.setAlpha((int) (70.0f * f67 * sin4));
                    canvas2.drawCircle(M, M2, 3.2f * e, paint6);
                }
                paint6.setAlpha((int) (f67 * 255.0f * sin4));
                f23 = 0.6f;
                paint6.setStrokeWidth(hl.O(0.6f));
                float f68 = e * 3.0f * sin4;
                float f69 = f18;
                f26 = e;
                f27 = abs2;
                f24 = f69;
                canvas2.drawLine(M - f68, M2, M + f68, M2, paint6);
                float f70 = M;
                f22 = M;
                f25 = M2;
                canvas2 = canvas;
                canvas2.drawLine(f22, M2 - f68, f70, M2 + f68, paint6);
            } else {
                f22 = M;
                f23 = f21;
                i3 = i2;
                f24 = f18;
                f25 = M2;
                f26 = e;
                f27 = abs2;
            }
            paint6.setAlpha((int) irb.A(f27, f15, f16, f67 * 255.0f));
            canvas2.drawCircle(f22, f25, f26, paint6);
            i12 = i3 + 1;
            z3 = z;
            f5 = f17;
            f12 = f23;
            f53 = f57;
            f8 = f24;
        }
        canvas2.drawCircle(f, f51, f5, this.a);
        float M11 = hl.M(30.0f) / f8;
        Drawable drawable = this.n;
        drawable.setBounds((int) (f - M11), (int) (f51 - M11), (int) (f + M11), (int) (f51 + M11));
        drawable.draw(canvas2);
        invalidate();
    }
}

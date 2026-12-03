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
public final class jua extends View {
    public final String E;
    public final el0 F;
    public final el0 G;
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

    public jua(int i, stb stbVar, Activity activity) {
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
        this.E = qf6.M0(2131744938, null).concat(" · ");
        this.F = new el0(12, -1);
        this.G = new el0(11, -1);
        int v0 = wtb.v0(i, stbVar);
        this.r = v0;
        this.s = pl.B(wtb.v0(wtb.d6, stbVar)) >= 0.5f;
        wtb.v0(wtb.j5, stbVar);
        paint.setColor(v0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pl.O(1.6f));
        paint3.setColor(v0);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeWidth(pl.O(3.0f));
        textPaint.setTextSize(pl.M(17.0f));
        Drawable mutate = activity.getResources().getDrawable(2131231514).mutate();
        this.n = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public static float a(float f) {
        return dq1.h((((float) Math.sin((f * 0.113f) + 0.4f)) * 0.5f) + 0.5f, 0.2f, (((((float) Math.sin((0.053f * f) + 1.7f)) * 0.5f) + 0.5f) * 0.35f) + (((((float) Math.sin(0.021f * f)) * 0.5f) + 0.5f) * 0.45f), 0.82f, 0.18f);
    }

    public final int b() {
        boolean z = this.s;
        int i = this.r;
        if (z) {
            return mo2.f(0.18f, i, -16777216);
        }
        return mo2.f(0.22f, i, -1);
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
        float f22;
        float f23;
        float f24;
        int i3;
        float f25;
        float f26;
        float f27;
        float f28;
        int i4;
        int i5;
        float f29;
        float f30;
        float f31;
        float f32;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0) {
            return;
        }
        float uptimeMillis = ((float) (SystemClock.uptimeMillis() % 1000000)) / 1000.0f;
        float f33 = width;
        float f34 = f33 / 2.0f;
        float f35 = height;
        float f36 = f35 / 2.0f;
        float M3 = pl.M(36.0f);
        float M4 = uptimeMillis * pl.M(36.3f);
        float M5 = (f34 - M3) - pl.M(6.0f);
        float M6 = f34 + M3 + pl.M(10.0f);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f33, f35, null);
        float M7 = pl.M(6.0f);
        float f37 = (M5 - M7) + (M4 % M7);
        while (true) {
            float f38 = f37;
            f = f34;
            f2 = M4;
            float f39 = 0.5f;
            if (f37 <= (-M7)) {
                break;
            }
            float f40 = f38 - f2;
            float f41 = M5 - f38;
            float d = x07.d(f41, pl.M(34.0f), 1.0f, 0.0f);
            float f42 = zzb.f(d, 0.5f, 0.5f, (a(f40) * pl.M(24.0f)) + pl.M(5.0f));
            Paint paint = this.b;
            paint.setAlpha((int) zzb.f(d, 0.8f, 0.2f, 255.0f));
            if (d > 0.35f) {
                float max = Math.max(0.0f, Math.min(1.0f, 1.0f - (f41 / pl.M(30.0f))));
                float z3 = zzb.z(max, 2.0f, 3.0f, max * max);
                if (z3 < 0.01f) {
                    float f43 = f42 / 2.0f;
                    f31 = M7;
                    canvas.drawLine(f38, f36 - f43, f38, f36 + f43, paint);
                    f30 = f38;
                    f29 = uptimeMillis;
                } else {
                    f30 = f38;
                    f31 = M7;
                    float max2 = Math.max(pl.M(8.0f), f - f30);
                    this.f.rewind();
                    int i6 = 0;
                    while (i6 <= 8) {
                        float f44 = ((i6 / 8.0f) - f39) * f42;
                        float f45 = f39;
                        float f46 = uptimeMillis;
                        double d2 = f44 / max2;
                        int i7 = i6;
                        float z4 = en4.z(f - (((float) Math.cos(d2)) * max2), f30, z3, f30);
                        float sin = (((((((float) Math.sin(d2)) * max2) + f36) - f36) - f44) * z3) + f36 + f44;
                        Path path = this.f;
                        if (i7 == 0) {
                            path.moveTo(z4, sin);
                        } else {
                            path.lineTo(z4, sin);
                        }
                        i6 = i7 + 1;
                        f39 = f45;
                        uptimeMillis = f46;
                    }
                    f29 = uptimeMillis;
                    Paint paint2 = this.h;
                    paint2.set(paint);
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeCap(Paint.Cap.ROUND);
                    paint2.setStrokeJoin(Paint.Join.ROUND);
                    canvas.drawPath(this.f, paint2);
                }
            } else {
                f29 = uptimeMillis;
                f30 = f38;
                f31 = M7;
                float f47 = 1.0f - (d / 0.35f);
                float f48 = 2.0f;
                float z5 = zzb.z(f47, 2.0f, 3.0f, f47 * f47);
                float alpha = paint.getAlpha();
                float max3 = Math.max(pl.O(0.8f), (paint.getStrokeWidth() / 2.0f) * (1.0f - (z5 * 0.5f)));
                int i8 = 0;
                while (i8 < 5) {
                    float f49 = i8;
                    float f50 = ((f49 / 4.0f) * f48) - 1.0f;
                    float signum = Math.signum(f50);
                    int i9 = i8;
                    float f51 = f42;
                    float x = a10.x((float) Math.sin((f49 * 2.1f) + (0.37f * f40)), pl.M(1.5f), z5, (((Math.abs(f50) * pl.M(6.0f)) + pl.M(10.0f)) * signum * z5) + en4.A(f50, f42, 2.0f, f36));
                    float abs = (((Math.abs(f50) * 0.4f) + 0.6f) * pl.M(4.0f) * z5) + f30;
                    if (f50 == 0.0f) {
                        f32 = 1.0f - z5;
                    } else {
                        f32 = 1.0f - (z5 * 0.6f);
                    }
                    paint.setAlpha((int) (f32 * alpha));
                    canvas.drawCircle(abs, x, max3, paint);
                    i8 = i9 + 1;
                    f42 = f51;
                    f48 = 2.0f;
                }
                paint.setAlpha((int) alpha);
            }
            f37 = f30 - f31;
            M7 = f31;
            f34 = f;
            M4 = f2;
            uptimeMillis = f29;
        }
        Canvas canvas2 = canvas;
        float f52 = uptimeMillis;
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
        canvas2.clipRect(f3, 0.0f, f33, f35);
        String str = this.E;
        float measureText = textPaint.measureText(str);
        float descent = f36 - ((textPaint.descent() + textPaint.ascent()) / 2.0f);
        for (float M8 = (f3 + pl.M(4.0f)) - (measureText - ((pl.M(55.0f) * f52) % measureText)); M8 < f33; M8 += measureText) {
            canvas2.drawText(str, M8, descent, textPaint);
        }
        canvas2.restore();
        LinearGradient linearGradient3 = this.w;
        Paint paint3 = this.c;
        if (linearGradient3 != null && this.y == width) {
            f10 = f3;
            f6 = f36;
            i = saveLayer;
            f4 = f35;
            f5 = M3;
            f7 = f2;
            f8 = 2.0f;
            f9 = descent;
        } else {
            this.y = width;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            f4 = f35;
            f5 = M3;
            i = saveLayer;
            f6 = f36;
            f7 = f2;
            f8 = 2.0f;
            f9 = descent;
            LinearGradient linearGradient4 = new LinearGradient(0.0f, 0.0f, f33, 0.0f, new int[]{0, -16777216, -16777216, 0}, new float[]{0.0f, 0.22f, 0.78f, 1.0f}, tileMode);
            this.w = linearGradient4;
            paint3.setShader(linearGradient4);
            f10 = f3;
            LinearGradient linearGradient5 = new LinearGradient(f10, 0.0f, f3 + 1.0f, 0.0f, b(), b(), tileMode);
            this.x = linearGradient5;
            textPaint.setShader(linearGradient5);
        }
        float f53 = f6;
        canvas2.drawRect(0.0f, 0.0f, f33, f4, paint3);
        canvas2.restoreToCount(i);
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.H;
        if (j == 0) {
            min = 16;
        } else {
            min = Math.min(64L, uptimeMillis2 - j);
        }
        this.H = uptimeMillis2;
        el0 el0Var = this.F;
        float f54 = el0Var.a;
        Paint paint4 = el0Var.d;
        int i10 = (f54 > 0.0f ? 1 : (f54 == 0.0f ? 0 : -1));
        int i11 = this.r;
        boolean z6 = this.s;
        el0 el0Var2 = this.G;
        if (i10 == 0) {
            el0Var2.a = pl.M(1.0f) + f5;
            f11 = 1.0f;
            f12 = 0.6f;
            el0Var2.b = (pl.M(12.0f) * 0.6f) + pl.M(1.0f) + f5;
            el0Var.a = pl.M(7.0f) + f5;
            el0Var.b = (pl.M(12.0f) * 0.6f) + pl.M(7.0f) + f5;
            el0Var2.b();
            el0Var.b();
            if (z6) {
                i4 = 20;
            } else {
                i4 = 48;
            }
            paint4.setColor(mo2.o(i11, i4));
            Paint paint5 = el0Var2.d;
            if (z6) {
                i5 = 32;
            } else {
                i5 = 72;
            }
            paint5.setColor(mo2.o(i11, i5));
        } else {
            f11 = 1.0f;
            f12 = 0.6f;
        }
        float a = (a(-f7) * f12) + 0.25f;
        el0Var.d(true, a);
        el0Var2.d(false, a);
        el0Var.f(min);
        el0Var2.f(min);
        float f55 = 0.5f;
        el0Var.e(el0Var.t, 0.5f);
        el0Var2.e(el0Var2.t, 0.5f);
        canvas2.save();
        float f56 = (el0Var.t * 0.5f) + 0.878f;
        canvas2.scale(f56, f56, f, f53);
        el0Var.a(f, f53, canvas2, paint4);
        canvas2.restore();
        canvas2.save();
        float f57 = (el0Var2.t * 0.5f) + 0.926f;
        canvas2.scale(f57, f57, f, f53);
        el0Var2.a(f, f53, canvas2, el0Var2.d);
        canvas2.restore();
        int i12 = 0;
        while (i12 < 96) {
            double d3 = i12;
            float abs2 = (float) (Math.abs(Math.sin(78.233d * d3) * 43758.5453d) % 1.0d);
            float abs3 = (float) (Math.abs(Math.sin((d3 * 12.9898d) + 4.1d) * 43758.5453d) % 1.0d);
            float f58 = (((abs3 * 7.0f) + f52) / ((1.6f * abs2) + 2.4f)) % f11;
            if (abs3 > f55) {
                f13 = f11;
            } else {
                f13 = -1.0f;
            }
            int i13 = (f58 > 0.55f ? 1 : (f58 == 0.55f ? 0 : -1));
            float f59 = f55;
            if (i13 < 0) {
                float f60 = f58 / 0.55f;
                f15 = 0.55f;
                float f61 = f60 * f60;
                f16 = 0.45f;
                z = z6;
                float h = dq1.h(abs2, 0.4f, f12, ((1.25f * f61) + 0.15f) * f13 * 3.1415927f, 3.1415927f);
                float z7 = en4.z(f11, f61, (pl.M(18.0f) * abs2) + pl.M(34.0f), pl.M(4.0f) + f5);
                float f62 = f5;
                double d4 = h;
                float sin2 = f53 - (((abs2 * 0.2f) + 0.62f) * (((float) Math.sin(d4)) * z7));
                float M9 = (M5 - pl.M(f8)) - (pl.M(10.0f) * abs2);
                float h2 = dq1.h(pl.M(12.0f), abs3, pl.M(f8), f13, f53);
                float min2 = Math.min(1.0f, f60 / 0.35f);
                float f63 = f8;
                f17 = f62;
                f14 = abs3;
                float z8 = zzb.z(min2, f63, 3.0f, min2 * min2);
                float z9 = en4.z((((float) Math.cos(d4)) * z7) + f, M9, z8, M9);
                M2 = en4.z(sin2, h2, z8, h2);
                M = z9;
                f18 = f63;
                i2 = i12;
            } else {
                f14 = abs3;
                f15 = 0.55f;
                z = z6;
                float f64 = f8;
                f16 = 0.45f;
                f17 = f5;
                float f65 = (f58 - 0.55f) / 0.45f;
                float f66 = f11 - f65;
                float f67 = f11 - (f66 * f66);
                float M10 = (pl.M(16.0f) * f67) + f17 + pl.M(3.0f);
                double d5 = (f11 - f67) * f13 * 0.55f * 3.1415927f;
                f18 = f64;
                i2 = i12;
                float cos = (((float) Math.cos(d5)) * M10) + f;
                float v = dq1.v((float) Math.sin(d5), M10, 0.7f, f53);
                float f68 = f65 * f65;
                M = cos + ((((pl.M(26.0f) * abs2) + (f10 + pl.M(8.0f))) - cos) * f68);
                M2 = (((((f14 - f59) * pl.M(4.0f)) + (f9 - pl.M(6.0f))) - v) * f68) + v;
            }
            float sin3 = (float) Math.sin(f58 * 3.141592653589793d);
            if (i13 < 0) {
                f19 = 1.0f;
                f11 = 1.0f;
            } else {
                f11 = 1.0f;
                f19 = 1.0f - (((f58 - f15) / f16) * f59);
            }
            float f69 = sin3 * f19;
            if (z) {
                f20 = mo2.f(f14 * 0.15f, i11, -16777216);
            } else {
                f20 = mo2.f((f14 * 0.25f) + 0.12f, i11, -1);
            }
            Paint paint6 = this.d;
            paint6.setColor(f20);
            if (abs2 > 0.87f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f22 = pl.O(1.1f);
                f21 = 0.6f;
            } else {
                f21 = 0.6f;
                f22 = dq1.f(0.6f, abs2, pl.O(f59));
            }
            if (z2) {
                i3 = i2;
                float sin4 = (((float) Math.sin((f52 * 6.0f) + i2)) * 0.4f) + f21;
                if (!z) {
                    paint6.setAlpha((int) (70.0f * f69 * sin4));
                    canvas2.drawCircle(M, M2, 3.2f * f22, paint6);
                }
                paint6.setAlpha((int) (f69 * 255.0f * sin4));
                f24 = 0.6f;
                paint6.setStrokeWidth(pl.O(0.6f));
                float f70 = f22 * 3.0f * sin4;
                float f71 = f18;
                f27 = f22;
                f28 = abs2;
                f25 = f71;
                canvas2.drawLine(M - f70, M2, M + f70, M2, paint6);
                float f72 = M;
                f23 = M;
                f26 = M2;
                canvas2 = canvas;
                canvas2.drawLine(f23, M2 - f70, f72, M2 + f70, paint6);
            } else {
                f23 = M;
                f24 = f21;
                i3 = i2;
                f25 = f18;
                f26 = M2;
                f27 = f22;
                f28 = abs2;
            }
            paint6.setAlpha((int) zzb.f(f28, f15, f16, f69 * 255.0f));
            canvas2.drawCircle(f23, f26, f27, paint6);
            i12 = i3 + 1;
            z6 = z;
            f5 = f17;
            f12 = f24;
            f55 = f59;
            f8 = f25;
        }
        canvas2.drawCircle(f, f53, f5, this.a);
        float M11 = pl.M(30.0f) / f8;
        Drawable drawable = this.n;
        drawable.setBounds((int) (f - M11), (int) (f53 - M11), (int) (f + M11), (int) (f53 + M11));
        drawable.draw(canvas2);
        invalidate();
    }
}

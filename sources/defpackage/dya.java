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
public final class dya extends View {
    public final String E;
    public final ql0 F;
    public final ql0 G;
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

    public dya(int i, rxb rxbVar, Activity activity) {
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
        this.E = fi6.M0(2131744858, null).concat(" · ");
        this.F = new ql0(12, -1);
        this.G = new ql0(11, -1);
        int u0 = vxb.u0(i, rxbVar);
        this.r = u0;
        this.s = bm.B(vxb.u0(vxb.X5, rxbVar)) >= 0.5f;
        vxb.u0(vxb.d5, rxbVar);
        paint.setColor(u0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.O(1.6f));
        paint3.setColor(u0);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeWidth(bm.O(3.0f));
        textPaint.setTextSize(bm.M(17.0f));
        Drawable mutate = activity.getResources().getDrawable(2131231514).mutate();
        this.n = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public static float a(float f) {
        return ds1.j((((float) Math.sin((f * 0.113f) + 0.4f)) * 0.5f) + 0.5f, 0.2f, (((((float) Math.sin((0.053f * f) + 1.7f)) * 0.5f) + 0.5f) * 0.35f) + (((((float) Math.sin(0.021f * f)) * 0.5f) + 0.5f) * 0.45f), 0.82f, 0.18f);
    }

    public final int b() {
        boolean z = this.s;
        int i = this.r;
        if (z) {
            return hp2.f(0.18f, i, -16777216);
        }
        return hp2.f(0.22f, i, -1);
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
        float h;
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
        float M3 = bm.M(36.0f);
        float M4 = uptimeMillis * bm.M(36.3f);
        float M5 = (f33 - M3) - bm.M(6.0f);
        float M6 = f33 + M3 + bm.M(10.0f);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f32, f34, null);
        float M7 = bm.M(6.0f);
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
            float d = a37.d(f40, bm.M(34.0f), 1.0f, 0.0f);
            float f41 = c4c.f(d, 0.5f, 0.5f, (a(f39) * bm.M(24.0f)) + bm.M(5.0f));
            Paint paint = this.b;
            paint.setAlpha((int) c4c.f(d, 0.8f, 0.2f, 255.0f));
            if (d > 0.35f) {
                float max = Math.max(0.0f, Math.min(1.0f, 1.0f - (f40 / bm.M(30.0f))));
                float z3 = c4c.z(max, 2.0f, 3.0f, max * max);
                if (z3 < 0.01f) {
                    float f42 = f41 / 2.0f;
                    f30 = M7;
                    canvas.drawLine(f37, f35 - f42, f37, f35 + f42, paint);
                    f29 = f37;
                    f28 = uptimeMillis;
                } else {
                    f29 = f37;
                    f30 = M7;
                    float max2 = Math.max(bm.M(8.0f), f - f29);
                    this.f.rewind();
                    int i6 = 0;
                    while (i6 <= 8) {
                        float f43 = ((i6 / 8.0f) - f38) * f41;
                        float f44 = f38;
                        float f45 = uptimeMillis;
                        double d2 = f43 / max2;
                        int i7 = i6;
                        float z4 = go4.z(f - (((float) Math.cos(d2)) * max2), f29, z3, f29);
                        float sin = (((((((float) Math.sin(d2)) * max2) + f35) - f35) - f43) * z3) + f35 + f43;
                        Path path = this.f;
                        if (i7 == 0) {
                            path.moveTo(z4, sin);
                        } else {
                            path.lineTo(z4, sin);
                        }
                        i6 = i7 + 1;
                        f38 = f44;
                        uptimeMillis = f45;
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
                float f46 = 1.0f - (d / 0.35f);
                float f47 = 2.0f;
                float z5 = c4c.z(f46, 2.0f, 3.0f, f46 * f46);
                float alpha = paint.getAlpha();
                float max3 = Math.max(bm.O(0.8f), (paint.getStrokeWidth() / 2.0f) * (1.0f - (z5 * 0.5f)));
                int i8 = 0;
                while (i8 < 5) {
                    float f48 = i8;
                    float f49 = ((f48 / 4.0f) * f47) - 1.0f;
                    float signum = Math.signum(f49);
                    int i9 = i8;
                    float f50 = f41;
                    float y = o40.y((float) Math.sin((f48 * 2.1f) + (0.37f * f39)), bm.M(1.5f), z5, (((Math.abs(f49) * bm.M(6.0f)) + bm.M(10.0f)) * signum * z5) + go4.A(f49, f41, 2.0f, f35));
                    float abs = (((Math.abs(f49) * 0.4f) + 0.6f) * bm.M(4.0f) * z5) + f29;
                    if (f49 == 0.0f) {
                        f31 = 1.0f - z5;
                    } else {
                        f31 = 1.0f - (z5 * 0.6f);
                    }
                    paint.setAlpha((int) (f31 * alpha));
                    canvas.drawCircle(abs, y, max3, paint);
                    i8 = i9 + 1;
                    f41 = f50;
                    f47 = 2.0f;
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
        float f51 = uptimeMillis;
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
        for (float M8 = (f3 + bm.M(4.0f)) - (measureText - ((bm.M(55.0f) * f51) % measureText)); M8 < f32; M8 += measureText) {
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
        float f52 = f6;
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
        ql0 ql0Var = this.F;
        float f53 = ql0Var.a;
        Paint paint4 = ql0Var.d;
        int i10 = (f53 > 0.0f ? 1 : (f53 == 0.0f ? 0 : -1));
        int i11 = this.r;
        boolean z6 = this.s;
        ql0 ql0Var2 = this.G;
        if (i10 == 0) {
            ql0Var2.a = bm.M(1.0f) + f5;
            f11 = 1.0f;
            f12 = 0.6f;
            ql0Var2.b = (bm.M(12.0f) * 0.6f) + bm.M(1.0f) + f5;
            ql0Var.a = bm.M(7.0f) + f5;
            ql0Var.b = (bm.M(12.0f) * 0.6f) + bm.M(7.0f) + f5;
            ql0Var2.b();
            ql0Var.b();
            if (z6) {
                i4 = 20;
            } else {
                i4 = 48;
            }
            paint4.setColor(hp2.o(i11, i4));
            Paint paint5 = ql0Var2.d;
            if (z6) {
                i5 = 32;
            } else {
                i5 = 72;
            }
            paint5.setColor(hp2.o(i11, i5));
        } else {
            f11 = 1.0f;
            f12 = 0.6f;
        }
        float a = (a(-f7) * f12) + 0.25f;
        ql0Var.d(true, a);
        ql0Var2.d(false, a);
        ql0Var.f(min);
        ql0Var2.f(min);
        float f54 = 0.5f;
        ql0Var.e(ql0Var.t, 0.5f);
        ql0Var2.e(ql0Var2.t, 0.5f);
        canvas2.save();
        float f55 = (ql0Var.t * 0.5f) + 0.878f;
        canvas2.scale(f55, f55, f, f52);
        ql0Var.a(f, f52, canvas2, paint4);
        canvas2.restore();
        canvas2.save();
        float f56 = (ql0Var2.t * 0.5f) + 0.926f;
        canvas2.scale(f56, f56, f, f52);
        ql0Var2.a(f, f52, canvas2, ql0Var2.d);
        canvas2.restore();
        int i12 = 0;
        while (i12 < 96) {
            double d3 = i12;
            float abs2 = (float) (Math.abs(Math.sin(78.233d * d3) * 43758.5453d) % 1.0d);
            float abs3 = (float) (Math.abs(Math.sin((d3 * 12.9898d) + 4.1d) * 43758.5453d) % 1.0d);
            float f57 = (((abs3 * 7.0f) + f51) / ((1.6f * abs2) + 2.4f)) % f11;
            if (abs3 > f54) {
                f13 = f11;
            } else {
                f13 = -1.0f;
            }
            int i13 = (f57 > 0.55f ? 1 : (f57 == 0.55f ? 0 : -1));
            float f58 = f54;
            if (i13 < 0) {
                float f59 = f57 / 0.55f;
                f15 = 0.55f;
                float f60 = f59 * f59;
                f16 = 0.45f;
                z = z6;
                float j2 = ds1.j(abs2, 0.4f, f12, ((1.25f * f60) + 0.15f) * f13 * 3.1415927f, 3.1415927f);
                float z7 = go4.z(f11, f60, (bm.M(18.0f) * abs2) + bm.M(34.0f), bm.M(4.0f) + f5);
                float f61 = f5;
                double d4 = j2;
                float sin2 = f52 - (((abs2 * 0.2f) + 0.62f) * (((float) Math.sin(d4)) * z7));
                float M9 = (M5 - bm.M(f8)) - (bm.M(10.0f) * abs2);
                float j3 = ds1.j(bm.M(12.0f), abs3, bm.M(f8), f13, f52);
                float min2 = Math.min(1.0f, f59 / 0.35f);
                float f62 = f8;
                f17 = f61;
                f14 = abs3;
                float z8 = c4c.z(min2, f62, 3.0f, min2 * min2);
                float z9 = go4.z((((float) Math.cos(d4)) * z7) + f, M9, z8, M9);
                M2 = go4.z(sin2, j3, z8, j3);
                M = z9;
                f18 = f62;
                i2 = i12;
            } else {
                f14 = abs3;
                f15 = 0.55f;
                z = z6;
                float f63 = f8;
                f16 = 0.45f;
                f17 = f5;
                float f64 = (f57 - 0.55f) / 0.45f;
                float f65 = f11 - f64;
                float f66 = f11 - (f65 * f65);
                float M10 = (bm.M(16.0f) * f66) + f17 + bm.M(3.0f);
                double d5 = (f11 - f66) * f13 * 0.55f * 3.1415927f;
                f18 = f63;
                i2 = i12;
                float cos = (((float) Math.cos(d5)) * M10) + f;
                float i14 = ds1.i((float) Math.sin(d5), M10, 0.7f, f52);
                float f67 = f64 * f64;
                M = cos + ((((bm.M(26.0f) * abs2) + (f10 + bm.M(8.0f))) - cos) * f67);
                M2 = (((((f14 - f58) * bm.M(4.0f)) + (f9 - bm.M(6.0f))) - i14) * f67) + i14;
            }
            float sin3 = (float) Math.sin(f57 * 3.141592653589793d);
            if (i13 < 0) {
                f19 = 1.0f;
                f11 = 1.0f;
            } else {
                f11 = 1.0f;
                f19 = 1.0f - (((f57 - f15) / f16) * f58);
            }
            float f68 = sin3 * f19;
            if (z) {
                f20 = hp2.f(f14 * 0.15f, i11, -16777216);
            } else {
                f20 = hp2.f((f14 * 0.25f) + 0.12f, i11, -1);
            }
            Paint paint6 = this.d;
            paint6.setColor(f20);
            if (abs2 > 0.87f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                h = bm.O(1.1f);
                f21 = 0.6f;
            } else {
                f21 = 0.6f;
                h = ds1.h(0.6f, abs2, bm.O(f58));
            }
            if (z2) {
                i3 = i2;
                float sin4 = (((float) Math.sin((f51 * 6.0f) + i2)) * 0.4f) + f21;
                if (!z) {
                    paint6.setAlpha((int) (70.0f * f68 * sin4));
                    canvas2.drawCircle(M, M2, 3.2f * h, paint6);
                }
                paint6.setAlpha((int) (f68 * 255.0f * sin4));
                f23 = 0.6f;
                paint6.setStrokeWidth(bm.O(0.6f));
                float f69 = h * 3.0f * sin4;
                float f70 = f18;
                f26 = h;
                f27 = abs2;
                f24 = f70;
                canvas2.drawLine(M - f69, M2, M + f69, M2, paint6);
                float f71 = M;
                f22 = M;
                f25 = M2;
                canvas2 = canvas;
                canvas2.drawLine(f22, M2 - f69, f71, M2 + f69, paint6);
            } else {
                f22 = M;
                f23 = f21;
                i3 = i2;
                f24 = f18;
                f25 = M2;
                f26 = h;
                f27 = abs2;
            }
            paint6.setAlpha((int) c4c.f(f27, f15, f16, f68 * 255.0f));
            canvas2.drawCircle(f22, f25, f26, paint6);
            i12 = i3 + 1;
            z6 = z;
            f5 = f17;
            f12 = f23;
            f54 = f58;
            f8 = f24;
        }
        canvas2.drawCircle(f, f52, f5, this.a);
        float M11 = bm.M(30.0f) / f8;
        Drawable drawable = this.n;
        drawable.setBounds((int) (f - M11), (int) (f52 - M11), (int) (f + M11), (int) (f52 + M11));
        drawable.draw(canvas2);
        invalidate();
    }
}

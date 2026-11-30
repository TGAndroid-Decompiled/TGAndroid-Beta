package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ca4 extends View implements iw5 {
    public final RectF E;
    public final Paint F;
    private final Path G;
    public final Drawable H;
    public aa4 I;
    public fp7 J;
    public ba4 K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public float Q;
    public Bitmap R;
    public final z94 S;
    public final z94 T;
    public StaticLayout U;
    public StaticLayout V;
    public CharSequence W;
    public final trb a;
    public CharSequence[] a0;
    public final ImageReceiver b;
    public float b0;
    public final ImageReceiver c;
    public float c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public float e0;
    public final TextPaint f;
    public float f0;
    public float g0;
    public final TextPaint h;
    public final RectF h0;
    public final TextPaint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Paint w;
    public final Paint x;
    public final RectF y;

    public ca4(Context context, trb trbVar) {
        super(context);
        this.b = new ImageReceiver(this);
        this.c = new ImageReceiver(this);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.f = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.h = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.n = textPaint5;
        TextPaint textPaint6 = new TextPaint(1);
        this.r = textPaint6;
        TextPaint textPaint7 = new TextPaint(1);
        this.s = textPaint7;
        this.w = new Paint(1);
        this.x = new Paint(3);
        this.y = new RectF();
        this.E = new RectF();
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.G = new Path();
        this.K = new ba4();
        this.L = 1.5f;
        this.S = new z94();
        this.T = new z94();
        this.W = "";
        this.a0 = new CharSequence[0];
        this.f0 = -1.0f;
        this.h0 = new RectF();
        this.a = trbVar;
        textPaint.setTypeface(hl.o());
        textPaint.setTextSize(hl.M(15.0f));
        textPaint2.setTextSize(hl.M(12.0f));
        textPaint3.setTextSize(hl.M(15.0f));
        textPaint4.setTextSize(hl.M(16.0f));
        textPaint5.setTypeface(hl.o());
        textPaint5.setTextSize(hl.M(15.0f));
        textPaint6.setTypeface(hl.o());
        textPaint6.setTextSize(hl.M(14.0f));
        textPaint7.setTextSize(hl.M(14.0f));
        this.H = context.getDrawable(2131231951).mutate();
        lq7.i(this);
    }

    public static float b(TextPaint textPaint, float f) {
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return ls2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f);
    }

    public static StaticLayout k(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3) {
        int max = Math.max(1, i);
        return i4b.c(bw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0), textPaint, max, Layout.Alignment.ALIGN_NORMAL, Math.max(0.0f, hl.M(i3) - textPaint.getFontSpacing()), TextUtils.TruncateAt.END, max, i2, true);
    }

    public static void l(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(hl.S1(rectF2.left, rectF3.left, f), hl.S1(rectF2.top, rectF3.top, f), hl.S1(rectF2.right, rectF3.right, f), hl.S1(rectF2.bottom, rectF3.bottom, f));
    }

    public static float n(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public final boolean a() {
        if (this.M) {
            byte b = this.K.b;
            if (b == 1 || b == 2 || b == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(RectF rectF, float f) {
        boolean a = a();
        z94 z94Var = this.T;
        z94 z94Var2 = this.S;
        if (a) {
            RectF rectF2 = z94Var2.b;
            RectF rectF3 = z94Var.b;
            RectF rectF4 = this.E;
            l(f, rectF4, rectF2, rectF3);
            byte b = this.K.b;
            if (b == 2) {
                rectF.set(rectF4.left, rectF4.bottom - hl.M(48.0f), rectF4.right, rectF4.bottom);
                return;
            } else if (b == 3) {
                rectF.set((rectF4.right - hl.M(10.0f)) - (this.c0 + hl.M(32.0f)), rectF4.bottom - hl.M(46.0f), rectF4.right - hl.M(10.0f), rectF4.bottom - hl.M(10.0f));
                return;
            } else {
                rectF.set(rectF4.left + hl.M(10.0f), rectF4.bottom - hl.M(50.0f), rectF4.right - hl.M(10.0f), rectF4.bottom - hl.M(10.0f));
                return;
            }
        }
        l(f, rectF, z94Var2.d, z94Var.d);
    }

    public final void d(float f, float f2, float f3, int i, Canvas canvas) {
        float f4;
        TextPaint textPaint = this.n;
        textPaint.setColor(i);
        int i2 = (int) (f3 * 255.0f);
        textPaint.setAlpha(i2);
        canvas.drawText(this.J.e, f, b(textPaint, f2), textPaint);
        float measureText = textPaint.measureText(this.J.e) + f + hl.M(4.0f);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        Drawable drawable = this.H;
        drawable.setColorFilter(porterDuffColorFilter);
        drawable.setAlpha(i2);
        int i3 = (int) measureText;
        drawable.setBounds(i3, (int) (f2 - hl.M(8.0f)), hl.M(16.0f) + i3, (int) (f2 + hl.M(8.0f)));
        float f5 = hl.p * 0.05f;
        for (int i4 = 0; i4 < 4; i4++) {
            canvas.save();
            float f6 = 0.0f;
            if (i4 == 0) {
                f4 = -f5;
            } else if (i4 == 1) {
                f4 = f5;
            } else {
                f4 = 0.0f;
            }
            if (i4 == 2) {
                f6 = -f5;
            } else if (i4 == 3) {
                f6 = f5;
            }
            canvas.translate(f4, f6);
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        this.O = true;
        draw(canvas);
        this.O = false;
    }

    public final void g(Canvas canvas, RectF rectF, float f) {
        float height = rectF.height() / 2.0f;
        canvas.save();
        this.G.rewind();
        this.G.addRoundRect(rectF, height, height, Path.Direction.CW);
        canvas.clipPath(this.G);
        Paint paint = this.x;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawBitmap(this.R, (Rect) null, this.E, paint);
        Paint paint2 = this.w;
        paint2.setColor(0);
        paint2.setAlpha((int) (64.0f * f));
        canvas.drawRect(rectF, paint2);
        canvas.restore();
        Paint paint3 = this.F;
        paint3.setStrokeWidth(Math.max(1, hl.M(0.66f)));
        paint3.setColor(16777215);
        paint3.setAlpha((int) (f * 77.0f));
        float strokeWidth = paint3.getStrokeWidth() / 2.0f;
        rectF.inset(strokeWidth, strokeWidth);
        float f2 = height - strokeWidth;
        canvas.drawRoundRect(rectF, f2, f2, paint3);
        float f3 = -strokeWidth;
        rectF.inset(f3, f3);
    }

    public fp7 getAd() {
        return this.J;
    }

    public int getMorphHeight() {
        int i = this.S.p;
        int i2 = this.T.p;
        return Math.round((1.0f - this.g0) * hl.V1(this.Q, i, i2));
    }

    public float getProgress() {
        return this.Q;
    }

    public ba4 getStyle() {
        return this.K;
    }

    public final void h(Canvas canvas, RectF rectF, int i, float f) {
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) ((i >>> 24) * f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
    }

    public final void i(float f) {
        int i = 0;
        while (true) {
            z94 z94Var = this.T;
            RectF[] rectFArr = z94Var.e;
            int length = rectFArr.length;
            z94 z94Var2 = this.S;
            if (i < length) {
                RectF rectF = z94Var2.e[i];
                RectF rectF2 = rectFArr[i];
                rectF.set(rectF2.left, f, rectF2.right, f);
                i++;
            } else {
                RectF rectF3 = z94Var2.d;
                RectF rectF4 = z94Var.d;
                rectF3.set(rectF4.left, f, rectF4.right, f);
                return;
            }
        }
    }

    public final float j(float f, float f2, int i) {
        return Math.min(f / this.L, Math.min(f * f2, hl.M(i)));
    }

    public final float m(float f) {
        String str = this.J.c;
        float max = Math.max(0.0f, f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint = this.d;
        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, max, truncateAt);
        return textPaint.measureText(ellipsize, 0, ellipsize.length());
    }

    public final float o(float f, float f2, float f3) {
        float u;
        float f4;
        z94 z94Var = this.T;
        RectF[] rectFArr = z94Var.e;
        RectF rectF = z94Var.d;
        int length = rectFArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                break;
            }
            int i2 = i / 2;
            if (i != length - 1 || i % 2 != 0) {
                z = false;
            }
            float M = ((f2 - f) - hl.M(8.0f)) / 2.0f;
            if (z) {
                u = f;
                f4 = f2;
            } else {
                u = jl9.u(M, hl.M(8.0f), i % 2, f);
                f4 = M + u;
            }
            float M2 = hl.M(10.0f) + f3 + (hl.M(48.0f) * i2);
            z94Var.e[i].set(u, M2, f4, hl.M(40.0f) + M2);
            i++;
        }
        if (length > 0) {
            f3 = z94Var.e[length - 1].bottom;
        }
        if (!a()) {
            if (this.K.b == 4) {
                return f3;
            }
            rectF.set(f, hl.M(10.0f) + f3, f2, f3 + hl.M(50.0f));
            return rectF.bottom;
        }
        return f3;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
        this.c.I();
        p();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
        this.c.K();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca4.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int M;
        StaticLayout k;
        int i4;
        int i5;
        int i6;
        float f2;
        float f3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f4;
        int size = View.MeasureSpec.getSize(i);
        if (this.J == null) {
            setMeasuredDimension(size, 0);
            return;
        }
        float measureText = this.e.measureText(this.K.c) + hl.M(14.0f);
        this.K.getClass();
        this.b0 = measureText + hl.M(10.0f);
        this.c0 = this.n.measureText(this.J.e) + hl.M(20.0f);
        this.f0 = -1.0f;
        int length = this.a0.length;
        z94 z94Var = this.T;
        RectF[] rectFArr = z94Var.e;
        RectF rectF = z94Var.c;
        RectF rectF2 = z94Var.a;
        RectF rectF3 = z94Var.b;
        int length2 = rectFArr.length;
        z94 z94Var2 = this.S;
        if (length2 != length) {
            z94Var.e = new RectF[length];
            z94Var2.e = new RectF[length];
            for (int i13 = 0; i13 < length; i13++) {
                z94Var.e[i13] = new RectF();
                z94Var2.e[i13] = new RectF();
            }
        }
        boolean z = this.K.a;
        TextPaint textPaint = this.h;
        TextPaint textPaint2 = this.f;
        if (z) {
            int M2 = hl.M(12.0f);
            int M3 = hl.M(14.0f);
            int M4 = hl.M(6.0f);
            float f5 = size - (M2 << 1);
            int M5 = hl.M(56.0f);
            float f6 = M3;
            float f7 = f5 - f6;
            float M6 = (f7 - hl.M(52.0f)) - f6;
            if (this.M) {
                i8 = hl.M(12.0f) + M5;
            } else {
                i8 = 0;
            }
            this.U = k(this.J.d, textPaint2, (int) (M6 - i8), 2, 19);
            float max = Math.max(hl.M(40.0f), this.U.getHeight() + hl.M(22.0f));
            if (this.M) {
                max = Math.max(max, M5);
            }
            float f8 = M4 + M3;
            float f9 = max + f8 + f6;
            float f10 = M4;
            z94Var2.p = (int) (f9 + f10);
            RectF rectF4 = z94Var2.c;
            RectF rectF5 = z94Var2.b;
            RectF rectF6 = z94Var2.a;
            float f11 = M2;
            int i14 = size - M2;
            float f12 = i14;
            rectF4.set(f11, f10, f12, i10 - M4);
            float f13 = M2 + M3;
            rectF6.set(f13, f8, hl.M(40.0f) + i11, hl.M(40.0f) + i9);
            z94Var2.h = 1.0f;
            z94Var2.f = rectF6.right + hl.M(12.0f);
            z94Var2.g = hl.M(10.0f) + i9;
            z94Var2.k = z94Var2.f;
            z94Var2.l = hl.M(22.0f) + i9;
            float f14 = i14 - M3;
            rectF5.set(i12 - M5, f8, f14, i9 + M5);
            float M7 = hl.M(10.0f);
            z94Var2.o = M7;
            z94Var2.n = M7;
            if (this.M) {
                f4 = j(f5, 0.75f, 300) + f10;
                rectF3.set(f11, f10, f12, f4);
            } else {
                rectF3.set(rectF5);
                f4 = f10;
            }
            z94Var.n = hl.M(16.0f);
            z94Var.o = 0.0f;
            float f15 = f4 + f6;
            rectF2.set(f13, f15, hl.M(40.0f) + i11, hl.M(40.0f) + f15);
            z94Var.h = 1.0f;
            z94Var.f = rectF2.right + hl.M(12.0f);
            z94Var.g = hl.M(20.0f) + f15;
            this.V = k(this.J.d, textPaint, (int) (f5 - (M3 << 1)), 40, 21);
            z94Var.k = f13;
            float M8 = f15 + hl.M(52.0f);
            z94Var.l = M8;
            rectF.set(f11, f10, f12, o(f13, f14, M8 + this.V.getHeight()) + f6);
            z94Var.p = (int) (rectF.bottom + f10);
            i(rectF4.bottom - f6);
            z94Var2.i = f14 - this.b0;
            if (this.M) {
                z94Var2.i = (rectF5.left - hl.M(10.0f)) - this.b0;
            }
            z94Var2.j = rectF6.top + hl.M(10.0f);
            this.d0 = (z94Var2.i - hl.M(8.0f)) - z94Var2.f;
            float M9 = (((f7 - hl.M(52.0f)) - f6) - this.b0) - hl.M(8.0f);
            this.e0 = M9;
            z94Var.i = m(M9) + z94Var.f + hl.M(8.0f);
            z94Var.j = z94Var.g;
            i3 = size;
        } else if (z) {
            int M10 = hl.M(48.0f);
            int M11 = (size - hl.M(66.0f)) - hl.M(14.0f);
            if (this.M) {
                i5 = hl.M(12.0f) + M10;
            } else {
                i5 = 0;
            }
            this.U = k(this.J.d, textPaint2, M11 - i5, 1, 19);
            z94Var2.p = hl.M(64.0f);
            RectF rectF7 = z94Var2.b;
            z94Var2.a.set(hl.M(14.0f), hl.M(12.0f), hl.M(54.0f), hl.M(52.0f));
            z94Var2.h = 1.0f;
            z94Var2.f = hl.M(66.0f);
            z94Var2.g = hl.M(22.0f);
            z94Var2.k = hl.M(66.0f);
            z94Var2.l = hl.M(33.0f);
            i3 = size;
            rectF7.set(uv6.y(14.0f, i3, M10), hl.M(8.0f), i3 - hl.M(14.0f), hl.M(8.0f) + M10);
            float M12 = hl.M(8.0f);
            z94Var2.o = M12;
            z94Var2.n = M12;
            z94Var2.m = hl.M(66.0f);
            if (this.M) {
                float f16 = i3;
                float j = j(f16, 0.66f, 360);
                f2 = 0.0f;
                rectF3.set(0.0f, 0.0f, f16, j);
                f3 = j;
            } else {
                f2 = 0.0f;
                rectF3.set(rectF7);
                f3 = 0.0f;
            }
            z94Var.o = f2;
            z94Var.n = f2;
            float M13 = f3 + hl.M(12.0f);
            rectF2.set(hl.M(14.0f), M13, hl.M(54.0f), hl.M(40.0f) + M13);
            z94Var.h = 1.0f;
            z94Var.f = hl.M(66.0f);
            z94Var.g = hl.M(10.0f) + M13;
            this.V = k(this.J.d, textPaint, i3 - hl.M(80.0f), 40, 21);
            z94Var.k = hl.M(66.0f);
            z94Var.l = M13 + hl.M(22.0f);
            z94Var.p = hl.M(14.0f) + ((int) o(hl.M(66.0f), i3 - hl.M(14.0f), z94Var.l + this.V.getHeight()));
            z94Var.m = hl.M(14.0f);
            i(z94Var2.p - hl.M(4.0f));
            if (this.M) {
                i7 = M10 + hl.M(12.0f);
            } else {
                i7 = 0;
            }
            this.d0 = ((i6 + i7) - this.b0) - hl.M(8.0f);
            this.e0 = ((i3 - hl.M(80.0f)) - this.b0) - hl.M(8.0f);
            z94Var2.i = m(this.d0) + hl.M(66.0f) + hl.M(6.0f);
            z94Var.i = m(this.e0) + hl.M(66.0f) + hl.M(6.0f);
            z94Var2.j = z94Var2.g;
            z94Var.j = z94Var.g;
        } else {
            i3 = size;
            if (this.M) {
                f = 112.0f;
            } else {
                f = 25.0f;
            }
            this.U = k(this.J.d, textPaint2, i3 - hl.M(f), 3, 19);
            int M14 = hl.M((Math.max(1, k.getLineCount()) * 19) + 42);
            if (this.M) {
                i4 = hl.M(94.0f);
            } else {
                i4 = 0;
            }
            z94Var2.p = Math.max(M14, i4);
            RectF rectF8 = z94Var2.b;
            z94Var2.a.set(hl.M(14.0f), hl.M(10.0f), hl.M(30.0f), hl.M(26.0f));
            z94Var2.h = 0.8666667f;
            z94Var2.f = hl.M(36.0f);
            z94Var2.g = hl.M(18.0f);
            z94Var2.k = hl.M(14.0f);
            z94Var2.l = hl.M(31.0f);
            rectF8.set(i3 - hl.M(83.0f), hl.M(10.0f), i3 - hl.M(11.0f), hl.M(82.0f));
            float M15 = hl.M(8.0f);
            z94Var2.o = M15;
            z94Var2.n = M15;
            z94Var2.m = hl.M(14.0f);
            int M16 = i3 - hl.M(74.0f);
            this.V = k(this.J.d, textPaint, M16, 40, 21);
            rectF2.set(hl.M(14.0f), hl.M(12.0f), hl.M(50.0f), hl.M(48.0f));
            z94Var.h = 1.0f;
            z94Var.f = hl.M(60.0f);
            z94Var.g = hl.M(22.0f);
            z94Var.k = hl.M(60.0f);
            float M17 = hl.M(36.0f);
            z94Var.l = M17;
            float height = M17 + this.V.getHeight();
            if (this.M) {
                rectF3.set(hl.M(60.0f), hl.M(10.0f) + height, hl.M(60.0f) + M16, height + hl.M(10.0f) + j(M16, 1.25f, 420));
                height = rectF3.bottom;
            } else {
                rectF3.set(rectF8);
            }
            float M18 = hl.M(10.0f);
            z94Var.o = M18;
            z94Var.n = M18;
            z94Var.p = hl.M(14.0f) + ((int) o(hl.M(60.0f), hl.M(60.0f) + M16, height));
            z94Var.m = hl.M(60.0f);
            i(z94Var2.p - hl.M(4.0f));
            float f17 = this.b0;
            this.d0 = ((M - hl.M(28.0f)) - f17) / z94Var2.h;
            this.e0 = (M16 - f17) - hl.M(8.0f);
            z94Var2.i = (m(this.d0) * z94Var2.h) + z94Var2.f + hl.M(6.0f);
            z94Var.i = m(this.e0) + z94Var.f + hl.M(8.0f);
            z94Var2.j = z94Var2.g;
            z94Var.j = z94Var.g;
        }
        int i15 = z94Var2.p;
        int i16 = z94Var.p;
        setMeasuredDimension(i3, Math.round((1.0f - this.g0) * hl.V1(this.Q, i15, i16)));
    }

    public final void p() {
        aa4 aa4Var = this.I;
        if (aa4Var != null) {
            setProgress(((ap7) aa4Var).v3.U.a);
        }
    }

    public void setCollapse(float f) {
        if (this.g0 == f) {
            return;
        }
        this.g0 = f;
        requestLayout();
    }

    public void setHost(aa4 aa4Var) {
        this.I = aa4Var;
    }

    public void setProgress(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (this.Q == max) {
            return;
        }
        this.Q = max;
        requestLayout();
        invalidate();
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.P != z) {
            this.P = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}

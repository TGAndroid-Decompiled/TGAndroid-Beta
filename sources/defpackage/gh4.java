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
public final class gh4 extends View implements f76 {
    public final RectF H;
    public final Paint I;
    private final Path J;
    public final Drawable K;
    public eh4 L;
    public d18 M;
    public fh4 N;
    public float O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public float T;
    public Bitmap U;
    public final dh4 V;
    public final dh4 W;
    public final h8c a;
    public StaticLayout a0;
    public final ImageReceiver b;
    public StaticLayout b0;
    public final ImageReceiver c;
    public CharSequence c0;
    public final TextPaint d;
    public CharSequence[] d0;
    public final TextPaint e;
    public float e0;
    public final TextPaint f;
    public float f0;
    public float g0;
    public final TextPaint h;
    public float h0;
    public float i0;
    public float j0;
    public final RectF k0;
    public final TextPaint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Paint w;
    public final Paint x;
    public final RectF y;

    public gh4(Context context, h8c h8cVar) {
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
        this.H = new RectF();
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.J = new Path();
        this.N = new fh4();
        this.O = 1.5f;
        this.V = new dh4();
        this.W = new dh4();
        this.c0 = "";
        this.d0 = new CharSequence[0];
        this.i0 = -1.0f;
        this.k0 = new RectF();
        this.a = h8cVar;
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(15.0f));
        textPaint2.setTextSize(cn.M(12.0f));
        textPaint3.setTextSize(cn.M(15.0f));
        textPaint4.setTextSize(cn.M(16.0f));
        textPaint5.setTypeface(cn.o());
        textPaint5.setTextSize(cn.M(15.0f));
        textPaint6.setTypeface(cn.o());
        textPaint6.setTextSize(cn.M(14.0f));
        textPaint7.setTextSize(cn.M(14.0f));
        this.K = context.getDrawable(2131231957).mutate();
        j38.i(this);
    }

    public static float b(TextPaint textPaint, float f) {
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return ax2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f);
    }

    public static StaticLayout k(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3) {
        int max = Math.max(1, i);
        return ekb.c(u24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0), textPaint, max, Layout.Alignment.ALIGN_NORMAL, Math.max(0.0f, cn.M(i3) - textPaint.getFontSpacing()), TextUtils.TruncateAt.END, max, i2, true);
    }

    public static void l(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(cn.V1(rectF2.left, rectF3.left, f), cn.V1(rectF2.top, rectF3.top, f), cn.V1(rectF2.right, rectF3.right, f), cn.V1(rectF2.bottom, rectF3.bottom, f));
    }

    public static float n(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public final boolean a() {
        if (this.P) {
            byte b = this.N.b;
            if (b == 1 || b == 2 || b == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(RectF rectF, float f) {
        boolean a = a();
        dh4 dh4Var = this.W;
        dh4 dh4Var2 = this.V;
        if (a) {
            RectF rectF2 = dh4Var2.b;
            RectF rectF3 = dh4Var.b;
            RectF rectF4 = this.H;
            l(f, rectF4, rectF2, rectF3);
            byte b = this.N.b;
            if (b == 2) {
                rectF.set(rectF4.left, rectF4.bottom - cn.M(48.0f), rectF4.right, rectF4.bottom);
                return;
            } else if (b == 3) {
                rectF.set((rectF4.right - cn.M(10.0f)) - (this.f0 + cn.M(32.0f)), rectF4.bottom - cn.M(46.0f), rectF4.right - cn.M(10.0f), rectF4.bottom - cn.M(10.0f));
                return;
            } else {
                rectF.set(rectF4.left + cn.M(10.0f), rectF4.bottom - cn.M(50.0f), rectF4.right - cn.M(10.0f), rectF4.bottom - cn.M(10.0f));
                return;
            }
        }
        l(f, rectF, dh4Var2.d, dh4Var.d);
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        this.R = true;
        draw(canvas);
        this.R = false;
    }

    public final void f(float f, float f2, float f3, int i, Canvas canvas) {
        float f4;
        TextPaint textPaint = this.n;
        textPaint.setColor(i);
        int i2 = (int) (f3 * 255.0f);
        textPaint.setAlpha(i2);
        canvas.drawText(this.M.e, f, b(textPaint, f2), textPaint);
        float measureText = textPaint.measureText(this.M.e) + f + cn.M(4.0f);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        Drawable drawable = this.K;
        drawable.setColorFilter(porterDuffColorFilter);
        drawable.setAlpha(i2);
        int i3 = (int) measureText;
        drawable.setBounds(i3, (int) (f2 - cn.M(8.0f)), cn.M(16.0f) + i3, (int) (f2 + cn.M(8.0f)));
        float f5 = cn.p * 0.05f;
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

    public final void g(Canvas canvas, RectF rectF, float f) {
        float height = rectF.height() / 2.0f;
        canvas.save();
        this.J.rewind();
        this.J.addRoundRect(rectF, height, height, Path.Direction.CW);
        canvas.clipPath(this.J);
        Paint paint = this.x;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawBitmap(this.U, (Rect) null, this.H, paint);
        Paint paint2 = this.w;
        paint2.setColor(0);
        paint2.setAlpha((int) (64.0f * f));
        canvas.drawRect(rectF, paint2);
        canvas.restore();
        Paint paint3 = this.I;
        paint3.setStrokeWidth(Math.max(1, cn.M(0.66f)));
        paint3.setColor(16777215);
        paint3.setAlpha((int) (f * 77.0f));
        float strokeWidth = paint3.getStrokeWidth() / 2.0f;
        rectF.inset(strokeWidth, strokeWidth);
        float f2 = height - strokeWidth;
        canvas.drawRoundRect(rectF, f2, f2, paint3);
        float f3 = -strokeWidth;
        rectF.inset(f3, f3);
    }

    public d18 getAd() {
        return this.M;
    }

    public int getMorphHeight() {
        int i = this.V.p;
        int i2 = this.W.p;
        return Math.round((1.0f - this.j0) * cn.Y1(this.T, i, i2));
    }

    public float getProgress() {
        return this.T;
    }

    public fh4 getStyle() {
        return this.N;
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
            dh4 dh4Var = this.W;
            RectF[] rectFArr = dh4Var.e;
            int length = rectFArr.length;
            dh4 dh4Var2 = this.V;
            if (i < length) {
                RectF rectF = dh4Var2.e[i];
                RectF rectF2 = rectFArr[i];
                rectF.set(rectF2.left, f, rectF2.right, f);
                i++;
            } else {
                RectF rectF3 = dh4Var2.d;
                RectF rectF4 = dh4Var.d;
                rectF3.set(rectF4.left, f, rectF4.right, f);
                return;
            }
        }
    }

    public final float j(float f, float f2, int i) {
        return Math.min(f / this.O, Math.min(f * f2, cn.M(i)));
    }

    public final float m(float f) {
        String str = this.M.c;
        float max = Math.max(0.0f, f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint = this.d;
        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, max, truncateAt);
        return textPaint.measureText(ellipsize, 0, ellipsize.length());
    }

    public final float o(float f, float f2, float f3) {
        float f4;
        float f5;
        dh4 dh4Var = this.W;
        RectF[] rectFArr = dh4Var.e;
        RectF rectF = dh4Var.d;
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
            float M = ((f2 - f) - cn.M(8.0f)) / 2.0f;
            if (z) {
                f4 = f;
                f5 = f2;
            } else {
                f4 = xyb.f(M, cn.M(8.0f), i % 2, f);
                f5 = M + f4;
            }
            float M2 = cn.M(10.0f) + f3 + (cn.M(48.0f) * i2);
            dh4Var.e[i].set(f4, M2, f5, cn.M(40.0f) + M2);
            i++;
        }
        if (length > 0) {
            f3 = dh4Var.e[length - 1].bottom;
        }
        if (!a()) {
            if (this.N.b == 4) {
                return f3;
            }
            rectF.set(f, cn.M(10.0f) + f3, f2, f3 + cn.M(50.0f));
            return rectF.bottom;
        }
        return f3;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.H();
        this.c.H();
        p();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
        this.c.J();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh4.onDraw(android.graphics.Canvas):void");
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
        if (this.M == null) {
            setMeasuredDimension(size, 0);
            return;
        }
        float measureText = this.e.measureText(this.N.c) + cn.M(14.0f);
        this.N.getClass();
        this.e0 = measureText + cn.M(10.0f);
        this.f0 = this.n.measureText(this.M.e) + cn.M(20.0f);
        this.i0 = -1.0f;
        int length = this.d0.length;
        dh4 dh4Var = this.W;
        RectF[] rectFArr = dh4Var.e;
        RectF rectF = dh4Var.c;
        RectF rectF2 = dh4Var.a;
        RectF rectF3 = dh4Var.b;
        int length2 = rectFArr.length;
        dh4 dh4Var2 = this.V;
        if (length2 != length) {
            dh4Var.e = new RectF[length];
            dh4Var2.e = new RectF[length];
            for (int i13 = 0; i13 < length; i13++) {
                dh4Var.e[i13] = new RectF();
                dh4Var2.e[i13] = new RectF();
            }
        }
        boolean z = this.N.a;
        TextPaint textPaint = this.h;
        TextPaint textPaint2 = this.f;
        if (z) {
            int M2 = cn.M(12.0f);
            int M3 = cn.M(14.0f);
            int M4 = cn.M(6.0f);
            float f5 = size - (M2 << 1);
            int M5 = cn.M(56.0f);
            float f6 = M3;
            float f7 = f5 - f6;
            float M6 = (f7 - cn.M(52.0f)) - f6;
            if (this.P) {
                i8 = cn.M(12.0f) + M5;
            } else {
                i8 = 0;
            }
            this.a0 = k(this.M.d, textPaint2, (int) (M6 - i8), 2, 19);
            float max = Math.max(cn.M(40.0f), this.a0.getHeight() + cn.M(22.0f));
            if (this.P) {
                max = Math.max(max, M5);
            }
            float f8 = M4 + M3;
            float f9 = max + f8 + f6;
            float f10 = M4;
            dh4Var2.p = (int) (f9 + f10);
            RectF rectF4 = dh4Var2.c;
            RectF rectF5 = dh4Var2.b;
            RectF rectF6 = dh4Var2.a;
            float f11 = M2;
            int i14 = size - M2;
            float f12 = i14;
            rectF4.set(f11, f10, f12, i10 - M4);
            float f13 = M2 + M3;
            rectF6.set(f13, f8, cn.M(40.0f) + i11, cn.M(40.0f) + i9);
            dh4Var2.h = 1.0f;
            dh4Var2.f = rectF6.right + cn.M(12.0f);
            dh4Var2.g = cn.M(10.0f) + i9;
            dh4Var2.k = dh4Var2.f;
            dh4Var2.l = cn.M(22.0f) + i9;
            float f14 = i14 - M3;
            rectF5.set(i12 - M5, f8, f14, i9 + M5);
            float M7 = cn.M(10.0f);
            dh4Var2.o = M7;
            dh4Var2.n = M7;
            if (this.P) {
                f4 = j(f5, 0.75f, 300) + f10;
                rectF3.set(f11, f10, f12, f4);
            } else {
                rectF3.set(rectF5);
                f4 = f10;
            }
            dh4Var.n = cn.M(16.0f);
            dh4Var.o = 0.0f;
            float f15 = f4 + f6;
            rectF2.set(f13, f15, cn.M(40.0f) + i11, cn.M(40.0f) + f15);
            dh4Var.h = 1.0f;
            dh4Var.f = rectF2.right + cn.M(12.0f);
            dh4Var.g = cn.M(20.0f) + f15;
            this.b0 = k(this.M.d, textPaint, (int) (f5 - (M3 << 1)), 40, 21);
            dh4Var.k = f13;
            float M8 = f15 + cn.M(52.0f);
            dh4Var.l = M8;
            rectF.set(f11, f10, f12, o(f13, f14, M8 + this.b0.getHeight()) + f6);
            dh4Var.p = (int) (rectF.bottom + f10);
            i(rectF4.bottom - f6);
            dh4Var2.i = f14 - this.e0;
            if (this.P) {
                dh4Var2.i = (rectF5.left - cn.M(10.0f)) - this.e0;
            }
            dh4Var2.j = rectF6.top + cn.M(10.0f);
            this.g0 = (dh4Var2.i - cn.M(8.0f)) - dh4Var2.f;
            float M9 = (((f7 - cn.M(52.0f)) - f6) - this.e0) - cn.M(8.0f);
            this.h0 = M9;
            dh4Var.i = m(M9) + dh4Var.f + cn.M(8.0f);
            dh4Var.j = dh4Var.g;
            i3 = size;
        } else if (z) {
            int M10 = cn.M(48.0f);
            int M11 = (size - cn.M(66.0f)) - cn.M(14.0f);
            if (this.P) {
                i5 = cn.M(12.0f) + M10;
            } else {
                i5 = 0;
            }
            this.a0 = k(this.M.d, textPaint2, M11 - i5, 1, 19);
            dh4Var2.p = cn.M(64.0f);
            RectF rectF7 = dh4Var2.b;
            dh4Var2.a.set(cn.M(14.0f), cn.M(12.0f), cn.M(54.0f), cn.M(52.0f));
            dh4Var2.h = 1.0f;
            dh4Var2.f = cn.M(66.0f);
            dh4Var2.g = cn.M(22.0f);
            dh4Var2.k = cn.M(66.0f);
            dh4Var2.l = cn.M(33.0f);
            i3 = size;
            rectF7.set(yz6.y(14.0f, i3, M10), cn.M(8.0f), i3 - cn.M(14.0f), cn.M(8.0f) + M10);
            float M12 = cn.M(8.0f);
            dh4Var2.o = M12;
            dh4Var2.n = M12;
            dh4Var2.m = cn.M(66.0f);
            if (this.P) {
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
            dh4Var.o = f2;
            dh4Var.n = f2;
            float M13 = f3 + cn.M(12.0f);
            rectF2.set(cn.M(14.0f), M13, cn.M(54.0f), cn.M(40.0f) + M13);
            dh4Var.h = 1.0f;
            dh4Var.f = cn.M(66.0f);
            dh4Var.g = cn.M(10.0f) + M13;
            this.b0 = k(this.M.d, textPaint, i3 - cn.M(80.0f), 40, 21);
            dh4Var.k = cn.M(66.0f);
            dh4Var.l = M13 + cn.M(22.0f);
            dh4Var.p = cn.M(14.0f) + ((int) o(cn.M(66.0f), i3 - cn.M(14.0f), dh4Var.l + this.b0.getHeight()));
            dh4Var.m = cn.M(14.0f);
            i(dh4Var2.p - cn.M(4.0f));
            if (this.P) {
                i7 = M10 + cn.M(12.0f);
            } else {
                i7 = 0;
            }
            this.g0 = ((i6 + i7) - this.e0) - cn.M(8.0f);
            this.h0 = ((i3 - cn.M(80.0f)) - this.e0) - cn.M(8.0f);
            dh4Var2.i = m(this.g0) + cn.M(66.0f) + cn.M(6.0f);
            dh4Var.i = m(this.h0) + cn.M(66.0f) + cn.M(6.0f);
            dh4Var2.j = dh4Var2.g;
            dh4Var.j = dh4Var.g;
        } else {
            i3 = size;
            if (this.P) {
                f = 112.0f;
            } else {
                f = 25.0f;
            }
            this.a0 = k(this.M.d, textPaint2, i3 - cn.M(f), 3, 19);
            int M14 = cn.M((Math.max(1, k.getLineCount()) * 19) + 42);
            if (this.P) {
                i4 = cn.M(94.0f);
            } else {
                i4 = 0;
            }
            dh4Var2.p = Math.max(M14, i4);
            RectF rectF8 = dh4Var2.b;
            dh4Var2.a.set(cn.M(14.0f), cn.M(10.0f), cn.M(30.0f), cn.M(26.0f));
            dh4Var2.h = 0.8666667f;
            dh4Var2.f = cn.M(36.0f);
            dh4Var2.g = cn.M(18.0f);
            dh4Var2.k = cn.M(14.0f);
            dh4Var2.l = cn.M(31.0f);
            rectF8.set(i3 - cn.M(83.0f), cn.M(10.0f), i3 - cn.M(11.0f), cn.M(82.0f));
            float M15 = cn.M(8.0f);
            dh4Var2.o = M15;
            dh4Var2.n = M15;
            dh4Var2.m = cn.M(14.0f);
            int M16 = i3 - cn.M(74.0f);
            this.b0 = k(this.M.d, textPaint, M16, 40, 21);
            rectF2.set(cn.M(14.0f), cn.M(12.0f), cn.M(50.0f), cn.M(48.0f));
            dh4Var.h = 1.0f;
            dh4Var.f = cn.M(60.0f);
            dh4Var.g = cn.M(22.0f);
            dh4Var.k = cn.M(60.0f);
            float M17 = cn.M(36.0f);
            dh4Var.l = M17;
            float height = M17 + this.b0.getHeight();
            if (this.P) {
                rectF3.set(cn.M(60.0f), cn.M(10.0f) + height, cn.M(60.0f) + M16, height + cn.M(10.0f) + j(M16, 1.25f, 420));
                height = rectF3.bottom;
            } else {
                rectF3.set(rectF8);
            }
            float M18 = cn.M(10.0f);
            dh4Var.o = M18;
            dh4Var.n = M18;
            dh4Var.p = cn.M(14.0f) + ((int) o(cn.M(60.0f), cn.M(60.0f) + M16, height));
            dh4Var.m = cn.M(60.0f);
            i(dh4Var2.p - cn.M(4.0f));
            float f17 = this.e0;
            this.g0 = ((M - cn.M(28.0f)) - f17) / dh4Var2.h;
            this.h0 = (M16 - f17) - cn.M(8.0f);
            dh4Var2.i = (m(this.g0) * dh4Var2.h) + dh4Var2.f + cn.M(6.0f);
            dh4Var.i = m(this.h0) + dh4Var.f + cn.M(8.0f);
            dh4Var2.j = dh4Var2.g;
            dh4Var.j = dh4Var.g;
        }
        int i15 = dh4Var2.p;
        int i16 = dh4Var.p;
        setMeasuredDimension(i3, Math.round((1.0f - this.j0) * cn.Y1(this.T, i15, i16)));
    }

    public final void p() {
        eh4 eh4Var = this.L;
        if (eh4Var != null) {
            setProgress(((x08) eh4Var).F3.Y.a);
        }
    }

    public void setCollapse(float f) {
        if (this.j0 == f) {
            return;
        }
        this.j0 = f;
        requestLayout();
    }

    public void setHost(eh4 eh4Var) {
        this.L = eh4Var;
    }

    public void setProgress(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (this.T == max) {
            return;
        }
        this.T = max;
        requestLayout();
        invalidate();
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.S != z) {
            this.S = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}

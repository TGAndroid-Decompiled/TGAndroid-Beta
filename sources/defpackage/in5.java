package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.messenger.Utilities;
public class in5 extends View {
    public float A0;
    public final b61 B0;
    public final Rect C0;
    public final RectF D0;
    public float E;
    public final RectF E0;
    public float F;
    protected final Path F0;
    public final Paint G;
    public float G0;
    public CharSequence H;
    public float H0;
    public final io I;
    public float I0;
    public boolean J;
    public float J0;
    public final TextPaint K;
    public boolean K0;
    public Layout.Alignment L;
    public boolean L0;
    public StaticLayout M;
    public boolean M0;
    public xm N;
    private Path N0;
    public float O;
    public float O0;
    public float P;
    public Paint P0;
    public float Q;
    public Paint Q0;
    public final rd6 R;
    public LinearGradient R0;
    public float S;
    public Matrix S0;
    public float T;
    public LinearGradient T0;
    public boolean U;
    public long U0;
    public boolean V;
    public nu7 V0;
    public boolean W;
    public RenderNode W0;
    public float X0;
    public final int[] Y0;
    public final int[] Z0;
    public byte a;
    public final gn a0;
    public Paint a1;
    public float b;
    public tx9 b0;
    public Paint b1;
    public float c;
    public Paint c0;
    public Paint c1;
    public long d;
    public Drawable d0;
    public Paint d1;
    public boolean e;
    public float e0;
    public Paint e1;
    public final boolean f;
    public int f0;
    private final Path f1;
    public int g0;
    public float g1;
    public int h;
    public int h0;
    public float h1;
    public boolean i0;
    public float i1;
    public float j0;
    public final RectF j1;
    public float k0;
    public vd6 k1;
    public int l0;
    public qm0 m0;
    public Drawable n;
    public final float n0;
    public final float o0;
    public final float p0;
    public final float q0;
    public boolean r;
    public Runnable r0;
    public boolean s;
    public View s0;
    public float t0;
    public float u0;
    public float v0;
    public float w;
    public float w0;
    public final RectF x;
    public final int[] x0;
    public float y;
    public final oh y0;
    public ValueAnimator z0;

    public in5(Context context, int i) {
        super(context);
        this.b = 0.5f;
        this.c = 0.0f;
        this.d = 3500L;
        this.e = true;
        this.f = true;
        this.h = -1;
        this.s = true;
        this.w = bm.M(8.0f);
        this.x = new RectF(bm.M(11.0f), bm.M(6.0f), bm.M(11.0f), bm.M(7.0f));
        this.y = bm.M(2.0f);
        this.E = bm.M(7.0f);
        this.F = bm.M(6.0f);
        Paint paint = new Paint(1);
        this.G = paint;
        TextPaint textPaint = new TextPaint(1);
        this.K = textPaint;
        this.L = Layout.Alignment.ALIGN_NORMAL;
        this.R = new rd6();
        this.U = true;
        this.V = true;
        a73 a73Var = a73.h;
        this.a0 = new gn(350L, this, a73Var);
        this.f0 = bm.M(2.0f);
        this.n0 = bm.O(4.0f);
        this.o0 = bm.O(4.0f);
        this.p0 = bm.O(5.0f);
        this.q0 = bm.O(2.0f);
        this.t0 = Float.NaN;
        this.x0 = new int[2];
        this.y0 = new oh(this, (byte) 4);
        this.A0 = 1.0f;
        this.B0 = new b61(this, 2.0f, 5.0f);
        this.C0 = new Rect();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.F0 = new Path();
        this.L0 = true;
        this.X0 = -1.0f;
        this.Y0 = new int[2];
        this.Z0 = new int[2];
        this.f1 = new Path();
        this.h1 = bm.O(2.5f);
        this.i1 = bm.O(4.0f);
        this.j1 = new RectF();
        this.a = i;
        paint.setColor(-433575896);
        paint.setPathEffect(new CornerPathEffect(this.w));
        io ioVar = new io(true, true, false);
        this.I = ioVar;
        ioVar.n(0.4f, 320L, a73Var);
        ioVar.setCallback(this);
        w(14.0f);
        ioVar.u(-1);
        textPaint.setColor(-1);
    }

    public static int a(CharSequence charSequence, TextPaint textPaint) {
        if (TextUtils.indexOf(charSequence, '\n') >= 0) {
            return Integer.MAX_VALUE;
        }
        int length = charSequence.length() / 2;
        float f = 0.0f;
        int i = 0;
        int i2 = -1;
        float f2 = 0.0f;
        float f3 = Float.MAX_VALUE;
        float f4 = 0.0f;
        while (i < 10) {
            while (length > 0 && length < charSequence.length() && charSequence.charAt(length) != ' ') {
                length += i2;
            }
            f4 = h(charSequence.subSequence(0, length), textPaint);
            f2 = h(bm.q1(charSequence.subSequence(length, charSequence.length())), textPaint);
            if (f4 != f || f2 != f3) {
                if (f4 < f2) {
                    length++;
                    i2 = 1;
                } else {
                    length--;
                    i2 = -1;
                }
                if (length <= 0 || length >= charSequence.length()) {
                    break;
                }
                i++;
                f = f4;
                f3 = f2;
            } else {
                break;
            }
        }
        return (int) Math.ceil(Math.max(f4, f2));
    }

    public static CharSequence b(CharSequence charSequence, TextPaint textPaint) {
        int i;
        if (TextUtils.indexOf(charSequence, '\n') < 0) {
            int length = charSequence.length() / 2;
            float f = Float.MAX_VALUE;
            int i2 = 0;
            int i3 = -1;
            int i4 = -1;
            float f2 = 0.0f;
            float f3 = Float.MAX_VALUE;
            while (i2 < 10) {
                while (length > 0 && length < charSequence.length() && charSequence.charAt(length) != ' ') {
                    length += i3;
                }
                float h = h(charSequence.subSequence(0, length), textPaint);
                float h2 = h(bm.q1(charSequence.subSequence(length, charSequence.length())), textPaint);
                if (length > 0 && length < charSequence.length() && Math.max(h, h2) < f) {
                    f = Math.max(h, h2);
                    i4 = length;
                }
                if (h != f2 || h2 != f3) {
                    if (h < h2) {
                        length++;
                        i = 1;
                    } else {
                        length--;
                        i = -1;
                    }
                    if (length <= 0 || length >= charSequence.length()) {
                        break;
                    }
                    i2++;
                    f2 = h;
                    i3 = i;
                    f3 = h2;
                } else {
                    break;
                }
            }
            if (i4 >= 0) {
                return TextUtils.concat(bm.q1(charSequence.subSequence(0, i4)), "\n", bm.q1(charSequence.subSequence(i4, charSequence.length())));
            }
        }
        return charSequence;
    }

    private int getTextMaxWidth() {
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        RectF rectF = this.x;
        int i = measuredWidth - ((int) (rectF.left + rectF.right));
        int i2 = this.h;
        if (i2 > 0) {
            i = Math.min(i2, i);
        }
        return Math.max(0, i);
    }

    public static float h(CharSequence charSequence, TextPaint textPaint) {
        int spanStart;
        int spanEnd;
        CharSequence charSequence2;
        float f = 0.0f;
        if (charSequence == null) {
            return 0.0f;
        }
        if (!(charSequence instanceof Spanned)) {
            return textPaint.measureText(charSequence.toString());
        }
        Spanned spanned = (Spanned) charSequence;
        vkc[] vkcVarArr = (vkc[]) spanned.getSpans(0, charSequence.length(), vkc.class);
        ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) spanned.getSpans(0, charSequence.length(), ReplacementSpan.class);
        int i = 0;
        int i2 = 0;
        while (i < replacementSpanArr.length) {
            ReplacementSpan replacementSpan = replacementSpanArr[i];
            TextPaint textPaint2 = textPaint;
            i2 = (int) (Math.max(0.0f, replacementSpan.getSize(textPaint2, charSequence2, spanStart, spanEnd, textPaint.getFontMetricsInt()) - textPaint2.measureText(spanned, spanned.getSpanStart(replacementSpan), spanned.getSpanEnd(replacementSpan))) + i2);
            i++;
            textPaint = textPaint2;
            charSequence = charSequence;
        }
        CharSequence charSequence3 = charSequence;
        TextPaint textPaint3 = textPaint;
        if (vkcVarArr != null && vkcVarArr.length != 0) {
            int i3 = 0;
            for (int i4 = 0; i4 < vkcVarArr.length; i4++) {
                int spanStart2 = spanned.getSpanStart(vkcVarArr[i4]);
                int spanEnd2 = spanned.getSpanEnd(vkcVarArr[i4]);
                int max = Math.max(i3, spanStart2);
                if (max - i3 > 0) {
                    f += textPaint3.measureText(spanned, i3, max);
                }
                i3 = Math.max(max, spanEnd2);
                if (i3 - max > 0) {
                    Typeface typeface = textPaint3.getTypeface();
                    textPaint3.setTypeface(vkcVarArr[i4].a);
                    textPaint3.setTypeface(typeface);
                    f = textPaint3.measureText(spanned, max, i3) + f;
                }
            }
            int max2 = Math.max(i3, charSequence3.length());
            if (max2 - i3 > 0) {
                f += textPaint3.measureText(spanned, i3, max2);
            }
            return f + i2;
        }
        return textPaint3.measureText(charSequence3.toString()) + i2;
    }

    public final void A() {
        float f;
        float f2;
        if (getParent() instanceof View) {
            if (this.s0 != null || !Float.isNaN(this.t0)) {
                if (!isLaidOut()) {
                    post(new oh(this, (byte) 5));
                    return;
                }
                View view = this.s0;
                if (view != null) {
                    int[] iArr = this.x0;
                    view.getLocationInWindow(iArr);
                    ((View) getParent()).getLocationInWindow(iArr);
                    float f3 = iArr[0] - iArr[0];
                    float f4 = iArr[1] - iArr[1];
                    int width = this.s0.getWidth();
                    int height = this.s0.getHeight();
                    float f5 = f3 + this.w0;
                    byte b = this.a;
                    if (b != 0) {
                        float f6 = this.v0;
                        if (b != 1) {
                            if (b != 2) {
                                f = (width / 2.0f) + f5;
                                f2 = f4 - f6;
                            } else {
                                f = f5 - f6;
                            }
                        } else {
                            f = (width / 2.0f) + f5;
                            f2 = f4 + height + f6;
                        }
                    } else {
                        f = this.v0 + f5 + width;
                    }
                    f2 = f4 + (height / 2.0f);
                } else {
                    f = this.t0;
                    f2 = this.u0;
                }
                byte b2 = this.a;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 != 2) {
                            setTranslationY(f2 - ((getHeight() + getTop()) - getPaddingBottom()));
                            p(0.0f, (f - getLeft()) - getPaddingLeft());
                            return;
                        }
                        setTranslationX(f - ((getWidth() + getLeft()) - getPaddingRight()));
                        p(0.0f, (f2 - getTop()) - getPaddingTop());
                        return;
                    }
                    setTranslationY(f2 - (getPaddingTop() + getTop()));
                    p(0.0f, (f - getLeft()) - getPaddingLeft());
                    return;
                }
                setTranslationX(f - (getPaddingLeft() + getLeft()));
                p(0.0f, (f2 - getTop()) - getPaddingTop());
            }
        }
    }

    public void c(Canvas canvas, float f) {
        int[] iArr;
        int[] iArr2;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        int i4;
        if (this.V0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && this.V0.getWidth() > 0 && getWidth() > 0) {
            Rect rect = this.C0;
            if (!rect.isEmpty()) {
                float O = bm.O(12.0f);
                RenderNode renderNode = this.W0;
                if (renderNode == null) {
                    renderNode = new RenderNode("hintFrosted");
                    this.W0 = renderNode;
                }
                if (this.X0 != O) {
                    this.X0 = O;
                    renderNode.setRenderEffect(RenderEffect.createBlurEffect(O, O, Shader.TileMode.CLAMP));
                }
                int i5 = ((int) (O * 2.0f)) + 1;
                int i6 = rect.left - i5;
                int i7 = rect.top - i5;
                int i8 = i5 << 1;
                int width = rect.width() + i8;
                int height = rect.height() + i8;
                this.V0.getLocationInWindow(this.Y0);
                getLocationInWindow(this.Z0);
                this.W0.setPosition(0, 0, width, height);
                RecordingCanvas beginRecording = this.W0.beginRecording(width, height);
                beginRecording.drawColor(p0c.v0(null, p0c.X5, false));
                beginRecording.translate((iArr[0] - iArr2[0]) - i6, (iArr[1] - iArr2[1]) - i7);
                this.V0.draw(beginRecording);
                this.W0.endRecording();
                if (this.a1 == null) {
                    this.a1 = new Paint(1);
                    Paint paint = new Paint();
                    this.b1 = paint;
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    this.c1 = new Paint(1);
                    Paint paint2 = new Paint(1);
                    this.d1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.e1 = new Paint(1);
                }
                Path path = this.f1;
                path.rewind();
                float f5 = this.w;
                Path.Direction direction = Path.Direction.CW;
                RectF rectF = this.D0;
                path.addRoundRect(rectF, f5, f5, direction);
                byte b = this.a;
                if (b != 1) {
                    if (b != 3) {
                        i3 = height;
                        i4 = i6;
                        i2 = i7;
                        i = width;
                        f4 = 255.0f;
                        this.e1.setPathEffect(null);
                        this.e1.setColor(16777216);
                        this.e1.setShadowLayer(bm.O(8.0f), 0.0f, bm.O(4.0f), p0c.p1(f, 520093696));
                        canvas.drawPath(this.f1, this.e1);
                        this.a1.setPathEffect(null);
                        this.a1.setColor(-16777216);
                        this.a1.setAlpha((int) (f * f4));
                        int i9 = i4;
                        float f6 = i9;
                        int i10 = i2;
                        float f7 = i10;
                        float f8 = i9 + i;
                        float f9 = i10 + i3;
                        int saveLayer = canvas.saveLayer(f6, f7, f8, f9, null);
                        canvas.drawPath(this.f1, this.a1);
                        canvas.saveLayer(f6, f7, f8, f9, this.b1);
                        canvas.translate(f6, f7);
                        canvas.drawRenderNode(this.W0);
                        canvas.restoreToCount(saveLayer);
                        this.c1.setPathEffect(null);
                        this.c1.setColor(p0c.p1(f, Integer.MIN_VALUE));
                        canvas.drawPath(this.f1, this.c1);
                        this.d1.setStrokeWidth(bm.O(0.66f) * 2.0f);
                        this.d1.setColor(p0c.p1(f, 536870911));
                        canvas.save();
                        canvas.clipPath(this.f1);
                        canvas.drawPath(this.f1, this.d1);
                        canvas.restore();
                        d(canvas);
                        return;
                    }
                    f2 = rectF.bottom;
                    f3 = 1.0f;
                } else {
                    f2 = rectF.top;
                    f3 = -1.0f;
                }
                float f10 = this.G0;
                float f11 = this.F;
                float f12 = (f3 * f11) + f2;
                f4 = 255.0f;
                float f13 = this.E;
                float f14 = f10 - f13;
                float f15 = f10 + f13;
                i = width;
                float f16 = f3;
                i2 = i7;
                float hypot = (float) Math.hypot(f13, f11);
                float f17 = this.E / hypot;
                float f18 = this.F / hypot;
                float f19 = hypot / 2.0f;
                float min = Math.min(this.i1, f19);
                float min2 = Math.min(this.h1, f19);
                Path path2 = new Path();
                i3 = height;
                float f20 = f14 - min;
                path2.moveTo(f20, f2);
                float f21 = f17 * min;
                i4 = i6;
                float f22 = f18 * f16;
                float f23 = (f22 * min) + f2;
                path2.quadTo(f14, f2, f14 + f21, f23);
                float f24 = f17 * min2;
                float f25 = f12 - (f22 * min2);
                path2.lineTo(f10 - f24, f25);
                path2.quadTo(f10, f12, f24 + f10, f25);
                path2.lineTo(f15 - f21, f23);
                float f26 = min + f15;
                path2.quadTo(f15, f2, f26, f2);
                path2.lineTo(f26, f2 - (bm.O(2.0f) * f16));
                path2.lineTo(f20, f2 - (bm.O(2.0f) * f16));
                path2.close();
                path.op(path2, Path.Op.UNION);
                this.e1.setPathEffect(null);
                this.e1.setColor(16777216);
                this.e1.setShadowLayer(bm.O(8.0f), 0.0f, bm.O(4.0f), p0c.p1(f, 520093696));
                canvas.drawPath(this.f1, this.e1);
                this.a1.setPathEffect(null);
                this.a1.setColor(-16777216);
                this.a1.setAlpha((int) (f * f4));
                int i92 = i4;
                float f62 = i92;
                int i102 = i2;
                float f72 = i102;
                float f82 = i92 + i;
                float f92 = i102 + i3;
                int saveLayer2 = canvas.saveLayer(f62, f72, f82, f92, null);
                canvas.drawPath(this.f1, this.a1);
                canvas.saveLayer(f62, f72, f82, f92, this.b1);
                canvas.translate(f62, f72);
                canvas.drawRenderNode(this.W0);
                canvas.restoreToCount(saveLayer2);
                this.c1.setPathEffect(null);
                this.c1.setColor(p0c.p1(f, Integer.MIN_VALUE));
                canvas.drawPath(this.f1, this.c1);
                this.d1.setStrokeWidth(bm.O(0.66f) * 2.0f);
                this.d1.setColor(p0c.p1(f, 536870911));
                canvas.save();
                canvas.clipPath(this.f1);
                canvas.drawPath(this.f1, this.d1);
                canvas.restore();
                d(canvas);
                return;
            }
        }
        qm0 qm0Var = this.m0;
        if (qm0Var != null) {
            qm0Var.setAlpha(Math.max(1, (int) (f * 255.0f)));
            this.m0.draw(canvas);
            d(canvas);
            return;
        }
        int i11 = this.l0;
        Paint paint3 = this.G;
        if (i11 != 0) {
            paint3.setShadowLayer(this.j0, 0.0f, this.k0, p0c.p1(f, i11));
        }
        int alpha = paint3.getAlpha();
        paint3.setAlpha((int) (alpha * f));
        canvas.drawPath(this.F0, paint3);
        paint3.setAlpha(alpha);
        d(canvas);
    }

    public final void d(Canvas canvas) {
        if (this.M0) {
            int M = bm.M(64.0f);
            float currentTimeMillis = ((float) ((System.currentTimeMillis() - this.U0) % 4000)) / 4000.0f;
            float v = nu9.v(this.I0 * 4.0f, M << 1, currentTimeMillis, -M);
            this.S0.reset();
            this.S0.postTranslate(this.D0.left + v, 0.0f);
            this.R0.setLocalMatrix(this.S0);
            this.T0.setLocalMatrix(this.S0);
            canvas.drawPath(this.F0, this.P0);
            canvas.drawPath(this.N0, this.Q0);
            invalidate();
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        boolean z;
        float c;
        float f;
        RectF rectF;
        RectF rectF2;
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        in5 in5Var;
        RectF rectF3;
        float f6;
        float f7;
        float f8;
        float f9;
        Canvas canvas2;
        Drawable drawable;
        float f10;
        int paddingBottom;
        int paddingRight;
        if (!this.J || this.M != null) {
            if (this.W && !this.L0) {
                z = true;
            } else {
                z = false;
            }
            float e = this.a0.e(z);
            if (this.L0) {
                this.L0 = false;
                invalidate();
            }
            if (e <= 0.0f) {
                qm0 qm0Var = this.m0;
                if (qm0Var != null) {
                    qm0Var.setAlpha(0);
                    return;
                }
                return;
            }
            boolean z3 = this.J;
            io ioVar = this.I;
            if (z3) {
                c = this.P;
            } else {
                c = ioVar.c();
            }
            if (this.J) {
                f = this.Q;
            } else {
                f = ioVar.e;
            }
            if (this.r) {
                if (this.n == null) {
                    Drawable mutate = getContext().getResources().getDrawable(2131232249).mutate();
                    this.n = mutate;
                    mutate.setColorFilter(new PorterDuffColorFilter(2113929215, PorterDuff.Mode.MULTIPLY));
                }
                c += this.y + this.n.getIntrinsicWidth();
                f = Math.max(this.n.getIntrinsicHeight(), f);
            }
            if (this.d0 != null) {
                c += this.g0 + this.f0;
                f = Math.max(this.h0, f);
            }
            float f11 = c;
            RectF rectF4 = this.x;
            float f12 = rectF4.left + f11 + rectF4.right;
            float f13 = rectF4.top + f + rectF4.bottom;
            boolean z4 = this.K0;
            RectF rectF5 = this.D0;
            if (z4 && Math.abs(f12 - this.I0) <= 0.1f && Math.abs(f13 - this.J0) <= 0.1f) {
                in5Var = this;
                rectF = rectF4;
                f6 = f13;
                rectF3 = rectF5;
                f5 = f11;
            } else {
                Path path = this.F0;
                this.I0 = f12;
                this.J0 = f13;
                rectF = rectF4;
                e(path, f12, f13, 0.0f, rectF5, this.C0);
                if (this.m0 == null) {
                    rectF2 = rectF5;
                    f3 = f12;
                    f4 = f13;
                    f5 = f11;
                } else {
                    int round = Math.round(this.F);
                    int round2 = Math.round(rectF5.left);
                    int round3 = Math.round(rectF5.top);
                    int round4 = Math.round(rectF5.right);
                    int round5 = Math.round(rectF5.bottom);
                    byte b = this.a;
                    rectF2 = rectF5;
                    if (b != 0) {
                        if (b != 1) {
                            if (b != 2) {
                                round5 += round;
                            } else {
                                round4 += round;
                            }
                        } else {
                            round3 -= round;
                        }
                    } else {
                        round2 -= round;
                    }
                    if (b != 0 && b != 2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    qm0 qm0Var2 = this.m0;
                    if (z2) {
                        f2 = this.H0;
                    } else {
                        f2 = this.G0;
                    }
                    float f14 = round;
                    f3 = f12;
                    pm0 pm0Var = qm0Var2.S;
                    int i = pm0Var.n;
                    f4 = f13;
                    float f15 = this.n0;
                    f5 = f11;
                    float f16 = this.o0;
                    if (i != b || pm0Var.o != f2 || pm0Var.p != f14 || pm0Var.q != f15 || pm0Var.r != f16) {
                        pm0Var.n = b;
                        pm0Var.o = f2;
                        pm0Var.p = f14;
                        pm0Var.q = f15;
                        pm0Var.r = f16;
                        pm0Var.a();
                        qm0Var2.o();
                        qm0Var2.invalidateSelf();
                    }
                    this.m0.setBounds(round2, round3, round4, round5);
                }
                if (this.M0) {
                    rectF3 = rectF2;
                    f6 = f4;
                    e(this.N0, f3, f6, this.O0, this.E0, null);
                    in5Var = this;
                } else {
                    in5Var = this;
                    rectF3 = rectF2;
                    f6 = f4;
                }
            }
            if (in5Var.f) {
                f7 = e;
            } else {
                f7 = 1.0f;
            }
            canvas.save();
            if (e < 1.0f && in5Var.e) {
                float V1 = bm.V1(0.75f, 1.0f, e);
                canvas.scale(V1, V1, in5Var.G0, in5Var.H0);
            }
            float a = in5Var.B0.a(0.025f);
            if (a != 1.0f) {
                canvas.scale(a, a, in5Var.G0, in5Var.H0);
            }
            if (in5Var.A0 != 1.0f) {
                byte b2 = in5Var.a;
                int i2 = -1;
                if (b2 != 3) {
                    if (b2 == 1) {
                        paddingBottom = in5Var.getPaddingTop();
                    } else {
                        if (b2 == 0) {
                            paddingRight = in5Var.getPaddingLeft();
                        } else {
                            paddingRight = in5Var.getPaddingRight();
                        }
                        float max = (in5Var.A0 - 1.0f) * Math.max(paddingRight, bm.M(24.0f));
                        if (in5Var.a != 0) {
                            i2 = 1;
                        }
                        canvas.translate(max * i2, 0.0f);
                    }
                } else {
                    paddingBottom = in5Var.getPaddingBottom();
                }
                float max2 = (in5Var.A0 - 1.0f) * Math.max(paddingBottom, bm.M(24.0f));
                if (in5Var.a != 1) {
                    i2 = 1;
                }
                canvas.translate(0.0f, max2 * i2);
            }
            RectF rectF6 = bm.P;
            rectF6.set(rectF3);
            float f17 = -in5Var.F;
            rectF6.inset(f17, f17);
            in5Var.c(canvas, f7);
            tx9 tx9Var = in5Var.b0;
            if (tx9Var != null) {
                tx9Var.setAlpha((int) (f7 * 255.0f));
                in5Var.b0.setBounds(in5Var.C0);
                in5Var.b0.draw(canvas);
            }
            float f18 = ((rectF3.top + rectF.top) + (rectF3.bottom - rectF.bottom)) / 2.0f;
            Drawable drawable2 = in5Var.d0;
            if (drawable2 != null) {
                if (in5Var.i0) {
                    float f19 = (rectF.left / 2.0f) + 0.0f + rectF3.left;
                    float f20 = in5Var.e0 + f18;
                    float f21 = in5Var.h0 / 2.0f;
                    f8 = 255.0f;
                    drawable2.setBounds((int) f19, (int) (f20 - f21), (int) (f19 + in5Var.g0), (int) (f21 + f20));
                    f10 = in5Var.g0 + in5Var.f0 + 0.0f;
                } else {
                    f8 = 255.0f;
                    float f22 = (0.0f + rectF3.right) - (rectF.right / 2.0f);
                    float f23 = in5Var.e0 + f18;
                    float f24 = in5Var.h0 / 2.0f;
                    drawable2.setBounds((int) (f22 - in5Var.g0), (int) (f23 - f24), (int) f22, (int) (f24 + f23));
                    f10 = 0.0f;
                }
                in5Var.d0.setAlpha((int) (f7 * f8));
                in5Var.d0.draw(canvas);
                f9 = f10;
            } else {
                f8 = 255.0f;
                f9 = 0.0f;
            }
            if (in5Var.J) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, in5Var.getWidth(), Math.max(in5Var.getHeight(), f6), (int) (f7 * f8), 31);
                float f25 = ((f9 + rectF3.left) + rectF.left) - in5Var.O;
                in5Var.S = f25;
                float f26 = f18 - (in5Var.Q / 2.0f);
                in5Var.T = f26;
                canvas2.translate(f25, f26);
                if (in5Var.R.g(canvas2)) {
                    in5Var.invalidate();
                }
                in5Var.M.draw(canvas2);
                bn.drawAnimatedEmojis(canvas2, in5Var.M, in5Var.N, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                CharSequence charSequence = in5Var.H;
                if (charSequence != null) {
                    ioVar.t(charSequence, in5Var.W, true);
                    in5Var.H = null;
                }
                float f27 = rectF3.left;
                float f28 = rectF.left;
                float f29 = in5Var.Q / 2.0f;
                ioVar.setBounds((int) (f9 + f27 + f28), (int) (f18 - f29), (int) (f27 + f28 + f5), (int) (f29 + f18));
                ioVar.C = (int) (f7 * f8);
                ioVar.draw(canvas2);
            }
            if (in5Var.r) {
                if (in5Var.n == null) {
                    Drawable mutate2 = in5Var.getContext().getResources().getDrawable(2131232249).mutate();
                    in5Var.n = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(2113929215, PorterDuff.Mode.MULTIPLY));
                }
                in5Var.n.setAlpha((int) (f7 * f8));
                in5Var.n.setBounds((int) ((rectF3.right - (rectF.right * 0.66f)) - drawable.getIntrinsicWidth()), (int) (rectF3.centerY() - (in5Var.n.getIntrinsicHeight() / 2.0f)), (int) (rectF3.right - (rectF.right * 0.66f)), (int) ((in5Var.n.getIntrinsicHeight() / 2.0f) + rectF3.centerY()));
                in5Var.n.draw(canvas2);
            }
            canvas2.restore();
        }
    }

    public final void e(Path path, float f, float f2, float f3, RectF rectF, Rect rect) {
        float f4;
        float f5 = f / 2.0f;
        float f6 = f2 / 2.0f;
        float min = Math.min(this.w, Math.min(f5, f6));
        byte b = this.a;
        if (b != 1 && b != 3) {
            float i = Utilities.i(bm.Y1(this.b, getPaddingTop(), getMeasuredHeight() - getPaddingBottom()) + this.c, getMeasuredHeight() - getPaddingBottom(), getPaddingTop());
            float min2 = Math.min(Math.max(getPaddingTop(), i - f6) + f2, getMeasuredHeight() - getPaddingBottom());
            float f7 = min2 - f2;
            float f8 = this.E;
            f4 = Utilities.i(i, (min2 - min) - f8, f7 + min + f8);
            if (this.a == 0) {
                rectF.set(getPaddingLeft() + this.F, f7, getPaddingLeft() + this.F + f, min2);
            } else {
                rectF.set(((getMeasuredWidth() - getPaddingRight()) - this.F) - f, f7, (getMeasuredWidth() - getPaddingRight()) - this.F, min2);
            }
        } else {
            float i2 = Utilities.i(bm.Y1(this.b, getPaddingLeft(), getMeasuredWidth() - getPaddingRight()) + this.c, getMeasuredWidth() - getPaddingRight(), getPaddingLeft());
            float min3 = Math.min(Math.max(getPaddingLeft(), i2 - f5) + f, getMeasuredWidth() - getPaddingRight());
            float f9 = min3 - f;
            float f10 = this.E;
            float i3 = Utilities.i(i2, (min3 - min) - f10, f9 + min + f10);
            if (this.a == 1) {
                rectF.set(f9, getPaddingTop() + this.F, min3, getPaddingTop() + this.F + f2);
            } else {
                rectF.set(f9, ((getMeasuredHeight() - this.F) - getPaddingBottom()) - f2, min3, (getMeasuredHeight() - this.F) - getPaddingBottom());
            }
            f4 = i3;
        }
        float f11 = -f3;
        rectF.inset(f11, f11);
        if (rect != null) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        }
        path.rewind();
        boolean z = this.s;
        float f12 = rectF.left;
        RectF rectF2 = this.j1;
        if (z) {
            path.moveTo(f12, rectF.bottom);
        } else {
            float f13 = rectF.bottom;
            float f14 = min * 2.0f;
            rectF2.set(f12, f13 - f14, f14 + f12, f13);
            path.arcTo(rectF2, 90.0f, 90.0f);
        }
        if (this.a == 0) {
            path.lineTo(rectF.left, this.E + f4 + bm.M(2.0f));
            path.lineTo(rectF.left, this.E + f4);
            path.lineTo(rectF.left - this.F, bm.M(1.0f) + f4);
            float f15 = rectF.left - this.F;
            this.G0 = f15;
            this.H0 = f4;
            path.lineTo(f15, f4 - bm.M(1.0f));
            path.lineTo(rectF.left, f4 - this.E);
            path.lineTo(rectF.left, (f4 - this.E) - bm.M(2.0f));
            if (rect != null) {
                rect.left = (int) (rect.left - this.F);
            }
        }
        boolean z2 = this.s;
        float f16 = rectF.left;
        if (z2) {
            path.lineTo(f16, rectF.top);
        } else {
            float f17 = rectF.top;
            float f18 = min * 2.0f;
            rectF2.set(f16, f17, f16 + f18, f18 + f17);
            path.arcTo(rectF2, 180.0f, 90.0f);
        }
        if (this.a == 1) {
            path.lineTo((f4 - this.E) - bm.M(2.0f), rectF.top);
            path.lineTo(f4 - this.E, rectF.top);
            path.lineTo(f4 - bm.M(1.0f), rectF.top - this.F);
            this.G0 = f4;
            this.H0 = rectF.top - this.F;
            path.lineTo(bm.M(1.0f) + f4, rectF.top - this.F);
            path.lineTo(this.E + f4, rectF.top);
            path.lineTo(this.E + f4 + bm.M(2.0f), rectF.top);
            if (rect != null) {
                rect.top = (int) (rect.top - this.F);
            }
        }
        boolean z3 = this.s;
        float f19 = rectF.right;
        if (z3) {
            path.lineTo(f19, rectF.top);
        } else {
            float f20 = min * 2.0f;
            float f21 = rectF.top;
            rectF2.set(f19 - f20, f21, f19, f20 + f21);
            path.arcTo(rectF2, 270.0f, 90.0f);
        }
        if (this.a == 2) {
            path.lineTo(rectF.right, (f4 - this.E) - bm.M(2.0f));
            path.lineTo(rectF.right, f4 - this.E);
            path.lineTo(rectF.right + this.F, f4 - bm.M(1.0f));
            float f22 = rectF.right + this.F;
            this.G0 = f22;
            this.H0 = f4;
            path.lineTo(f22, bm.M(1.0f) + f4);
            path.lineTo(rectF.right, this.E + f4);
            path.lineTo(rectF.right, this.E + f4 + bm.M(2.0f));
            if (rect != null) {
                rect.right = (int) (rect.right + this.F);
            }
        }
        boolean z4 = this.s;
        float f23 = rectF.right;
        if (z4) {
            path.lineTo(f23, rectF.bottom);
        } else {
            float f24 = min * 2.0f;
            float f25 = rectF.bottom;
            rectF2.set(f23 - f24, f25 - f24, f23, f25);
            path.arcTo(rectF2, 0.0f, 90.0f);
        }
        if (this.a == 3) {
            path.lineTo(this.E + f4 + bm.M(2.0f), rectF.bottom);
            path.lineTo(this.E + f4, rectF.bottom);
            path.lineTo(bm.M(1.0f) + f4, rectF.bottom + this.F);
            this.G0 = f4;
            this.H0 = rectF.bottom + this.F;
            path.lineTo(f4 - bm.M(1.0f), rectF.bottom + this.F);
            path.lineTo(f4 - this.E, rectF.bottom);
            path.lineTo((f4 - this.E) - bm.M(2.0f), rectF.bottom);
            if (rect != null) {
                rect.bottom = (int) (rect.bottom + this.F);
            }
        }
        path.close();
        this.K0 = true;
    }

    public final void f(boolean z) {
        bm.r(this.y0);
        Runnable runnable = this.r0;
        if (runnable != null) {
            bm.r(runnable);
        }
        this.W = false;
        gn gnVar = this.a0;
        if (!z) {
            gnVar.getClass();
            gnVar.f(false, 0.0f);
        }
        invalidate();
        Runnable runnable2 = this.r0;
        if (runnable2 != null) {
            bm.h3(runnable2, gnVar.c * ((float) gnVar.g));
        }
        this.R.e(true);
    }

    public final void g(int i, CharSequence charSequence) {
        float f;
        int i2 = (this.g1 > 0.0f ? 1 : (this.g1 == 0.0f ? 0 : -1));
        TextPaint textPaint = this.K;
        if (i2 > 0) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            f = this.g1 - (fontMetrics.descent - fontMetrics.ascent);
        } else {
            f = 0.0f;
        }
        this.M = new StaticLayout(charSequence, textPaint, i, this.L, 1.0f, f, false);
        float f2 = i;
        float f3 = 0.0f;
        for (int i3 = 0; i3 < this.M.getLineCount(); i3++) {
            f2 = Math.min(f2, this.M.getLineLeft(i3));
            f3 = Math.max(f3, this.M.getLineRight(i3));
        }
        this.P = Math.max(0.0f, f3 - f2);
        this.Q = this.M.getHeight();
        this.O = f2;
        this.N = bn.update(0, this, this.N, this.M);
    }

    public View getAnchorView() {
        return this.s0;
    }

    public CharSequence getText() {
        CharSequence charSequence = this.H;
        if (charSequence != null) {
            return charSequence;
        }
        if (!this.J) {
            return this.I.i;
        }
        StaticLayout staticLayout = this.M;
        if (staticLayout != null) {
            return staticLayout.getText();
        }
        return null;
    }

    public TextPaint getTextPaint() {
        if (this.J) {
            return this.K;
        }
        return this.I.a;
    }

    public final void i(int i) {
        Paint paint = this.G;
        if (paint.getColor() != i) {
            paint.setColor(i);
            invalidate();
        }
    }

    public final void j(boolean z) {
        this.r = z;
        if (!this.J) {
            float f = 11.0f;
            float M = bm.M(11.0f);
            float M2 = bm.M(6.0f);
            if (this.r) {
                f = 15.0f;
            }
            this.x.set(M, M2, bm.M(f), bm.M(7.0f));
        }
    }

    public final void k(int i) {
        this.M0 = true;
        this.U0 = System.currentTimeMillis();
        this.N0 = new Path();
        this.O0 = bm.O(0.66f) / 2.0f;
        this.P0 = new Paint(1);
        this.Q0 = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, bm.M(64.0f), 0.0f, new int[]{p0c.p1(0.0f, i), p0c.p1(1.0f, i), p0c.p1(0.0f, i)}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        this.T0 = linearGradient;
        this.Q0.setShader(linearGradient);
        this.R0 = new LinearGradient(0.0f, 0.0f, bm.M(64.0f), 0.0f, new int[]{p0c.p1(0.0f, i), p0c.p1(0.5f, i), p0c.p1(0.0f, i)}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        this.S0 = new Matrix();
        this.P0.setShader(this.R0);
        this.Q0.setStyle(Paint.Style.STROKE);
        this.Q0.setStrokeJoin(Paint.Join.ROUND);
        this.Q0.setStrokeCap(Paint.Cap.ROUND);
        this.Q0.setStrokeWidth(bm.O(0.66f));
    }

    public final void l(sm0 sm0Var) {
        vm0 vm0Var = new vm0(null);
        vm0Var.e = new sz((byte) 11);
        vm0Var.f(872415231, 872415231);
        vm0Var.e(452984831, 452984831);
        vm0Var.d(808661811, 805306368);
        vm0Var.n = bm.O(6.0f);
        vm0Var.r = 0.0f;
        vm0Var.f = 1.0f;
        vm0Var.h = 1.0f;
        qm0 c = sm0Var.c(this, vm0Var, false);
        this.m0 = c;
        c.setCallback(this);
        this.m0.s(this.w + this.q0);
        this.m0.v((int) this.p0);
        qm0 qm0Var = this.m0;
        qm0Var.S.g = 1.0f;
        qm0Var.o();
        qm0 qm0Var2 = this.m0;
        if (!qm0Var2.R) {
            qm0Var2.R = true;
            qm0Var2.Q = null;
            qm0Var2.invalidateSelf();
        }
        this.m0.setAlpha(0);
        this.K0 = false;
        invalidate();
    }

    public final void m(Drawable drawable) {
        Drawable drawable2 = this.d0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.d0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            Drawable drawable3 = this.d0;
            if (drawable3 instanceof cd9) {
                this.d = Math.max(this.d, ((cd9) drawable3).n());
            }
            this.g0 = this.d0.getIntrinsicWidth();
            this.h0 = this.d0.getIntrinsicHeight();
            this.i0 = true;
        }
    }

    public final void n(float f, float f2, float f3, float f4) {
        this.x.set(bm.O(f), bm.O(f2), bm.O(f3), bm.O(f4));
    }

    public final void o(float f, float f2) {
        if (Math.abs(this.b - f) >= 1.0f || Math.abs(this.c - bm.M(f2)) >= 1.0f) {
            this.K0 = false;
            invalidate();
        }
        this.b = f;
        this.c = bm.M(f2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bn.release(this, this.N);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.W) {
            A();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.K0 = false;
        int textMaxWidth = getTextMaxWidth();
        io ioVar = this.I;
        ioVar.N = textMaxWidth;
        boolean z = this.J;
        CharSequence charSequence = this.H;
        if (z) {
            if (charSequence == null) {
                StaticLayout staticLayout = this.M;
                if (staticLayout != null) {
                    charSequence = staticLayout.getText();
                } else {
                    return;
                }
            }
            StaticLayout staticLayout2 = this.M;
            if (staticLayout2 == null || staticLayout2.getWidth() != textMaxWidth) {
                g(textMaxWidth, charSequence);
            }
        } else if (charSequence != null) {
            ioVar.t(charSequence, false, true);
        }
        this.H = null;
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void p(float f, float f2) {
        if (Math.abs(this.b - f) >= 1.0f || Math.abs(this.c - f2) >= 1.0f) {
            this.K0 = false;
            invalidate();
        }
        this.b = f;
        this.c = f2;
    }

    public final void q(boolean z) {
        this.J = z;
        float f = 15.0f;
        RectF rectF = this.x;
        if (z) {
            rectF.set(bm.M(15.0f), bm.M(8.0f), bm.M(15.0f), bm.M(8.0f));
            this.y = bm.M(6.0f);
            return;
        }
        float M = bm.M(11.0f);
        float M2 = bm.M(6.0f);
        if (!this.r) {
            f = 11.0f;
        }
        rectF.set(M, M2, bm.M(f), bm.M(7.0f));
        this.y = bm.M(2.0f);
    }

    public final void r(float f) {
        CornerPathEffect cornerPathEffect;
        float M = bm.M(f);
        this.w = M;
        qm0 qm0Var = this.m0;
        if (qm0Var != null) {
            qm0Var.s(M + this.q0);
        }
        CornerPathEffect cornerPathEffect2 = null;
        if (this.s) {
            cornerPathEffect = new CornerPathEffect(this.w);
        } else {
            cornerPathEffect = null;
        }
        this.G.setPathEffect(cornerPathEffect);
        Paint paint = this.c0;
        if (paint != null) {
            if (this.s) {
                cornerPathEffect2 = new CornerPathEffect(this.w);
            }
            paint.setPathEffect(cornerPathEffect2);
        }
    }

    public final void s() {
        this.s = false;
        this.G.setPathEffect(null);
    }

    public final void t(float f, float f2, int i) {
        this.j0 = f;
        this.k0 = f2;
        this.l0 = i;
        this.G.setShadowLayer(f, 0.0f, f2, i);
    }

    public final void u(CharSequence charSequence) {
        if (getMeasuredWidth() < 0) {
            this.H = charSequence;
        } else if (!this.J) {
            this.I.t(charSequence, false, true);
        } else {
            g(getTextMaxWidth(), charSequence);
        }
    }

    public final void v(String str, boolean z) {
        boolean z2;
        if (getMeasuredWidth() < 0) {
            this.H = str;
            return;
        }
        if (!wi6.a0 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.I.t(str, z2, true);
    }

    @Override
    public boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.I && drawable != this.b0 && drawable != this.d0 && drawable != this.m0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(float f) {
        this.I.w(bm.O(f));
        this.K.setTextSize(bm.O(f));
    }

    public final void x() {
        if (this.W && this.V) {
            ValueAnimator valueAnimator = this.z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.z0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.z0 = ofFloat;
            ofFloat.addUpdateListener(new kd4(this, (byte) 20));
            this.z0.addListener(new xx4(this, (byte) 10));
            this.z0.setInterpolator(a73.k);
            this.z0.setDuration(300L);
            this.z0.start();
        }
        bm.k2(getText());
        this.W = true;
        invalidate();
        oh ohVar = this.y0;
        bm.r(ohVar);
        long j = this.d;
        if (j > 0) {
            bm.h3(ohVar, j);
        }
        Runnable runnable = this.r0;
        if (runnable != null) {
            bm.r(runnable);
        }
    }

    public final void y(float f, float f2, boolean z) {
        this.s0 = null;
        this.t0 = f;
        this.u0 = f2;
        A();
        if (!this.W) {
            x();
            if (!z) {
                this.a0.a(true);
            }
        }
    }

    public final void z(View view, boolean z) {
        boolean z2;
        if (this.W && this.s0 == view) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.s0 = view;
        this.t0 = Float.NaN;
        A();
        if (!z2) {
            x();
            if (!z) {
                this.a0.a(true);
            }
        }
    }
}

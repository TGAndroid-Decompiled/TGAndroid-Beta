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
public class ss5 extends View {
    public final int[] A0;
    public final pi B0;
    public ValueAnimator C0;
    public float D0;
    public final t71 E0;
    public final Rect F0;
    public final RectF G0;
    public float H;
    public final RectF H0;
    public float I;
    protected final Path I0;
    public final Paint J;
    public float J0;
    public CharSequence K;
    public float K0;
    public final jp L;
    public float L0;
    public boolean M;
    public float M0;
    public final TextPaint N;
    public boolean N0;
    public Layout.Alignment O;
    public boolean O0;
    public StaticLayout P;
    public boolean P0;
    public yn Q;
    private Path Q0;
    public float R;
    public float R0;
    public float S;
    public Paint S0;
    public float T;
    public Paint T0;
    public final qj6 U;
    public LinearGradient U0;
    public float V;
    public Matrix V0;
    public float W;
    public LinearGradient W0;
    public long X0;
    public j08 Y0;
    public RenderNode Z0;
    public byte a;
    public boolean a0;
    public float a1;
    public float b;
    public boolean b0;
    public final int[] b1;
    public float c;
    public boolean c0;
    public final int[] c1;
    public long d;
    public final io d0;
    public Paint d1;
    public boolean e;
    public k3a e0;
    public Paint e1;
    public final boolean f;
    public Paint f0;
    public Paint f1;
    public Drawable g0;
    public Paint g1;
    public int h;
    public float h0;
    public Paint h1;
    public int i0;
    private final Path i1;
    public int j0;
    public float j1;
    public int k0;
    public float k1;
    public boolean l0;
    public float l1;
    public float m0;
    public final RectF m1;
    public Drawable n;
    public float n0;
    public uj6 n1;
    public int o0;
    public ho0 p0;
    public final float q0;
    public boolean r;
    public final float r0;
    public boolean s;
    public final float s0;
    public final float t0;
    public Runnable u0;
    public View v0;
    public float w;
    public float w0;
    public final RectF x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public ss5(Context context, int i) {
        super(context);
        this.b = 0.5f;
        this.c = 0.0f;
        this.d = 3500L;
        this.e = true;
        this.f = true;
        this.h = -1;
        this.s = true;
        this.w = cn.M(8.0f);
        this.x = new RectF(cn.M(11.0f), cn.M(6.0f), cn.M(11.0f), cn.M(7.0f));
        this.y = cn.M(2.0f);
        this.H = cn.M(7.0f);
        this.I = cn.M(6.0f);
        Paint paint = new Paint(1);
        this.J = paint;
        TextPaint textPaint = new TextPaint(1);
        this.N = textPaint;
        this.O = Layout.Alignment.ALIGN_NORMAL;
        this.U = new qj6();
        this.a0 = true;
        this.b0 = true;
        k93 k93Var = k93.h;
        this.d0 = new io(350L, this, k93Var);
        this.i0 = cn.M(2.0f);
        this.q0 = cn.O(4.0f);
        this.r0 = cn.O(4.0f);
        this.s0 = cn.O(5.0f);
        this.t0 = cn.O(2.0f);
        this.w0 = Float.NaN;
        this.A0 = new int[2];
        this.B0 = new pi(this, (byte) 4);
        this.D0 = 1.0f;
        this.E0 = new t71(this, 2.0f, 5.0f);
        this.F0 = new Rect();
        this.G0 = new RectF();
        this.H0 = new RectF();
        this.I0 = new Path();
        this.O0 = true;
        this.a1 = -1.0f;
        this.b1 = new int[2];
        this.c1 = new int[2];
        this.i1 = new Path();
        this.k1 = cn.O(2.5f);
        this.l1 = cn.O(4.0f);
        this.m1 = new RectF();
        this.a = i;
        paint.setColor(-433575896);
        paint.setPathEffect(new CornerPathEffect(this.w));
        jp jpVar = new jp(true, true, false);
        this.L = jpVar;
        jpVar.n(0.4f, 320L, k93Var);
        jpVar.setCallback(this);
        x(14.0f);
        jpVar.u(-1);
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
            f2 = h(cn.q1(charSequence.subSequence(length, charSequence.length())), textPaint);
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
                float h2 = h(cn.q1(charSequence.subSequence(length, charSequence.length())), textPaint);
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
                return TextUtils.concat(cn.q1(charSequence.subSequence(0, i4)), "\n", cn.q1(charSequence.subSequence(i4, charSequence.length())));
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
        vrc[] vrcVarArr = (vrc[]) spanned.getSpans(0, charSequence.length(), vrc.class);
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
        if (vrcVarArr != null && vrcVarArr.length != 0) {
            int i3 = 0;
            for (int i4 = 0; i4 < vrcVarArr.length; i4++) {
                int spanStart2 = spanned.getSpanStart(vrcVarArr[i4]);
                int spanEnd2 = spanned.getSpanEnd(vrcVarArr[i4]);
                int max = Math.max(i3, spanStart2);
                if (max - i3 > 0) {
                    f += textPaint3.measureText(spanned, i3, max);
                }
                i3 = Math.max(max, spanEnd2);
                if (i3 - max > 0) {
                    Typeface typeface = textPaint3.getTypeface();
                    textPaint3.setTypeface(vrcVarArr[i4].a);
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

    public final void A(View view, boolean z) {
        boolean z2;
        if (this.c0 && this.v0 == view) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v0 = view;
        this.w0 = Float.NaN;
        B();
        if (!z2) {
            y();
            if (!z) {
                this.d0.a(true);
            }
        }
    }

    public final void B() {
        float f;
        float f2;
        if (getParent() instanceof View) {
            if (this.v0 != null || !Float.isNaN(this.w0)) {
                if (!isLaidOut()) {
                    post(new pi(this, (byte) 5));
                    return;
                }
                View view = this.v0;
                if (view != null) {
                    int[] iArr = this.A0;
                    view.getLocationInWindow(iArr);
                    ((View) getParent()).getLocationInWindow(iArr);
                    float f3 = iArr[0] - iArr[0];
                    float f4 = iArr[1] - iArr[1];
                    int width = this.v0.getWidth();
                    int height = this.v0.getHeight();
                    float f5 = f3 + this.z0;
                    byte b = this.a;
                    if (b != 0) {
                        float f6 = this.y0;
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
                        f = this.y0 + f5 + width;
                    }
                    f2 = f4 + (height / 2.0f);
                } else {
                    f = this.w0;
                    f2 = this.x0;
                }
                byte b2 = this.a;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 != 2) {
                            setTranslationY(f2 - ((getHeight() + getTop()) - getPaddingBottom()));
                            q(0.0f, (f - getLeft()) - getPaddingLeft());
                            return;
                        }
                        setTranslationX(f - ((getWidth() + getLeft()) - getPaddingRight()));
                        q(0.0f, (f2 - getTop()) - getPaddingTop());
                        return;
                    }
                    setTranslationY(f2 - (getPaddingTop() + getTop()));
                    q(0.0f, (f - getLeft()) - getPaddingLeft());
                    return;
                }
                setTranslationX(f - (getPaddingLeft() + getLeft()));
                q(0.0f, (f2 - getTop()) - getPaddingTop());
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
        if (this.Y0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && this.Y0.getWidth() > 0 && getWidth() > 0) {
            Rect rect = this.F0;
            if (!rect.isEmpty()) {
                float O = cn.O(12.0f);
                RenderNode renderNode = this.Z0;
                if (renderNode == null) {
                    renderNode = new RenderNode("hintFrosted");
                    this.Z0 = renderNode;
                }
                if (this.a1 != O) {
                    this.a1 = O;
                    renderNode.setRenderEffect(RenderEffect.createBlurEffect(O, O, Shader.TileMode.CLAMP));
                }
                int i5 = ((int) (O * 2.0f)) + 1;
                int i6 = rect.left - i5;
                int i7 = rect.top - i5;
                int i8 = i5 << 1;
                int width = rect.width() + i8;
                int height = rect.height() + i8;
                this.Y0.getLocationInWindow(this.b1);
                getLocationInWindow(this.c1);
                this.Z0.setPosition(0, 0, width, height);
                RecordingCanvas beginRecording = this.Z0.beginRecording(width, height);
                beginRecording.drawColor(d7c.v0(null, d7c.X5, false));
                beginRecording.translate((iArr[0] - iArr2[0]) - i6, (iArr[1] - iArr2[1]) - i7);
                this.Y0.draw(beginRecording);
                this.Z0.endRecording();
                if (this.d1 == null) {
                    this.d1 = new Paint(1);
                    Paint paint = new Paint();
                    this.e1 = paint;
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    this.f1 = new Paint(1);
                    Paint paint2 = new Paint(1);
                    this.g1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.h1 = new Paint(1);
                }
                Path path = this.i1;
                path.rewind();
                float f5 = this.w;
                Path.Direction direction = Path.Direction.CW;
                RectF rectF = this.G0;
                path.addRoundRect(rectF, f5, f5, direction);
                byte b = this.a;
                if (b != 1) {
                    if (b != 3) {
                        i3 = height;
                        i4 = i6;
                        i2 = i7;
                        i = width;
                        f4 = 255.0f;
                        this.h1.setPathEffect(null);
                        this.h1.setColor(16777216);
                        this.h1.setShadowLayer(cn.O(8.0f), 0.0f, cn.O(4.0f), d7c.q1(f, 520093696));
                        canvas.drawPath(this.i1, this.h1);
                        this.d1.setPathEffect(null);
                        this.d1.setColor(-16777216);
                        this.d1.setAlpha((int) (f * f4));
                        int i9 = i4;
                        float f6 = i9;
                        int i10 = i2;
                        float f7 = i10;
                        float f8 = i9 + i;
                        float f9 = i10 + i3;
                        int saveLayer = canvas.saveLayer(f6, f7, f8, f9, null);
                        canvas.drawPath(this.i1, this.d1);
                        canvas.saveLayer(f6, f7, f8, f9, this.e1);
                        canvas.translate(f6, f7);
                        canvas.drawRenderNode(this.Z0);
                        canvas.restoreToCount(saveLayer);
                        this.f1.setPathEffect(null);
                        this.f1.setColor(d7c.q1(f, Integer.MIN_VALUE));
                        canvas.drawPath(this.i1, this.f1);
                        this.g1.setStrokeWidth(cn.O(0.66f) * 2.0f);
                        this.g1.setColor(d7c.q1(f, 536870911));
                        canvas.save();
                        canvas.clipPath(this.i1);
                        canvas.drawPath(this.i1, this.g1);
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
                float f10 = this.J0;
                float f11 = this.I;
                float f12 = (f3 * f11) + f2;
                f4 = 255.0f;
                float f13 = this.H;
                float f14 = f10 - f13;
                float f15 = f10 + f13;
                i = width;
                float f16 = f3;
                i2 = i7;
                float hypot = (float) Math.hypot(f13, f11);
                float f17 = this.H / hypot;
                float f18 = this.I / hypot;
                float f19 = hypot / 2.0f;
                float min = Math.min(this.l1, f19);
                float min2 = Math.min(this.k1, f19);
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
                path2.lineTo(f26, f2 - (cn.O(2.0f) * f16));
                path2.lineTo(f20, f2 - (cn.O(2.0f) * f16));
                path2.close();
                path.op(path2, Path.Op.UNION);
                this.h1.setPathEffect(null);
                this.h1.setColor(16777216);
                this.h1.setShadowLayer(cn.O(8.0f), 0.0f, cn.O(4.0f), d7c.q1(f, 520093696));
                canvas.drawPath(this.i1, this.h1);
                this.d1.setPathEffect(null);
                this.d1.setColor(-16777216);
                this.d1.setAlpha((int) (f * f4));
                int i92 = i4;
                float f62 = i92;
                int i102 = i2;
                float f72 = i102;
                float f82 = i92 + i;
                float f92 = i102 + i3;
                int saveLayer2 = canvas.saveLayer(f62, f72, f82, f92, null);
                canvas.drawPath(this.i1, this.d1);
                canvas.saveLayer(f62, f72, f82, f92, this.e1);
                canvas.translate(f62, f72);
                canvas.drawRenderNode(this.Z0);
                canvas.restoreToCount(saveLayer2);
                this.f1.setPathEffect(null);
                this.f1.setColor(d7c.q1(f, Integer.MIN_VALUE));
                canvas.drawPath(this.i1, this.f1);
                this.g1.setStrokeWidth(cn.O(0.66f) * 2.0f);
                this.g1.setColor(d7c.q1(f, 536870911));
                canvas.save();
                canvas.clipPath(this.i1);
                canvas.drawPath(this.i1, this.g1);
                canvas.restore();
                d(canvas);
                return;
            }
        }
        ho0 ho0Var = this.p0;
        if (ho0Var != null) {
            ho0Var.setAlpha(Math.max(1, (int) (f * 255.0f)));
            this.p0.draw(canvas);
            d(canvas);
            return;
        }
        int i11 = this.o0;
        Paint paint3 = this.J;
        if (i11 != 0) {
            paint3.setShadowLayer(this.m0, 0.0f, this.n0, d7c.q1(f, i11));
        }
        int alpha = paint3.getAlpha();
        paint3.setAlpha((int) (alpha * f));
        canvas.drawPath(this.I0, paint3);
        paint3.setAlpha(alpha);
        d(canvas);
    }

    public final void d(Canvas canvas) {
        if (this.P0) {
            int M = cn.M(64.0f);
            float currentTimeMillis = ((float) ((System.currentTimeMillis() - this.X0) % 4000)) / 4000.0f;
            float f = bxb.f(this.L0 * 4.0f, M << 1, currentTimeMillis, -M);
            this.V0.reset();
            this.V0.postTranslate(this.G0.left + f, 0.0f);
            this.U0.setLocalMatrix(this.V0);
            this.W0.setLocalMatrix(this.V0);
            canvas.drawPath(this.I0, this.S0);
            canvas.drawPath(this.Q0, this.T0);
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
        ss5 ss5Var;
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
        if (!this.M || this.P != null) {
            if (this.c0 && !this.O0) {
                z = true;
            } else {
                z = false;
            }
            float e = this.d0.e(z);
            if (this.O0) {
                this.O0 = false;
                invalidate();
            }
            if (e <= 0.0f) {
                ho0 ho0Var = this.p0;
                if (ho0Var != null) {
                    ho0Var.setAlpha(0);
                    return;
                }
                return;
            }
            boolean z3 = this.M;
            jp jpVar = this.L;
            if (z3) {
                c = this.S;
            } else {
                c = jpVar.c();
            }
            if (this.M) {
                f = this.T;
            } else {
                f = jpVar.e;
            }
            if (this.r) {
                if (this.n == null) {
                    Drawable mutate = getContext().getResources().getDrawable(2131232250).mutate();
                    this.n = mutate;
                    mutate.setColorFilter(new PorterDuffColorFilter(2113929215, PorterDuff.Mode.MULTIPLY));
                }
                c += this.y + this.n.getIntrinsicWidth();
                f = Math.max(this.n.getIntrinsicHeight(), f);
            }
            if (this.g0 != null) {
                c += this.j0 + this.i0;
                f = Math.max(this.k0, f);
            }
            float f11 = c;
            RectF rectF4 = this.x;
            float f12 = rectF4.left + f11 + rectF4.right;
            float f13 = rectF4.top + f + rectF4.bottom;
            boolean z4 = this.N0;
            RectF rectF5 = this.G0;
            if (z4 && Math.abs(f12 - this.L0) <= 0.1f && Math.abs(f13 - this.M0) <= 0.1f) {
                ss5Var = this;
                rectF = rectF4;
                f6 = f13;
                rectF3 = rectF5;
                f5 = f11;
            } else {
                Path path = this.I0;
                this.L0 = f12;
                this.M0 = f13;
                rectF = rectF4;
                e(path, f12, f13, 0.0f, rectF5, this.F0);
                if (this.p0 == null) {
                    rectF2 = rectF5;
                    f3 = f12;
                    f4 = f13;
                    f5 = f11;
                } else {
                    int round = Math.round(this.I);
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
                    ho0 ho0Var2 = this.p0;
                    if (z2) {
                        f2 = this.K0;
                    } else {
                        f2 = this.J0;
                    }
                    float f14 = round;
                    f3 = f12;
                    go0 go0Var = ho0Var2.V;
                    int i = go0Var.n;
                    f4 = f13;
                    float f15 = this.q0;
                    f5 = f11;
                    float f16 = this.r0;
                    if (i != b || go0Var.o != f2 || go0Var.p != f14 || go0Var.q != f15 || go0Var.r != f16) {
                        go0Var.n = b;
                        go0Var.o = f2;
                        go0Var.p = f14;
                        go0Var.q = f15;
                        go0Var.r = f16;
                        go0Var.a();
                        ho0Var2.o();
                        ho0Var2.invalidateSelf();
                    }
                    this.p0.setBounds(round2, round3, round4, round5);
                }
                if (this.P0) {
                    rectF3 = rectF2;
                    f6 = f4;
                    e(this.Q0, f3, f6, this.R0, this.H0, null);
                    ss5Var = this;
                } else {
                    ss5Var = this;
                    rectF3 = rectF2;
                    f6 = f4;
                }
            }
            if (ss5Var.f) {
                f7 = e;
            } else {
                f7 = 1.0f;
            }
            canvas.save();
            if (e < 1.0f && ss5Var.e) {
                float V1 = cn.V1(0.75f, 1.0f, e);
                canvas.scale(V1, V1, ss5Var.J0, ss5Var.K0);
            }
            float a = ss5Var.E0.a(0.025f);
            if (a != 1.0f) {
                canvas.scale(a, a, ss5Var.J0, ss5Var.K0);
            }
            if (ss5Var.D0 != 1.0f) {
                byte b2 = ss5Var.a;
                int i2 = -1;
                if (b2 != 3) {
                    if (b2 == 1) {
                        paddingBottom = ss5Var.getPaddingTop();
                    } else {
                        if (b2 == 0) {
                            paddingRight = ss5Var.getPaddingLeft();
                        } else {
                            paddingRight = ss5Var.getPaddingRight();
                        }
                        float max = (ss5Var.D0 - 1.0f) * Math.max(paddingRight, cn.M(24.0f));
                        if (ss5Var.a != 0) {
                            i2 = 1;
                        }
                        canvas.translate(max * i2, 0.0f);
                    }
                } else {
                    paddingBottom = ss5Var.getPaddingBottom();
                }
                float max2 = (ss5Var.D0 - 1.0f) * Math.max(paddingBottom, cn.M(24.0f));
                if (ss5Var.a != 1) {
                    i2 = 1;
                }
                canvas.translate(0.0f, max2 * i2);
            }
            RectF rectF6 = cn.P;
            rectF6.set(rectF3);
            float f17 = -ss5Var.I;
            rectF6.inset(f17, f17);
            ss5Var.c(canvas, f7);
            k3a k3aVar = ss5Var.e0;
            if (k3aVar != null) {
                k3aVar.setAlpha((int) (f7 * 255.0f));
                ss5Var.e0.setBounds(ss5Var.F0);
                ss5Var.e0.draw(canvas);
            }
            float f18 = ((rectF3.top + rectF.top) + (rectF3.bottom - rectF.bottom)) / 2.0f;
            Drawable drawable2 = ss5Var.g0;
            if (drawable2 != null) {
                if (ss5Var.l0) {
                    float f19 = (rectF.left / 2.0f) + 0.0f + rectF3.left;
                    float f20 = ss5Var.h0 + f18;
                    float f21 = ss5Var.k0 / 2.0f;
                    f8 = 255.0f;
                    drawable2.setBounds((int) f19, (int) (f20 - f21), (int) (f19 + ss5Var.j0), (int) (f21 + f20));
                    f10 = ss5Var.j0 + ss5Var.i0 + 0.0f;
                } else {
                    f8 = 255.0f;
                    float f22 = (0.0f + rectF3.right) - (rectF.right / 2.0f);
                    float f23 = ss5Var.h0 + f18;
                    float f24 = ss5Var.k0 / 2.0f;
                    drawable2.setBounds((int) (f22 - ss5Var.j0), (int) (f23 - f24), (int) f22, (int) (f24 + f23));
                    f10 = 0.0f;
                }
                ss5Var.g0.setAlpha((int) (f7 * f8));
                ss5Var.g0.draw(canvas);
                f9 = f10;
            } else {
                f8 = 255.0f;
                f9 = 0.0f;
            }
            if (ss5Var.M) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ss5Var.getWidth(), Math.max(ss5Var.getHeight(), f6), (int) (f7 * f8), 31);
                float f25 = ((f9 + rectF3.left) + rectF.left) - ss5Var.R;
                ss5Var.V = f25;
                float f26 = f18 - (ss5Var.T / 2.0f);
                ss5Var.W = f26;
                canvas2.translate(f25, f26);
                if (ss5Var.U.g(canvas2)) {
                    ss5Var.invalidate();
                }
                ss5Var.P.draw(canvas2);
                co.drawAnimatedEmojis(canvas2, ss5Var.P, ss5Var.Q, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                CharSequence charSequence = ss5Var.K;
                if (charSequence != null) {
                    jpVar.t(charSequence, ss5Var.c0, true);
                    ss5Var.K = null;
                }
                float f27 = rectF3.left;
                float f28 = rectF.left;
                float f29 = ss5Var.T / 2.0f;
                jpVar.setBounds((int) (f9 + f27 + f28), (int) (f18 - f29), (int) (f27 + f28 + f5), (int) (f29 + f18));
                jpVar.C = (int) (f7 * f8);
                jpVar.draw(canvas2);
            }
            if (ss5Var.r) {
                if (ss5Var.n == null) {
                    Drawable mutate2 = ss5Var.getContext().getResources().getDrawable(2131232250).mutate();
                    ss5Var.n = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(2113929215, PorterDuff.Mode.MULTIPLY));
                }
                ss5Var.n.setAlpha((int) (f7 * f8));
                ss5Var.n.setBounds((int) ((rectF3.right - (rectF.right * 0.66f)) - drawable.getIntrinsicWidth()), (int) (rectF3.centerY() - (ss5Var.n.getIntrinsicHeight() / 2.0f)), (int) (rectF3.right - (rectF.right * 0.66f)), (int) ((ss5Var.n.getIntrinsicHeight() / 2.0f) + rectF3.centerY()));
                ss5Var.n.draw(canvas2);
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
            float i = Utilities.i(cn.Y1(this.b, getPaddingTop(), getMeasuredHeight() - getPaddingBottom()) + this.c, getMeasuredHeight() - getPaddingBottom(), getPaddingTop());
            float min2 = Math.min(Math.max(getPaddingTop(), i - f6) + f2, getMeasuredHeight() - getPaddingBottom());
            float f7 = min2 - f2;
            float f8 = this.H;
            f4 = Utilities.i(i, (min2 - min) - f8, f7 + min + f8);
            if (this.a == 0) {
                rectF.set(getPaddingLeft() + this.I, f7, getPaddingLeft() + this.I + f, min2);
            } else {
                rectF.set(((getMeasuredWidth() - getPaddingRight()) - this.I) - f, f7, (getMeasuredWidth() - getPaddingRight()) - this.I, min2);
            }
        } else {
            float i2 = Utilities.i(cn.Y1(this.b, getPaddingLeft(), getMeasuredWidth() - getPaddingRight()) + this.c, getMeasuredWidth() - getPaddingRight(), getPaddingLeft());
            float min3 = Math.min(Math.max(getPaddingLeft(), i2 - f5) + f, getMeasuredWidth() - getPaddingRight());
            float f9 = min3 - f;
            float f10 = this.H;
            float i3 = Utilities.i(i2, (min3 - min) - f10, f9 + min + f10);
            if (this.a == 1) {
                rectF.set(f9, getPaddingTop() + this.I, min3, getPaddingTop() + this.I + f2);
            } else {
                rectF.set(f9, ((getMeasuredHeight() - this.I) - getPaddingBottom()) - f2, min3, (getMeasuredHeight() - this.I) - getPaddingBottom());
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
        RectF rectF2 = this.m1;
        if (z) {
            path.moveTo(f12, rectF.bottom);
        } else {
            float f13 = rectF.bottom;
            float f14 = min * 2.0f;
            rectF2.set(f12, f13 - f14, f14 + f12, f13);
            path.arcTo(rectF2, 90.0f, 90.0f);
        }
        if (this.a == 0) {
            path.lineTo(rectF.left, this.H + f4 + cn.M(2.0f));
            path.lineTo(rectF.left, this.H + f4);
            path.lineTo(rectF.left - this.I, cn.M(1.0f) + f4);
            float f15 = rectF.left - this.I;
            this.J0 = f15;
            this.K0 = f4;
            path.lineTo(f15, f4 - cn.M(1.0f));
            path.lineTo(rectF.left, f4 - this.H);
            path.lineTo(rectF.left, (f4 - this.H) - cn.M(2.0f));
            if (rect != null) {
                rect.left = (int) (rect.left - this.I);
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
            path.lineTo((f4 - this.H) - cn.M(2.0f), rectF.top);
            path.lineTo(f4 - this.H, rectF.top);
            path.lineTo(f4 - cn.M(1.0f), rectF.top - this.I);
            this.J0 = f4;
            this.K0 = rectF.top - this.I;
            path.lineTo(cn.M(1.0f) + f4, rectF.top - this.I);
            path.lineTo(this.H + f4, rectF.top);
            path.lineTo(this.H + f4 + cn.M(2.0f), rectF.top);
            if (rect != null) {
                rect.top = (int) (rect.top - this.I);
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
            path.lineTo(rectF.right, (f4 - this.H) - cn.M(2.0f));
            path.lineTo(rectF.right, f4 - this.H);
            path.lineTo(rectF.right + this.I, f4 - cn.M(1.0f));
            float f22 = rectF.right + this.I;
            this.J0 = f22;
            this.K0 = f4;
            path.lineTo(f22, cn.M(1.0f) + f4);
            path.lineTo(rectF.right, this.H + f4);
            path.lineTo(rectF.right, this.H + f4 + cn.M(2.0f));
            if (rect != null) {
                rect.right = (int) (rect.right + this.I);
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
            path.lineTo(this.H + f4 + cn.M(2.0f), rectF.bottom);
            path.lineTo(this.H + f4, rectF.bottom);
            path.lineTo(cn.M(1.0f) + f4, rectF.bottom + this.I);
            this.J0 = f4;
            this.K0 = rectF.bottom + this.I;
            path.lineTo(f4 - cn.M(1.0f), rectF.bottom + this.I);
            path.lineTo(f4 - this.H, rectF.bottom);
            path.lineTo((f4 - this.H) - cn.M(2.0f), rectF.bottom);
            if (rect != null) {
                rect.bottom = (int) (rect.bottom + this.I);
            }
        }
        path.close();
        this.N0 = true;
    }

    public final void f(boolean z) {
        cn.r(this.B0);
        Runnable runnable = this.u0;
        if (runnable != null) {
            cn.r(runnable);
        }
        this.c0 = false;
        io ioVar = this.d0;
        if (!z) {
            ioVar.getClass();
            ioVar.f(false, 0.0f);
        }
        invalidate();
        Runnable runnable2 = this.u0;
        if (runnable2 != null) {
            cn.h3(runnable2, ioVar.c * ((float) ioVar.g));
        }
        this.U.e(true);
    }

    public final void g(int i, CharSequence charSequence) {
        float f;
        int i2 = (this.j1 > 0.0f ? 1 : (this.j1 == 0.0f ? 0 : -1));
        TextPaint textPaint = this.N;
        if (i2 > 0) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            f = this.j1 - (fontMetrics.descent - fontMetrics.ascent);
        } else {
            f = 0.0f;
        }
        this.P = new StaticLayout(charSequence, textPaint, i, this.O, 1.0f, f, false);
        float f2 = i;
        float f3 = 0.0f;
        for (int i3 = 0; i3 < this.P.getLineCount(); i3++) {
            f2 = Math.min(f2, this.P.getLineLeft(i3));
            f3 = Math.max(f3, this.P.getLineRight(i3));
        }
        this.S = Math.max(0.0f, f3 - f2);
        this.T = this.P.getHeight();
        this.R = f2;
        this.Q = co.update(0, this, this.Q, this.P);
    }

    public View getAnchorView() {
        return this.v0;
    }

    public CharSequence getText() {
        CharSequence charSequence = this.K;
        if (charSequence != null) {
            return charSequence;
        }
        if (!this.M) {
            return this.L.i;
        }
        StaticLayout staticLayout = this.P;
        if (staticLayout != null) {
            return staticLayout.getText();
        }
        return null;
    }

    public TextPaint getTextPaint() {
        if (this.M) {
            return this.N;
        }
        return this.L.a;
    }

    public final void i(int i) {
        Paint paint = this.J;
        if (paint.getColor() != i) {
            paint.setColor(i);
            invalidate();
        }
    }

    public final void j(boolean z) {
        this.r = z;
        if (!this.M) {
            float f = 11.0f;
            float M = cn.M(11.0f);
            float M2 = cn.M(6.0f);
            if (this.r) {
                f = 15.0f;
            }
            this.x.set(M, M2, cn.M(f), cn.M(7.0f));
        }
    }

    public final void k(int i) {
        this.P0 = true;
        this.X0 = System.currentTimeMillis();
        this.Q0 = new Path();
        this.R0 = cn.O(0.66f) / 2.0f;
        this.S0 = new Paint(1);
        this.T0 = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, cn.M(64.0f), 0.0f, new int[]{d7c.q1(0.0f, i), d7c.q1(1.0f, i), d7c.q1(0.0f, i)}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        this.W0 = linearGradient;
        this.T0.setShader(linearGradient);
        this.U0 = new LinearGradient(0.0f, 0.0f, cn.M(64.0f), 0.0f, new int[]{d7c.q1(0.0f, i), d7c.q1(0.5f, i), d7c.q1(0.0f, i)}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
        this.V0 = new Matrix();
        this.S0.setShader(this.U0);
        this.T0.setStyle(Paint.Style.STROKE);
        this.T0.setStrokeJoin(Paint.Join.ROUND);
        this.T0.setStrokeCap(Paint.Cap.ROUND);
        this.T0.setStrokeWidth(cn.O(0.66f));
    }

    public final void l(jo0 jo0Var, mo0 mo0Var) {
        if (mo0Var == null) {
            mo0Var = new mo0(null);
            mo0Var.e = new a00((byte) 13);
            mo0Var.f(872415231, 872415231);
            mo0Var.e(452984831, 452984831);
            mo0Var.d(808661811, 805306368);
            mo0Var.n = cn.O(6.0f);
            mo0Var.r = 0.0f;
            mo0Var.f = 1.0f;
            mo0Var.h = 1.0f;
        }
        ho0 c = jo0Var.c(this, mo0Var, false);
        this.p0 = c;
        c.setCallback(this);
        this.p0.s(this.w + this.t0);
        this.p0.v((int) this.s0);
        ho0 ho0Var = this.p0;
        ho0Var.V.g = 1.0f;
        ho0Var.o();
        ho0 ho0Var2 = this.p0;
        if (!ho0Var2.U) {
            ho0Var2.U = true;
            ho0Var2.T = null;
            ho0Var2.invalidateSelf();
        }
        this.p0.setAlpha(0);
        this.N0 = false;
        invalidate();
    }

    public final void m() {
        vi9 vi9Var = new vi9(2131624021, cn.M(34.0f), cn.M(34.0f));
        vi9Var.start();
        n(vi9Var);
    }

    public final void n(Drawable drawable) {
        Drawable drawable2 = this.g0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.g0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            Drawable drawable3 = this.g0;
            if (drawable3 instanceof vi9) {
                this.d = Math.max(this.d, ((vi9) drawable3).n());
            }
            this.j0 = this.g0.getIntrinsicWidth();
            this.k0 = this.g0.getIntrinsicHeight();
            this.l0 = true;
        }
    }

    public final void o(float f, float f2, float f3, float f4) {
        this.x.set(cn.O(f), cn.O(f2), cn.O(f3), cn.O(f4));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        co.release(this, this.Q);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.c0) {
            B();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.N0 = false;
        int textMaxWidth = getTextMaxWidth();
        jp jpVar = this.L;
        jpVar.N = textMaxWidth;
        boolean z = this.M;
        CharSequence charSequence = this.K;
        if (z) {
            if (charSequence == null) {
                StaticLayout staticLayout = this.P;
                if (staticLayout != null) {
                    charSequence = staticLayout.getText();
                } else {
                    return;
                }
            }
            StaticLayout staticLayout2 = this.P;
            if (staticLayout2 == null || staticLayout2.getWidth() != textMaxWidth) {
                g(textMaxWidth, charSequence);
            }
        } else if (charSequence != null) {
            jpVar.t(charSequence, false, true);
        }
        this.K = null;
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ss5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(float f, float f2) {
        if (Math.abs(this.b - f) >= 1.0f || Math.abs(this.c - cn.M(f2)) >= 1.0f) {
            this.N0 = false;
            invalidate();
        }
        this.b = f;
        this.c = cn.M(f2);
    }

    public void q(float f, float f2) {
        if (Math.abs(this.b - f) >= 1.0f || Math.abs(this.c - f2) >= 1.0f) {
            this.N0 = false;
            invalidate();
        }
        this.b = f;
        this.c = f2;
    }

    public final void r(boolean z) {
        this.M = z;
        float f = 15.0f;
        RectF rectF = this.x;
        if (z) {
            rectF.set(cn.M(15.0f), cn.M(8.0f), cn.M(15.0f), cn.M(8.0f));
            this.y = cn.M(6.0f);
            return;
        }
        float M = cn.M(11.0f);
        float M2 = cn.M(6.0f);
        if (!this.r) {
            f = 11.0f;
        }
        rectF.set(M, M2, cn.M(f), cn.M(7.0f));
        this.y = cn.M(2.0f);
    }

    public final void s(float f) {
        CornerPathEffect cornerPathEffect;
        float M = cn.M(f);
        this.w = M;
        ho0 ho0Var = this.p0;
        if (ho0Var != null) {
            ho0Var.s(M + this.t0);
        }
        CornerPathEffect cornerPathEffect2 = null;
        if (this.s) {
            cornerPathEffect = new CornerPathEffect(this.w);
        } else {
            cornerPathEffect = null;
        }
        this.J.setPathEffect(cornerPathEffect);
        Paint paint = this.f0;
        if (paint != null) {
            if (this.s) {
                cornerPathEffect2 = new CornerPathEffect(this.w);
            }
            paint.setPathEffect(cornerPathEffect2);
        }
    }

    public final void t() {
        this.s = false;
        this.J.setPathEffect(null);
    }

    public final void u(float f, float f2, int i) {
        this.m0 = f;
        this.n0 = f2;
        this.o0 = i;
        this.J.setShadowLayer(f, 0.0f, f2, i);
    }

    public final void v(CharSequence charSequence) {
        if (getMeasuredWidth() < 0) {
            this.K = charSequence;
        } else if (!this.M) {
            this.L.t(charSequence, false, true);
        } else {
            g(getTextMaxWidth(), charSequence);
        }
    }

    @Override
    public boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.L && drawable != this.e0 && drawable != this.g0 && drawable != this.p0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(String str, boolean z) {
        boolean z2;
        if (getMeasuredWidth() < 0) {
            this.K = str;
            return;
        }
        if (!uo6.a0 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.L.t(str, z2, true);
    }

    public final void x(float f) {
        this.L.w(cn.O(f));
        this.N.setTextSize(cn.O(f));
    }

    public final void y() {
        if (this.c0 && this.b0) {
            ValueAnimator valueAnimator = this.C0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.C0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.C0 = ofFloat;
            ofFloat.addUpdateListener(new lh4(this, (byte) 23));
            this.C0.addListener(new qo4(this, (byte) 13));
            this.C0.setInterpolator(k93.k);
            this.C0.setDuration(300L);
            this.C0.start();
        }
        cn.k2(getText());
        this.c0 = true;
        invalidate();
        pi piVar = this.B0;
        cn.r(piVar);
        long j = this.d;
        if (j > 0) {
            cn.h3(piVar, j);
        }
        Runnable runnable = this.u0;
        if (runnable != null) {
            cn.r(runnable);
        }
    }

    public final void z(float f, float f2, boolean z) {
        this.v0 = null;
        this.w0 = f;
        this.x0 = f2;
        B();
        if (!this.c0) {
            y();
            if (!z) {
                this.d0.a(true);
            }
        }
    }
}

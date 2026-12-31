package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
public final class jse implements d77 {
    public final float A;
    public final wu1 B;
    public final LinearGradient C;
    public final float D;
    public final ep E;
    public final w77 F;
    public final NinePatchDrawable G;
    public final xr1 H;
    public final ln I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final wue O;
    public final PointF P;
    public final RectF Q;
    public final RectF R;
    private Path S;
    public float[] T;
    public final float U;
    public float a;
    public final Paint b;
    public final boolean c;
    public final ValueAnimator d;
    public final float e;
    public final float f;
    public final float g;
    public final int h;
    public final int i;
    public final float j;
    public final z77 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final hc2 s;
    public final rb9 t;
    public final e77 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public jse(hc2 hc2Var, wu1 wu1Var, rb9 rb9Var, e77 e77Var, wue wueVar) {
        boolean z;
        boolean z2;
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        boolean z3;
        c77 U1;
        Object[] spans;
        boolean z4;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new ep((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = wueVar;
        if (hc2Var.getMessageObject().C2 != null && hc2Var.getMessageObject().C2.size() <= 1 && !hc2Var.getMessageObject().C2.isEmpty() && ((w77) hc2Var.getMessageObject().C2.get(0)).e.getLineCount() <= 10) {
            this.s = hc2Var;
            this.t = rb9Var;
            this.u = e77Var;
            this.B = wu1Var;
            xr1 xr1Var = wu1Var.e0;
            this.H = xr1Var;
            if (xr1Var != null && xr1Var.getEditField() != null && xr1Var.getEditField().getLayout() != null) {
                xr1Var.getRecordCircle();
                paint.setFilterBitmap(true);
                this.k = hc2Var.getMessageObject();
                if (!hc2Var.getTransitionParams().w0) {
                    hc2Var.draw(new Canvas());
                }
                hc2Var.setEnterTransitionInProgress(true);
                Editable editText = xr1Var.getEditText();
                CharSequence charSequence = hc2Var.getMessageObject().v;
                this.n = false;
                if (xr1Var.G6 != 0 && SystemClock.uptimeMillis() - xr1Var.G6 < 1500) {
                    z = true;
                } else {
                    z = false;
                }
                this.o = z;
                xr1Var.getEditField().getLayout().getHeight();
                TextPaint textPaint = ave.i2;
                Typeface typeface = pm.a;
                if (hc2Var.getMessageObject().P1 != 0) {
                    if (hc2Var.getMessageObject().P1 == hc2Var.getMessageObject().Q1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    switch (Math.max(hc2Var.getMessageObject().P1, hc2Var.getMessageObject().Q1)) {
                        case 0:
                        case 1:
                        case 2:
                            if (z4) {
                                textPaint = ave.s2[0];
                                break;
                            } else {
                                textPaint = ave.s2[2];
                                break;
                            }
                        case 3:
                            if (z4) {
                                textPaint = ave.s2[1];
                                break;
                            } else {
                                textPaint = ave.s2[3];
                                break;
                            }
                        case 4:
                            if (z4) {
                                textPaint = ave.s2[2];
                                break;
                            } else {
                                textPaint = ave.s2[4];
                                break;
                            }
                        case 5:
                            if (z4) {
                                textPaint = ave.s2[3];
                                break;
                            } else {
                                textPaint = ave.s2[5];
                                break;
                            }
                        case 6:
                            if (z4) {
                                textPaint = ave.s2[4];
                                break;
                            } else {
                                textPaint = ave.s2[5];
                                break;
                            }
                        default:
                            textPaint = ave.s2[5];
                            break;
                    }
                    if (textPaint != null) {
                        textPaint.getTextSize();
                    }
                }
                if ((charSequence instanceof Spannable) && (spans = ((Spannable) charSequence).getSpans(0, charSequence.length(), Object.class)) != null && spans.length > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (editText.length() == charSequence.length() && !z2) {
                    i = 0;
                } else {
                    this.n = true;
                    int[] iArr = new int[1];
                    CharSequence O3 = pm.O3(editText, iArr);
                    if (iArr[0] > 0) {
                        i = xr1Var.getEditField().getLayout().getLineTop(xr1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                        xr1Var.getEditField().getLayout().getLineBottom(xr1Var.getEditField().getLayout().getLineForOffset(O3.length() + iArr[0]));
                    } else {
                        i = 0;
                    }
                    pn.cloneSpans(charSequence);
                    charSequence = wx3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
                }
                float textSize = xr1Var.getEditField().getTextSize() / textPaint.getTextSize();
                this.D = textSize;
                int lineCount = xr1Var.getEditField().getLayout().getLineCount();
                int width = (int) (xr1Var.getEditField().getLayout().getWidth() / textSize);
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
                    this.q = staticLayout;
                } else {
                    StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.q = staticLayout2;
                    staticLayout = staticLayout2;
                }
                this.I = pn.update(2, (View) null, this.I, staticLayout);
                xrf.b(xr1Var.getEditField(), wu1Var.q1, pointF);
                float f = pointF.y;
                this.z = pointF.x;
                this.A = ((pm.M(10.0f) + f) - xr1Var.getEditField().getScrollY()) + i;
                this.l = 0.0f;
                float f2 = Float.MAX_VALUE;
                for (int i4 = 0; i4 < this.q.getLineCount(); i4++) {
                    float lineLeft = this.q.getLineLeft(i4);
                    if (lineLeft < f2) {
                        f2 = lineLeft;
                    }
                }
                if (f2 != Float.MAX_VALUE) {
                    this.l = f2;
                }
                this.q.getHeight();
                float M = pm.M(4.0f) + f;
                this.j = M;
                if (this.H.h1()) {
                    this.j = M - pm.M(12.0f);
                }
                this.y = f + xr1Var.getEditField().getMeasuredHeight();
                w77 w77Var = (w77) hc2Var.getMessageObject().C2.get(0);
                this.F = w77Var;
                StaticLayout staticLayout3 = w77Var.e;
                int i5 = ave.Qc;
                double h = en2.h(ave.u0(i5, this.O));
                int i6 = ave.Fe;
                if (Math.abs(h - en2.h(ave.u0(i6, this.O))) > 0.20000000298023224d) {
                    this.n = true;
                    this.p = true;
                }
                this.M = ave.u0(i6, this.O);
                this.N = ave.u0(i5, this.O);
                if (staticLayout3.getLineCount() == this.q.getLineCount()) {
                    lineCount = staticLayout3.getLineCount();
                    int i7 = 0;
                    int i8 = 0;
                    i2 = 0;
                    while (true) {
                        if (i7 < lineCount) {
                            StaticLayout staticLayout4 = this.q;
                            int i9 = i8;
                            if (staticLayout4.getLineRight(i7) == staticLayout4.getWidth() && staticLayout4.getLineLeft(i7) != 0.0f) {
                                i2++;
                                i8 = i9;
                            } else {
                                i8 = i9 + 1;
                            }
                            if (staticLayout3.getLineEnd(i7) != this.q.getLineEnd(i7)) {
                                this.n = true;
                            } else {
                                i7++;
                            }
                        }
                    }
                    i3 = i8;
                } else {
                    this.n = true;
                    i2 = 0;
                    i3 = 0;
                }
                if (!this.n && i2 > 0 && i3 > 0) {
                    SpannableString spannableString = new SpannableString(charSequence);
                    SpannableString spannableString2 = new SpannableString(charSequence);
                    float f3 = Float.MAX_VALUE;
                    for (int i10 = 0; i10 < lineCount; i10++) {
                        StaticLayout staticLayout5 = this.q;
                        if (staticLayout5.getLineRight(i10) == staticLayout5.getWidth() && staticLayout5.getLineLeft(i10) != 0.0f) {
                            spannableString.setSpan(new ny2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                            float lineLeft2 = this.q.getLineLeft(i10);
                            if (lineLeft2 < f3) {
                                f3 = lineLeft2;
                            }
                        } else {
                            spannableString2.setSpan(new ny2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0);
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        this.q = hyphenationFrequency.setAlignment(alignment).build();
                        this.r = StaticLayout.Builder.obtain(spannableString2, 0, spannableString2.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(alignment).build();
                    } else {
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                        TextPaint textPaint2 = textPaint;
                        this.q = new StaticLayout(spannableString, textPaint2, width, alignment2, 1.0f, 0.0f, false);
                        this.r = new StaticLayout(spannableString2, textPaint2, width, alignment2, 1.0f, 0.0f, false);
                    }
                }
                this.m = this.q.getWidth() - ((w77) hc2Var.getMessageObject().C2.get(0)).e.getWidth();
                if (hc2Var.getMessageObject().S1() != 0 && hc2Var.Y7 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.c = z3;
                if (z3) {
                    kpa kpaVar = ((sd2[]) wu1Var.g0.b)[0].c;
                    xrf.b(kpaVar, wu1Var.q1, this.P);
                    PointF pointF2 = this.P;
                    this.e = pointF2.x;
                    this.g = pointF2.y;
                    this.f = ((View) kpaVar.getParent()).getWidth();
                    kpa kpaVar2 = ((sd2[]) wu1Var.g0.b)[0].d;
                    xrf.b(kpaVar2, wu1Var.q1, this.P);
                    float f4 = this.P.y;
                    this.h = kpaVar.getTextColor();
                    this.i = kpaVar2.getTextColor();
                    this.j -= pm.M(46.0f);
                }
                this.U = rb9Var.getPaddingBottom() - (wu1Var.Jd - xr1Var.getRestingFieldHeight());
                this.v = new Matrix();
                Paint paint2 = new Paint(1);
                this.w = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                LinearGradient linearGradient = new LinearGradient(0.0f, pm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
                this.C = linearGradient;
                paint2.setShader(linearGradient);
                this.x = hc2Var.getMessageObject().m1;
                xr1Var.getEditField().setAlpha(0.0f);
                xr1Var.setTextTransitionIsRunning(true);
                StaticLayout staticLayout6 = hc2Var.Y7;
                if (staticLayout6 != null && staticLayout6.getText().length() > 1 && hc2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
                    this.L = hc2Var.Y7.getWidth() - hc2Var.Y7.getLineWidth(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.d = ofFloat;
                ofFloat.addUpdateListener(new vl(this, xr1Var, e77Var, (byte) 6));
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.setDuration(250L);
                ((ArrayList) e77Var.b).add(this);
                e77Var.a();
                ((ViewGroup) e77Var.d).invalidate();
                this.E.d();
                ofFloat.addListener(new re5(this, e77Var, hc2Var, xr1Var, wu1Var));
                if (oia.o() == 2 && (U1 = hc2Var.U1(true)) != null) {
                    int u0 = ave.u0(ave.De, this.O);
                    Rect rect = U1.o;
                    if (U1.F == null) {
                        Bitmap createBitmap = Bitmap.createBitmap(U1.b(50.0f), U1.b(40.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        rect.set(U1.getBounds());
                        Paint paint3 = new Paint(1);
                        paint3.setColor(-1);
                        U1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        U1.c(canvas, paint3);
                        U1.F = new NinePatchDrawable(createBitmap, c5i.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
                        U1.setBounds(rect);
                    }
                    if (U1.G != u0) {
                        U1.G = u0;
                        U1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                    }
                    this.G = U1.F;
                }
            }
        }
    }

    @Override
    public final void a(android.graphics.Canvas r63) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jse.a(android.graphics.Canvas):void");
    }

    public final int b(int i) {
        return ave.u0(i, this.O);
    }
}

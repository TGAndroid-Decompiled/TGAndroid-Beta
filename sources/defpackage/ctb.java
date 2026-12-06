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
import android.view.animation.LinearInterpolator;
public final class ctb implements k87 {
    public final float A;
    public final gw1 B;
    public final LinearGradient C;
    public final float D;
    public final io E;
    public final h97 F;
    public final NinePatchDrawable G;
    public final ts1 H;
    public final qm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final nvb O;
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
    public final k97 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final qd2 s;
    public final ce9 t;
    public final l87 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public ctb(qd2 qd2Var, gw1 gw1Var, ce9 ce9Var, l87 l87Var, nvb nvbVar) {
        boolean z;
        boolean z2;
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        boolean z3;
        j87 N1;
        Object[] spans;
        boolean z4;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new io((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = nvbVar;
        if (qd2Var.getMessageObject().B2 != null && qd2Var.getMessageObject().B2.size() <= 1 && !qd2Var.getMessageObject().B2.isEmpty() && ((h97) qd2Var.getMessageObject().B2.get(0)).e.getLineCount() <= 10) {
            this.s = qd2Var;
            this.t = ce9Var;
            this.u = l87Var;
            this.B = gw1Var;
            ts1 ts1Var = gw1Var.a0;
            this.H = ts1Var;
            if (ts1Var != null && ts1Var.getEditField() != null && ts1Var.getEditField().getLayout() != null) {
                ts1Var.getRecordCircle();
                paint.setFilterBitmap(true);
                this.k = qd2Var.getMessageObject();
                if (!qd2Var.getTransitionParams().w0) {
                    qd2Var.draw(new Canvas());
                }
                qd2Var.setEnterTransitionInProgress(true);
                Editable editText = ts1Var.getEditText();
                CharSequence charSequence = qd2Var.getMessageObject().v;
                this.n = false;
                if (ts1Var.D6 != 0 && SystemClock.uptimeMillis() - ts1Var.D6 < 1500) {
                    z = true;
                } else {
                    z = false;
                }
                this.o = z;
                ts1Var.getEditField().getLayout().getHeight();
                TextPaint textPaint = svb.o2;
                Typeface typeface = ul.a;
                if (qd2Var.getMessageObject().P1 != 0) {
                    if (qd2Var.getMessageObject().P1 == qd2Var.getMessageObject().Q1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    switch (Math.max(qd2Var.getMessageObject().P1, qd2Var.getMessageObject().Q1)) {
                        case 0:
                        case 1:
                        case 2:
                            if (z4) {
                                textPaint = svb.y2[0];
                                break;
                            } else {
                                textPaint = svb.y2[2];
                                break;
                            }
                        case 3:
                            if (z4) {
                                textPaint = svb.y2[1];
                                break;
                            } else {
                                textPaint = svb.y2[3];
                                break;
                            }
                        case 4:
                            if (z4) {
                                textPaint = svb.y2[2];
                                break;
                            } else {
                                textPaint = svb.y2[4];
                                break;
                            }
                        case 5:
                            if (z4) {
                                textPaint = svb.y2[3];
                                break;
                            } else {
                                textPaint = svb.y2[5];
                                break;
                            }
                        case 6:
                            if (z4) {
                                textPaint = svb.y2[4];
                                break;
                            } else {
                                textPaint = svb.y2[5];
                                break;
                            }
                        default:
                            textPaint = svb.y2[5];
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
                    CharSequence L3 = ul.L3(editText, iArr);
                    if (iArr[0] > 0) {
                        i = ts1Var.getEditField().getLayout().getLineTop(ts1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                        ts1Var.getEditField().getLayout().getLineBottom(ts1Var.getEditField().getLayout().getLineForOffset(L3.length() + iArr[0]));
                    } else {
                        i = 0;
                    }
                    um.cloneSpans(charSequence);
                    charSequence = yx3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
                }
                float textSize = ts1Var.getEditField().getTextSize() / textPaint.getTextSize();
                this.D = textSize;
                int lineCount = ts1Var.getEditField().getLayout().getLineCount();
                int width = (int) (ts1Var.getEditField().getLayout().getWidth() / textSize);
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
                    this.q = staticLayout;
                } else {
                    StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.q = staticLayout2;
                    staticLayout = staticLayout2;
                }
                this.I = um.update(2, (View) null, this.I, staticLayout);
                wqc.b(ts1Var.getEditField(), gw1Var.m1, pointF);
                float f = pointF.y;
                this.z = pointF.x;
                this.A = ((ul.M(10.0f) + f) - ts1Var.getEditField().getScrollY()) + i;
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
                float M = ul.M(4.0f) + f;
                this.j = M;
                if (this.H.Z0()) {
                    this.j = M - ul.M(12.0f);
                }
                this.y = f + ts1Var.getEditField().getMeasuredHeight();
                h97 h97Var = (h97) qd2Var.getMessageObject().B2.get(0);
                this.F = h97Var;
                StaticLayout staticLayout3 = h97Var.e;
                int i5 = svb.Wc;
                double h = qo2.h(svb.w0(i5, this.O));
                int i6 = svb.Le;
                if (Math.abs(h - qo2.h(svb.w0(i6, this.O))) > 0.20000000298023224d) {
                    this.n = true;
                    this.p = true;
                }
                this.M = svb.w0(i6, this.O);
                this.N = svb.w0(i5, this.O);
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
                            spannableString.setSpan(new h03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                            float lineLeft2 = this.q.getLineLeft(i10);
                            if (lineLeft2 < f3) {
                                f3 = lineLeft2;
                            }
                        } else {
                            spannableString2.setSpan(new h03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
                this.m = this.q.getWidth() - ((h97) qd2Var.getMessageObject().B2.get(0)).e.getWidth();
                if (qd2Var.getMessageObject().O1() != 0 && qd2Var.S7 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.c = z3;
                if (z3) {
                    tta ttaVar = ((bf2[]) gw1Var.c0.b)[0].c;
                    wqc.b(ttaVar, gw1Var.m1, this.P);
                    PointF pointF2 = this.P;
                    this.e = pointF2.x;
                    this.g = pointF2.y;
                    this.f = ((View) ttaVar.getParent()).getWidth();
                    tta ttaVar2 = ((bf2[]) gw1Var.c0.b)[0].d;
                    wqc.b(ttaVar2, gw1Var.m1, this.P);
                    float f4 = this.P.y;
                    this.h = ttaVar.getTextColor();
                    this.i = ttaVar2.getTextColor();
                    this.j -= ul.M(46.0f);
                }
                this.U = ce9Var.getPaddingBottom() - (gw1Var.xd - ts1Var.getRestingFieldHeight());
                this.v = new Matrix();
                Paint paint2 = new Paint(1);
                this.w = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                LinearGradient linearGradient = new LinearGradient(0.0f, ul.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
                this.C = linearGradient;
                paint2.setShader(linearGradient);
                this.x = qd2Var.getMessageObject().m1;
                ts1Var.getEditField().setAlpha(0.0f);
                ts1Var.setTextTransitionIsRunning(true);
                StaticLayout staticLayout6 = qd2Var.S7;
                if (staticLayout6 != null && staticLayout6.getText().length() > 1 && qd2Var.S7.getPrimaryHorizontal(0) != 0.0f) {
                    this.L = qd2Var.S7.getWidth() - qd2Var.S7.getLineWidth(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.d = ofFloat;
                ofFloat.addUpdateListener(new id(this, ts1Var, l87Var, (byte) 7));
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.setDuration(250L);
                l87Var.a.add(this);
                l87Var.a();
                l87Var.c.invalidate();
                this.E.d();
                ofFloat.addListener(new ue5(this, l87Var, qd2Var, ts1Var, gw1Var));
                if (fma.o() == 2 && (N1 = qd2Var.N1(true)) != null) {
                    int w0 = svb.w0(svb.Je, this.O);
                    Rect rect = N1.o;
                    if (N1.F == null) {
                        Bitmap createBitmap = Bitmap.createBitmap(N1.b(50.0f), N1.b(40.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        rect.set(N1.getBounds());
                        Paint paint3 = new Paint(1);
                        paint3.setColor(-1);
                        N1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        N1.c(canvas, paint3);
                        N1.F = new NinePatchDrawable(createBitmap, e3f.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
                        N1.setBounds(rect);
                    }
                    if (N1.G != w0) {
                        N1.G = w0;
                        N1.F.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                    }
                    this.G = N1.F;
                }
            }
        }
    }

    @Override
    public final void a(android.graphics.Canvas r63) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ctb.a(android.graphics.Canvas):void");
    }

    public final int b(int i) {
        return svb.w0(i, this.O);
    }
}

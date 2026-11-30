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
public final class hpb implements b67 {
    public final float A;
    public final cv1 B;
    public final LinearGradient C;
    public final float D;
    public final pn E;
    public final x67 F;
    public final NinePatchDrawable G;
    public final pr1 H;
    public final dm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final trb O;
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
    public final a77 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final fc2 s;
    public final ra9 t;
    public final r12 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public hpb(fc2 fc2Var, cv1 cv1Var, ra9 ra9Var, r12 r12Var, trb trbVar) {
        boolean z;
        boolean z2;
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        boolean z3;
        a67 O1;
        Object[] spans;
        boolean z4;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new pn((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = trbVar;
        if (fc2Var.getMessageObject().B2 != null && fc2Var.getMessageObject().B2.size() <= 1 && !fc2Var.getMessageObject().B2.isEmpty() && ((x67) fc2Var.getMessageObject().B2.get(0)).e.getLineCount() <= 10) {
            this.s = fc2Var;
            this.t = ra9Var;
            this.u = r12Var;
            this.B = cv1Var;
            pr1 pr1Var = cv1Var.a0;
            this.H = pr1Var;
            if (pr1Var != null && pr1Var.getEditField() != null && pr1Var.getEditField().getLayout() != null) {
                pr1Var.getRecordCircle();
                paint.setFilterBitmap(true);
                this.k = fc2Var.getMessageObject();
                if (!fc2Var.getTransitionParams().w0) {
                    fc2Var.draw(new Canvas());
                }
                fc2Var.setEnterTransitionInProgress(true);
                Editable editText = pr1Var.getEditText();
                CharSequence charSequence = fc2Var.getMessageObject().v;
                this.n = false;
                if (pr1Var.E6 != 0 && SystemClock.uptimeMillis() - pr1Var.E6 < 1500) {
                    z = true;
                } else {
                    z = false;
                }
                this.o = z;
                pr1Var.getEditField().getLayout().getHeight();
                TextPaint textPaint = xrb.o2;
                Typeface typeface = hl.a;
                if (fc2Var.getMessageObject().P1 != 0) {
                    if (fc2Var.getMessageObject().P1 == fc2Var.getMessageObject().Q1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    switch (Math.max(fc2Var.getMessageObject().P1, fc2Var.getMessageObject().Q1)) {
                        case 0:
                        case 1:
                        case 2:
                            if (z4) {
                                textPaint = xrb.y2[0];
                                break;
                            } else {
                                textPaint = xrb.y2[2];
                                break;
                            }
                        case 3:
                            if (z4) {
                                textPaint = xrb.y2[1];
                                break;
                            } else {
                                textPaint = xrb.y2[3];
                                break;
                            }
                        case 4:
                            if (z4) {
                                textPaint = xrb.y2[2];
                                break;
                            } else {
                                textPaint = xrb.y2[4];
                                break;
                            }
                        case 5:
                            if (z4) {
                                textPaint = xrb.y2[3];
                                break;
                            } else {
                                textPaint = xrb.y2[5];
                                break;
                            }
                        case 6:
                            if (z4) {
                                textPaint = xrb.y2[4];
                                break;
                            } else {
                                textPaint = xrb.y2[5];
                                break;
                            }
                        default:
                            textPaint = xrb.y2[5];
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
                    CharSequence K3 = hl.K3(editText, iArr);
                    if (iArr[0] > 0) {
                        i = pr1Var.getEditField().getLayout().getLineTop(pr1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                        pr1Var.getEditField().getLayout().getLineBottom(pr1Var.getEditField().getLayout().getLineForOffset(K3.length() + iArr[0]));
                    } else {
                        i = 0;
                    }
                    hm.cloneSpans(charSequence);
                    charSequence = bw3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
                }
                float textSize = pr1Var.getEditField().getTextSize() / textPaint.getTextSize();
                this.D = textSize;
                int lineCount = pr1Var.getEditField().getLayout().getLineCount();
                int width = (int) (pr1Var.getEditField().getLayout().getWidth() / textSize);
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
                    this.q = staticLayout;
                } else {
                    StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.q = staticLayout2;
                    staticLayout = staticLayout2;
                }
                this.I = hm.update(2, (View) null, this.I, staticLayout);
                xmc.b(pr1Var.getEditField(), cv1Var.m1, pointF);
                float f = pointF.y;
                this.z = pointF.x;
                this.A = ((hl.M(10.0f) + f) - pr1Var.getEditField().getScrollY()) + i;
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
                float M = hl.M(4.0f) + f;
                this.j = M;
                if (this.H.a1()) {
                    this.j = M - hl.M(12.0f);
                }
                this.y = f + pr1Var.getEditField().getMeasuredHeight();
                x67 x67Var = (x67) fc2Var.getMessageObject().B2.get(0);
                this.F = x67Var;
                StaticLayout staticLayout3 = x67Var.e;
                int i5 = xrb.Wc;
                double h = fn2.h(xrb.v0(i5, this.O));
                int i6 = xrb.Le;
                if (Math.abs(h - fn2.h(xrb.v0(i6, this.O))) > 0.20000000298023224d) {
                    this.n = true;
                    this.p = true;
                }
                this.M = xrb.v0(i6, this.O);
                this.N = xrb.v0(i5, this.O);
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
                            spannableString.setSpan(new qy2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                            float lineLeft2 = this.q.getLineLeft(i10);
                            if (lineLeft2 < f3) {
                                f3 = lineLeft2;
                            }
                        } else {
                            spannableString2.setSpan(new qy2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
                this.m = this.q.getWidth() - ((x67) fc2Var.getMessageObject().B2.get(0)).e.getWidth();
                if (fc2Var.getMessageObject().N1() != 0 && fc2Var.Q7 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.c = z3;
                if (z3) {
                    xpa xpaVar = ((pd2[]) cv1Var.c0.b)[0].c;
                    xmc.b(xpaVar, cv1Var.m1, this.P);
                    PointF pointF2 = this.P;
                    this.e = pointF2.x;
                    this.g = pointF2.y;
                    this.f = ((View) xpaVar.getParent()).getWidth();
                    xpa xpaVar2 = ((pd2[]) cv1Var.c0.b)[0].d;
                    xmc.b(xpaVar2, cv1Var.m1, this.P);
                    float f4 = this.P.y;
                    this.h = xpaVar.getTextColor();
                    this.i = xpaVar2.getTextColor();
                    this.j -= hl.M(46.0f);
                }
                this.U = ra9Var.getPaddingBottom() - (cv1Var.sd - pr1Var.getRestingFieldHeight());
                this.v = new Matrix();
                Paint paint2 = new Paint(1);
                this.w = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                LinearGradient linearGradient = new LinearGradient(0.0f, hl.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
                this.C = linearGradient;
                paint2.setShader(linearGradient);
                this.x = fc2Var.getMessageObject().m1;
                pr1Var.getEditField().setAlpha(0.0f);
                pr1Var.setTextTransitionIsRunning(true);
                StaticLayout staticLayout6 = fc2Var.Q7;
                if (staticLayout6 != null && staticLayout6.getText().length() > 1 && fc2Var.Q7.getPrimaryHorizontal(0) != 0.0f) {
                    this.L = fc2Var.Q7.getWidth() - fc2Var.Q7.getLineWidth(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.d = ofFloat;
                ofFloat.addUpdateListener(new nk(this, pr1Var, r12Var, (byte) 6));
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.setDuration(250L);
                ((ArrayList) r12Var.c).add(this);
                r12Var.a();
                ((ViewGroup) r12Var.d).invalidate();
                this.E.d();
                ofFloat.addListener(new nc5(this, r12Var, fc2Var, pr1Var, cv1Var));
                if (qia.o() == 2 && (O1 = fc2Var.O1(true)) != null) {
                    int v0 = xrb.v0(xrb.Je, this.O);
                    Rect rect = O1.o;
                    if (O1.F == null) {
                        Bitmap createBitmap = Bitmap.createBitmap(O1.b(50.0f), O1.b(40.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        rect.set(O1.getBounds());
                        Paint paint3 = new Paint(1);
                        paint3.setColor(-1);
                        O1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        O1.c(canvas, paint3);
                        O1.F = new NinePatchDrawable(createBitmap, eze.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
                        O1.setBounds(rect);
                    }
                    if (O1.G != v0) {
                        O1.G = v0;
                        O1.F.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                    }
                    this.G = O1.F;
                }
            }
        }
    }

    @Override
    public final void a(android.graphics.Canvas r63) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hpb.a(android.graphics.Canvas):void");
    }

    public final int b(int i) {
        return xrb.v0(i, this.O);
    }
}

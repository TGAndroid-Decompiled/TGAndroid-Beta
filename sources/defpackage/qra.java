package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Dictation.DictationAsr;
public final class qra extends FrameLayout {
    public final yk4 E;
    public final String F;
    public final String G;
    public String H;
    public final RectF I;
    public final RectF J;
    private final Path K;
    public final mn L;
    public final mn M;
    public final mn N;
    public final mn O;
    private final Path P;
    public final PathMeasure Q;
    private final Path R;
    public final Paint S;
    public long T;
    public final v51 U;
    public float V;
    public long W;
    public final String a;
    public boolean a0;
    public String b;
    public boolean b0;
    public Drawable c;
    public boolean c0;
    public final boolean d;
    public boolean d0;
    public String e;
    public boolean e0;
    public boolean f;
    public float f0;
    public final String[] g0;
    public final un3 h;
    public final View h0;
    public naa i0;
    public final vh2 n;
    public final TextPaint r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public qra(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        un3 un3Var;
        String[] strArr;
        int i;
        float f;
        float f2;
        Paint paint = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        Paint paint2 = new Paint(1);
        this.s = paint2;
        this.w = new Paint(1);
        TextPaint textPaint2 = new TextPaint(1);
        this.x = textPaint2;
        this.y = new TextPaint(1);
        yk4 yk4Var = new yk4(this);
        this.E = yk4Var;
        r53 r53Var = r53.h;
        mn mnVar = new mn(this, 0L, 320L, r53Var);
        String M0 = nd6.M0(2131744951, null);
        this.F = M0;
        this.G = nd6.M0(2131744897, null);
        this.H = M0;
        this.I = new RectF();
        this.J = new RectF();
        this.K = new Path();
        mn mnVar2 = new mn(this, 0L, 300L, r53Var);
        this.L = mnVar2;
        mn mnVar3 = new mn(this, 0L, 420L, r53Var);
        this.M = mnVar3;
        mn mnVar4 = new mn(this, 0L, 420L, r53Var);
        this.N = mnVar4;
        this.O = new mn(this, 0L, 380L, r53Var);
        this.P = new Path();
        this.Q = new PathMeasure();
        this.R = new Path();
        this.S = new Paint(1);
        this.U = new v51(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.d = z;
        this.f = z2;
        if (str != null) {
            un3Var = DictationAsr.N(str);
        } else {
            un3Var = null;
        }
        this.h = un3Var;
        if (un3Var != null) {
            strArr = un3Var.d(str);
        } else {
            strArr = new String[0];
        }
        this.g0 = strArr;
        if (strArr.length > 1) {
            View view = new View(context);
            this.h0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = io3.R(DictationAsr.i0(un3Var, str));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hm.N(1.66f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(hm.L(16.0f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(hm.N(2.0f));
        textPaint2.setTextSize(hm.L(14.0f));
        yk4Var.w(hm.L(14.0f));
        yk4Var.m(0.3f, 400L, 6.0f, r53Var);
        yk4Var.B = 0.2f;
        yk4Var.K = true;
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        yk4Var.b = i;
        textPaint2.setTypeface(hm.o());
        vh2 vh2Var = new vh2(26, null, context);
        this.n = vh2Var;
        vh2Var.setDrawUnchecked(false);
        vh2Var.b(-1, -1, brb.Fi);
        vh2Var.setDrawBackgroundAsArc(-1);
        addView(vh2Var, dve.d(26, 26.0f, (nd6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        vh2Var.setImportantForAccessibility(2);
        View view2 = this.h0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        e();
        mnVar2.e(true, this.f0);
        float f3 = 1.0f;
        if (this.a0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        mnVar.e(true, f);
        if (c()) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        mnVar3.e(true, f2);
        if (!this.b0 && !d() && c()) {
            f3 = 0.0f;
        }
        mnVar4.e(true, f3);
    }

    public final float a() {
        int i;
        TextPaint textPaint = this.r;
        textPaint.setTextSize(hm.L(16.0f));
        this.y.setTextSize(hm.L(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.F;
            TextPaint textPaint2 = this.x;
            float max = Math.max(textPaint2.measureText(str), textPaint2.measureText(this.G)) + hm.L(28.0f);
            int width = getWidth() - hm.L(21.0f);
            if (this.h0 != null) {
                i = hm.L(18.0f);
            } else {
                i = 0;
            }
            float L = (((width - i) - hm.L(21.0f)) - max) - hm.L(17.0f);
            if (measureText > L && L > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, L / measureText) * hm.L(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        if (this.b0) {
            return;
        }
        if (!this.a0) {
            DictationAsr.t(this.h);
        } else if (this.c0) {
            this.d0 = true;
            un3 g0 = DictationAsr.g0(this.a);
            if (g0 != null && DictationAsr.z(g0)) {
                DictationAsr.u(g0, true);
            }
        }
        e();
    }

    public final boolean c() {
        if (this.a0 && !this.c0 && !this.b0 && !d()) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        if (this.T != 0 && SystemClock.uptimeMillis() - this.T < 1800) {
            return true;
        }
        return false;
    }

    public final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qra.e():void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float L;
        float f;
        float f2;
        float L2;
        float f3;
        float L3;
        float width;
        boolean z;
        boolean z2;
        boolean z3;
        float f4;
        float L4;
        float width2;
        int i;
        float L5;
        boolean z4 = nd6.a0;
        int w0 = brb.w0(null, brb.Fi, false);
        if (this.h == null) {
            f = 25.0f;
            L = hm.L(25.0f);
        } else {
            L = hm.L(32.0f);
            f = 21.5f;
        }
        float L6 = hm.L(f);
        int i2 = brb.G6;
        int w02 = brb.w0(null, i2, false);
        TextPaint textPaint = this.r;
        textPaint.setColor(w02);
        int w03 = brb.w0(null, brb.z6, false);
        TextPaint textPaint2 = this.y;
        textPaint2.setColor(w03);
        float a = a();
        float textSize = ((textPaint.getTextSize() * hm.L(5.5f)) / hm.L(16.0f)) + L6;
        String str = this.b;
        if (z4) {
            f2 = 5.5f;
            L2 = (getWidth() - hm.L(21.0f)) - a;
        } else {
            f2 = 5.5f;
            L2 = hm.L(21.0f);
        }
        canvas.drawText(str, L2, textSize, textPaint);
        if (this.h0 != null) {
            Drawable drawable = this.c;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(2131230872).mutate();
                this.c = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(brb.w0(null, i2, false), PorterDuff.Mode.MULTIPLY));
            if (z4) {
                L5 = ((getWidth() - hm.L(21.0f)) - a) - hm.L(11.0f);
            } else {
                L5 = hm.L(21.0f) + a + hm.L(11.0f);
            }
            int L7 = hm.L(16.0f);
            float f5 = L7 / 2.0f;
            float f6 = L5 - f5;
            float f7 = L6 - f5;
            this.c.setBounds(Math.round(f6), Math.round(f7), Math.round(f6) + L7, Math.round(f7) + L7);
            this.c.draw(canvas);
        }
        if (c()) {
            f3 = 130.0f;
        } else {
            f3 = 64.0f;
        }
        float L8 = hm.L(f3);
        int color = textPaint2.getColor();
        yk4 yk4Var = this.E;
        yk4Var.u(color);
        if (z4) {
            L3 = L8;
        } else {
            L3 = hm.L(21.0f);
        }
        float L9 = hm.L(43.0f) - hm.L(12.0f);
        if (z4) {
            width = getWidth() - hm.L(21.0f);
        } else {
            width = getWidth() - L8;
        }
        yk4Var.o(L3, L9, width, hm.L(12.0f) + hm.L(43.0f));
        yk4Var.draw(canvas);
        float d = this.M.d(!c());
        if (!this.b0 && !d() && c()) {
            z = false;
        } else {
            z = true;
        }
        float d2 = this.N.d(z);
        float e = this.L.e(false, this.f0);
        if (this.T != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        float d3 = this.O.d(z2);
        this.n.setAlpha(d);
        if (d < 1.0f) {
            String str2 = this.H;
            TextPaint textPaint3 = this.x;
            float measureText = textPaint3.measureText(str2);
            float L10 = hm.L(30.0f);
            float R1 = hm.R1(hm.L(28.0f) + measureText, L10, d2);
            if (z4) {
                width2 = hm.L(17.0f) + R1;
            } else {
                width2 = getWidth() - hm.L(17.0f);
            }
            float f8 = L10 / 2.0f;
            RectF rectF = this.J;
            rectF.set(width2 - R1, L - f8, width2, L + f8);
            float f9 = 1.0f - (d * d);
            float a2 = this.U.a(0.08f) * (1.0f - d);
            canvas.save();
            canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
            int p1 = brb.p1(f9, w0);
            Paint paint = this.w;
            paint.setColor(p1);
            canvas.drawRoundRect(rectF, f8, f8, paint);
            int w04 = brb.w0(null, brb.Ji, false);
            canvas.save();
            this.K.rewind();
            this.K.addRoundRect(rectF, f8, f8, Path.Direction.CW);
            canvas.clipPath(this.K);
            float L11 = hm.L(16.0f);
            if (d2 < 1.0f) {
                textPaint3.setColor(brb.p1((1.0f - d2) * f9, w04));
                canvas.save();
                canvas.translate(0.0f, (-d2) * L11);
                z3 = z4;
                canvas.scale(1.0f, 1.0f - (0.4f * d2), rectF.centerX(), rectF.centerY());
                canvas.drawText(this.H, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + hm.L(5.0f), textPaint3);
                canvas.restore();
            } else {
                z3 = z4;
            }
            int i3 = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
            if (i3 > 0) {
                long uptimeMillis = SystemClock.uptimeMillis();
                i = i3;
                long j = this.W;
                if (j != 0) {
                    this.V = ((((float) (uptimeMillis - j)) * 0.36f) + this.V) % 360.0f;
                }
                this.W = uptimeMillis;
                float L12 = hm.L(8.0f);
                float A = te4.A(1.0f, d2, L11, rectF.centerY());
                float centerX = rectF.centerX() - L12;
                float f10 = A - L12;
                float centerX2 = rectF.centerX() + L12;
                float f11 = A + L12;
                RectF rectF2 = this.I;
                rectF2.set(centerX, f10, centerX2, f11);
                if (d3 < 1.0f) {
                    canvas.save();
                    float f12 = 1.0f - (d3 * 0.5f);
                    canvas.scale(f12, f12, rectF2.centerX(), rectF2.centerY());
                    int p12 = brb.p1((1.0f - d3) * d2 * f9, w04);
                    Paint paint2 = this.s;
                    paint2.setColor(p12);
                    canvas.drawArc(rectF2, this.V - 90.0f, Math.max(0.1f, Math.min(0.9f, e)) * 360.0f, false, paint2);
                    canvas.restore();
                }
                if (d3 > 0.0f) {
                    float centerX3 = rectF.centerX();
                    float centerY = rectF.centerY();
                    this.P.rewind();
                    this.P.moveTo(centerX3 - hm.L(f2), hm.L(0.5f) + centerY);
                    this.P.lineTo(centerX3 - hm.L(1.75f), hm.L(4.25f) + centerY);
                    this.P.lineTo(centerX3 + hm.L(5.75f), centerY - hm.L(3.75f));
                    Path path = this.P;
                    PathMeasure pathMeasure = this.Q;
                    pathMeasure.setPath(path, false);
                    this.R.rewind();
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * d3, this.R, true);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint3 = this.S;
                    paint3.setStyle(style);
                    paint3.setStrokeWidth(hm.N(2.33f));
                    paint3.setStrokeCap(Paint.Cap.ROUND);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint3.setColor(brb.p1(f9, w04));
                    canvas.drawPath(this.R, paint3);
                }
            } else {
                i = i3;
            }
            canvas.restore();
            canvas.restore();
            f4 = 0.0f;
            if (i > 0 || d > 0.0f || d3 > 0.0f) {
                invalidate();
            }
        } else {
            z3 = z4;
            f4 = 0.0f;
            this.W = 0L;
        }
        if (this.f) {
            if (z3) {
                L4 = f4;
            } else {
                L4 = hm.L(21.0f);
            }
            float height = getHeight() - 1;
            int width3 = getWidth();
            if (z3) {
                width3 -= hm.L(21.0f);
            }
            canvas.drawLine(L4, height, width3, getHeight() - 1, brb.j0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.b);
        if (this.e != null && !this.a0) {
            sb.append(", ");
            sb.append(this.e);
        }
        boolean z = false;
        if (this.b0) {
            sb.append(", ");
            sb.append(nd6.a0(null, null, 2131744964, Integer.valueOf(Math.round(this.f0 * 100.0f))));
        } else if (!this.a0) {
            sb.append(", ");
            sb.append(nd6.M0(2131744963, null));
        } else if (this.c0) {
            sb.append(", ");
            sb.append(nd6.M0(2131744962, null));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.a0) {
            charSequence = "android.widget.CheckBox";
        } else {
            charSequence = "android.widget.Button";
        }
        accessibilityNodeInfo.setClassName(charSequence);
        accessibilityNodeInfo.setCheckable(this.a0);
        if (this.a0 && this.e0) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        if (!this.a0 && !this.b0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, this.F));
        }
        if (this.c0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296268, this.G));
        }
        if (this.h0 != null && this.i0 != null) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296269, nd6.M0(2131744961, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int L;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.h0;
        if (view != null) {
            int a = (int) (a() + hm.L(18.0f));
            int L2 = hm.L(34.0f);
            if (this.h == null) {
                f = 25.0f;
            } else {
                f = 21.5f;
            }
            int round = Math.round(hm.L(f) - (L2 / 2.0f));
            if (nd6.a0) {
                L = ow6.x(21.0f, getWidth(), a);
            } else {
                L = hm.L(21.0f);
            }
            view.layout(L - hm.L(6.0f), round, hm.L(6.0f) + L + a, L2 + round);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.h == null) {
            f = 50.0f;
        } else {
            f = 64.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(f) + (this.f ? 1 : 0), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qra.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        naa naaVar;
        if (i == 2131296268 && this.c0) {
            b();
            return true;
        } else if (i == 2131296269 && this.h0 != null && (naaVar = this.i0) != null) {
            naaVar.run();
            return true;
        } else {
            return super.performAccessibilityAction(i, bundle);
        }
    }
}

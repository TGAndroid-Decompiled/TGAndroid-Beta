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
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.a;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class uta extends FrameLayout {
    public final sl4 E;
    public final String F;
    public final String G;
    public String H;
    public final RectF I;
    public final RectF J;
    private final Path K;
    public final lm L;
    public final lm M;
    public final lm N;
    public final lm O;
    private final Path P;
    public final PathMeasure Q;
    private final Path R;
    public final Paint S;
    public long T;
    public final h51 U;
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
    public final sn3 h;
    public final View h0;
    public vba i0;
    public final qh2 n;
    public final TextPaint r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public uta(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        sn3 sn3Var;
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
        sl4 sl4Var = new sl4(this);
        this.E = sl4Var;
        q53 q53Var = q53.h;
        lm lmVar = new lm(this, 0L, 320L, q53Var);
        String M0 = ue6.M0(2131744973, null);
        this.F = M0;
        this.G = ue6.M0(2131744919, null);
        this.H = M0;
        this.I = new RectF();
        this.J = new RectF();
        this.K = new Path();
        lm lmVar2 = new lm(this, 0L, 300L, q53Var);
        this.L = lmVar2;
        lm lmVar3 = new lm(this, 0L, 420L, q53Var);
        this.M = lmVar3;
        lm lmVar4 = new lm(this, 0L, 420L, q53Var);
        this.N = lmVar4;
        this.O = new lm(this, 0L, 380L, q53Var);
        this.P = new Path();
        this.Q = new PathMeasure();
        this.R = new Path();
        this.S = new Paint(1);
        this.U = new h51(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.d = z;
        this.f = z2;
        if (str != null) {
            sn3Var = DictationAsr.N(str);
        } else {
            sn3Var = null;
        }
        this.h = sn3Var;
        if (sn3Var != null) {
            strArr = sn3Var.d(str);
        } else {
            strArr = new String[0];
        }
        this.g0 = strArr;
        if (strArr.length > 1) {
            View view = new View(context);
            this.h0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = ho3.R(DictationAsr.j0(sn3Var, str));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.O(1.66f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(gl.M(16.0f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(gl.O(2.0f));
        textPaint2.setTextSize(gl.M(14.0f));
        sl4Var.w(gl.M(14.0f));
        sl4Var.m(0.3f, 400L, 6.0f, q53Var);
        sl4Var.B = 0.2f;
        sl4Var.K = true;
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        sl4Var.b = i;
        textPaint2.setTypeface(gl.o());
        qh2 qh2Var = new qh2(26, null, context);
        this.n = qh2Var;
        qh2Var.setDrawUnchecked(false);
        qh2Var.b(-1, -1, etb.Fi);
        qh2Var.setDrawBackgroundAsArc(-1);
        addView(qh2Var, vxe.d(26, 26.0f, (ue6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        qh2Var.setImportantForAccessibility(2);
        View view2 = this.h0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        e();
        lmVar2.e(true, this.f0);
        float f3 = 1.0f;
        if (this.a0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        lmVar.e(true, f);
        if (c()) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        lmVar3.e(true, f2);
        if (!this.b0 && !d() && c()) {
            f3 = 0.0f;
        }
        lmVar4.e(true, f3);
    }

    public final float a() {
        int i;
        TextPaint textPaint = this.r;
        textPaint.setTextSize(gl.M(16.0f));
        this.y.setTextSize(gl.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.F;
            TextPaint textPaint2 = this.x;
            float max = Math.max(textPaint2.measureText(str), textPaint2.measureText(this.G)) + gl.M(28.0f);
            int width = getWidth() - gl.M(21.0f);
            if (this.h0 != null) {
                i = gl.M(18.0f);
            } else {
                i = 0;
            }
            float M = (((width - i) - gl.M(21.0f)) - max) - gl.M(17.0f);
            if (measureText > M && M > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, M / measureText) * gl.M(16.0f));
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
            sn3 h0 = DictationAsr.h0(this.a);
            if (h0 != null && DictationAsr.z(h0)) {
                DictationAsr.u(h0, true);
                Context context = a.b;
                if (context == null) {
                    ExecutorService executorService = DictationLid.a;
                } else {
                    DictationLid.a(context, true, true);
                }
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uta.e():void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        float f;
        float f2;
        float M2;
        float f3;
        float M3;
        float width;
        boolean z;
        boolean z2;
        boolean z3;
        float f4;
        float M4;
        float width2;
        int i;
        float M5;
        boolean z4 = ue6.a0;
        int w0 = etb.w0(null, etb.Fi, false);
        if (this.h == null) {
            f = 25.0f;
            M = gl.M(25.0f);
        } else {
            M = gl.M(32.0f);
            f = 21.5f;
        }
        float M6 = gl.M(f);
        int i2 = etb.G6;
        int w02 = etb.w0(null, i2, false);
        TextPaint textPaint = this.r;
        textPaint.setColor(w02);
        int w03 = etb.w0(null, etb.z6, false);
        TextPaint textPaint2 = this.y;
        textPaint2.setColor(w03);
        float a = a();
        float textSize = ((textPaint.getTextSize() * gl.M(5.5f)) / gl.M(16.0f)) + M6;
        String str = this.b;
        if (z4) {
            f2 = 5.5f;
            M2 = (getWidth() - gl.M(21.0f)) - a;
        } else {
            f2 = 5.5f;
            M2 = gl.M(21.0f);
        }
        canvas.drawText(str, M2, textSize, textPaint);
        if (this.h0 != null) {
            Drawable drawable = this.c;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(2131230874).mutate();
                this.c = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(etb.w0(null, i2, false), PorterDuff.Mode.MULTIPLY));
            if (z4) {
                M5 = ((getWidth() - gl.M(21.0f)) - a) - gl.M(11.0f);
            } else {
                M5 = gl.M(21.0f) + a + gl.M(11.0f);
            }
            int M7 = gl.M(16.0f);
            float f5 = M7 / 2.0f;
            float f6 = M5 - f5;
            float f7 = M6 - f5;
            this.c.setBounds(Math.round(f6), Math.round(f7), Math.round(f6) + M7, Math.round(f7) + M7);
            this.c.draw(canvas);
        }
        if (c()) {
            f3 = 130.0f;
        } else {
            f3 = 64.0f;
        }
        float M8 = gl.M(f3);
        int color = textPaint2.getColor();
        sl4 sl4Var = this.E;
        sl4Var.u(color);
        if (z4) {
            M3 = M8;
        } else {
            M3 = gl.M(21.0f);
        }
        float M9 = gl.M(43.0f) - gl.M(12.0f);
        if (z4) {
            width = getWidth() - gl.M(21.0f);
        } else {
            width = getWidth() - M8;
        }
        sl4Var.o(M3, M9, width, gl.M(12.0f) + gl.M(43.0f));
        sl4Var.draw(canvas);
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
            float M10 = gl.M(30.0f);
            float S1 = gl.S1(gl.M(28.0f) + measureText, M10, d2);
            if (z4) {
                width2 = gl.M(17.0f) + S1;
            } else {
                width2 = getWidth() - gl.M(17.0f);
            }
            float f8 = M10 / 2.0f;
            RectF rectF = this.J;
            rectF.set(width2 - S1, M - f8, width2, M + f8);
            float f9 = 1.0f - (d * d);
            float a2 = this.U.a(0.08f) * (1.0f - d);
            canvas.save();
            canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
            int p1 = etb.p1(f9, w0);
            Paint paint = this.w;
            paint.setColor(p1);
            canvas.drawRoundRect(rectF, f8, f8, paint);
            int w04 = etb.w0(null, etb.Ji, false);
            canvas.save();
            this.K.rewind();
            this.K.addRoundRect(rectF, f8, f8, Path.Direction.CW);
            canvas.clipPath(this.K);
            float M11 = gl.M(16.0f);
            if (d2 < 1.0f) {
                textPaint3.setColor(etb.p1((1.0f - d2) * f9, w04));
                canvas.save();
                canvas.translate(0.0f, (-d2) * M11);
                z3 = z4;
                canvas.scale(1.0f, 1.0f - (0.4f * d2), rectF.centerX(), rectF.centerY());
                canvas.drawText(this.H, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + gl.M(5.0f), textPaint3);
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
                float M12 = gl.M(8.0f);
                float A = nf4.A(1.0f, d2, M11, rectF.centerY());
                float centerX = rectF.centerX() - M12;
                float f10 = A - M12;
                float centerX2 = rectF.centerX() + M12;
                float f11 = A + M12;
                RectF rectF2 = this.I;
                rectF2.set(centerX, f10, centerX2, f11);
                if (d3 < 1.0f) {
                    canvas.save();
                    float f12 = 1.0f - (d3 * 0.5f);
                    canvas.scale(f12, f12, rectF2.centerX(), rectF2.centerY());
                    int p12 = etb.p1((1.0f - d3) * d2 * f9, w04);
                    Paint paint2 = this.s;
                    paint2.setColor(p12);
                    canvas.drawArc(rectF2, this.V - 90.0f, Math.max(0.1f, Math.min(0.9f, e)) * 360.0f, false, paint2);
                    canvas.restore();
                }
                if (d3 > 0.0f) {
                    float centerX3 = rectF.centerX();
                    float centerY = rectF.centerY();
                    this.P.rewind();
                    this.P.moveTo(centerX3 - gl.M(f2), gl.M(0.5f) + centerY);
                    this.P.lineTo(centerX3 - gl.M(1.75f), gl.M(4.25f) + centerY);
                    this.P.lineTo(centerX3 + gl.M(5.75f), centerY - gl.M(3.75f));
                    Path path = this.P;
                    PathMeasure pathMeasure = this.Q;
                    pathMeasure.setPath(path, false);
                    this.R.rewind();
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * d3, this.R, true);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint3 = this.S;
                    paint3.setStyle(style);
                    paint3.setStrokeWidth(gl.O(2.33f));
                    paint3.setStrokeCap(Paint.Cap.ROUND);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint3.setColor(etb.p1(f9, w04));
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
                M4 = f4;
            } else {
                M4 = gl.M(21.0f);
            }
            float height = getHeight() - 1;
            int width3 = getWidth();
            if (z3) {
                width3 -= gl.M(21.0f);
            }
            canvas.drawLine(M4, height, width3, getHeight() - 1, etb.j0);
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
            sb.append(ue6.a0(null, null, 2131744986, Integer.valueOf(Math.round(this.f0 * 100.0f))));
        } else if (!this.a0) {
            sb.append(", ");
            sb.append(ue6.M0(2131744985, null));
        } else if (this.c0) {
            sb.append(", ");
            sb.append(ue6.M0(2131744984, null));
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
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296269, ue6.M0(2131744983, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.h0;
        if (view != null) {
            int a = (int) (a() + gl.M(18.0f));
            int M2 = gl.M(34.0f);
            if (this.h == null) {
                f = 25.0f;
            } else {
                f = 21.5f;
            }
            int round = Math.round(gl.M(f) - (M2 / 2.0f));
            if (ue6.a0) {
                M = rw6.y(21.0f, getWidth(), a);
            } else {
                M = gl.M(21.0f);
            }
            view.layout(M - gl.M(6.0f), round, gl.M(6.0f) + M + a, M2 + round);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(f) + (this.f ? 1 : 0), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uta.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        vba vbaVar;
        if (i == 2131296268 && this.c0) {
            b();
            return true;
        } else if (i == 2131296269 && this.h0 != null && (vbaVar = this.i0) != null) {
            vbaVar.run();
            return true;
        } else {
            return super.performAccessibilityAction(i, bundle);
        }
    }
}

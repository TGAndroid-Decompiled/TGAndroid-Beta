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
public final class iwa extends FrameLayout {
    public final ym4 E;
    public final String F;
    public final String G;
    public final String H;
    public String I;
    public final RectF J;
    public final RectF K;
    private final Path L;
    public final zm M;
    public final zm N;
    public final zm O;
    public final zm P;
    private final Path Q;
    public final PathMeasure R;
    private final Path S;
    public final Paint T;
    public long U;
    public final z51 V;
    public float W;
    public final String a;
    public long a0;
    public String b;
    public boolean b0;
    public Drawable c;
    public boolean c0;
    public final boolean d;
    public boolean d0;
    public String e;
    public boolean e0;
    public boolean f;
    public boolean f0;
    public boolean g0;
    public final so3 h;
    public boolean h0;
    public float i0;
    public final String[] j0;
    public final View k0;
    public b4a l0;
    public fwa m0;
    public final ii2 n;
    public final TextPaint r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public iwa(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        so3 so3Var;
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
        ym4 ym4Var = new ym4(this, (byte) 2);
        this.E = ym4Var;
        n63 n63Var = n63.h;
        zm zmVar = new zm(this, 0L, 320L, n63Var);
        String M0 = fg6.M0(2131744928, null);
        this.F = M0;
        this.G = fg6.M0(2131744884, null);
        this.H = fg6.M0(2131744871, null);
        this.I = M0;
        this.J = new RectF();
        this.K = new RectF();
        this.L = new Path();
        zm zmVar2 = new zm(this, 0L, 300L, n63Var);
        this.M = zmVar2;
        zm zmVar3 = new zm(this, 0L, 420L, n63Var);
        this.N = zmVar3;
        zm zmVar4 = new zm(this, 0L, 420L, n63Var);
        this.O = zmVar4;
        this.P = new zm(this, 0L, 380L, n63Var);
        this.Q = new Path();
        this.R = new PathMeasure();
        this.S = new Path();
        this.T = new Paint(1);
        this.V = new z51(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.d = z;
        this.f = z2;
        if (str != null) {
            so3Var = DictationAsr.V(str);
        } else {
            so3Var = null;
        }
        this.h = so3Var;
        if (so3Var != null) {
            strArr = so3Var.d(str);
        } else {
            strArr = new String[0];
        }
        this.j0 = strArr;
        if (strArr.length > 1) {
            View view = new View(context);
            this.k0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = ip3.R(DictationAsr.v0(so3Var, str));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ul.O(1.66f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(ul.M(16.0f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(ul.O(2.0f));
        textPaint2.setTextSize(ul.M(14.0f));
        ym4Var.w(ul.M(14.0f));
        ym4Var.m(0.3f, 400L, 6.0f, n63Var);
        ym4Var.B = 0.2f;
        ym4Var.K = true;
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ym4Var.b = i;
        textPaint2.setTypeface(ul.o());
        ii2 ii2Var = new ii2(26, null, context);
        this.n = ii2Var;
        ii2Var.setDrawUnchecked(false);
        ii2Var.b(-1, -1, svb.Di);
        ii2Var.setDrawBackgroundAsArc(-1);
        addView(ii2Var, n0f.d(26, 26.0f, (fg6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        ii2Var.setImportantForAccessibility(2);
        View view2 = this.k0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        e();
        zmVar2.e(true, this.i0);
        float f3 = 1.0f;
        if (this.b0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        zmVar.e(true, f);
        if (c()) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        zmVar3.e(true, f2);
        if (!this.d0 && !d() && (c() || !this.h0)) {
            f3 = 0.0f;
        }
        zmVar4.e(true, f3);
    }

    public final float a() {
        int i;
        TextPaint textPaint = this.r;
        textPaint.setTextSize(ul.M(16.0f));
        this.y.setTextSize(ul.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.F;
            TextPaint textPaint2 = this.x;
            float max = Math.max(Math.max(textPaint2.measureText(str), textPaint2.measureText(this.H)), textPaint2.measureText(this.G)) + ul.M(28.0f);
            int width = getWidth() - ul.M(21.0f);
            if (this.k0 != null) {
                i = ul.M(18.0f);
            } else {
                i = 0;
            }
            float M = (((width - i) - ul.M(21.0f)) - max) - ul.M(17.0f);
            if (measureText > M && M > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, M / measureText) * ul.M(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        if (this.d0) {
            return;
        }
        if (!this.b0) {
            if (this.c0) {
                String str = this.a;
                DictationAsr.R(str);
                if (DictationAsr.A()) {
                    DictationAsr.m0(str);
                } else {
                    DictationAsr.o0(str, true);
                }
            } else {
                DictationAsr.u(this.h, this.a);
            }
        } else if (this.e0) {
            this.f0 = true;
            so3 s0 = DictationAsr.s0(this.a);
            if (s0 != null && DictationAsr.B(s0)) {
                DictationAsr.v(s0, true);
                Context context = a.b;
                if (context == null) {
                    ExecutorService executorService = DictationLid.a;
                } else {
                    DictationLid.a(context, true, true);
                }
            }
        }
        fwa fwaVar = this.m0;
        if (fwaVar != null) {
            fwaVar.run();
        } else {
            e();
        }
    }

    public final boolean c() {
        if (this.b0 && !this.e0 && !this.d0 && !d()) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        if (this.U != 0 && SystemClock.uptimeMillis() - this.U < 1800) {
            return true;
        }
        return false;
    }

    public final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iwa.e():void");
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
        boolean z4 = fg6.a0;
        int x0 = svb.x0(null, svb.Di, false);
        if (this.h == null) {
            f = 25.0f;
            M = ul.M(25.0f);
        } else {
            M = ul.M(32.0f);
            f = 21.5f;
        }
        float M6 = ul.M(f);
        int i2 = svb.G6;
        int x02 = svb.x0(null, i2, false);
        TextPaint textPaint = this.r;
        textPaint.setColor(x02);
        int x03 = svb.x0(null, svb.z6, false);
        TextPaint textPaint2 = this.y;
        textPaint2.setColor(x03);
        float a = a();
        float textSize = ((textPaint.getTextSize() * ul.M(5.5f)) / ul.M(16.0f)) + M6;
        String str = this.b;
        if (z4) {
            f2 = 5.5f;
            M2 = (getWidth() - ul.M(21.0f)) - a;
        } else {
            f2 = 5.5f;
            M2 = ul.M(21.0f);
        }
        canvas.drawText(str, M2, textSize, textPaint);
        if (this.k0 != null) {
            Drawable drawable = this.c;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(2131230874).mutate();
                this.c = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(svb.x0(null, i2, false), PorterDuff.Mode.MULTIPLY));
            if (z4) {
                M5 = ((getWidth() - ul.M(21.0f)) - a) - ul.M(11.0f);
            } else {
                M5 = ul.M(21.0f) + a + ul.M(11.0f);
            }
            int M7 = ul.M(16.0f);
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
        float M8 = ul.M(f3);
        int color = textPaint2.getColor();
        ym4 ym4Var = this.E;
        ym4Var.u(color);
        if (z4) {
            M3 = M8;
        } else {
            M3 = ul.M(21.0f);
        }
        float M9 = ul.M(43.0f) - ul.M(12.0f);
        if (z4) {
            width = getWidth() - ul.M(21.0f);
        } else {
            width = getWidth() - M8;
        }
        ym4Var.o(M3, M9, width, ul.M(12.0f) + ul.M(43.0f));
        ym4Var.draw(canvas);
        float d = this.N.d(!c());
        if (!this.d0 && !d() && (c() || !this.h0)) {
            z = false;
        } else {
            z = true;
        }
        float d2 = this.O.d(z);
        float e = this.M.e(false, this.i0);
        if (this.U != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        float d3 = this.P.d(z2);
        this.n.setAlpha(d);
        if (d < 1.0f) {
            String str2 = this.I;
            TextPaint textPaint3 = this.x;
            float measureText = textPaint3.measureText(str2);
            float M10 = ul.M(30.0f);
            float T1 = ul.T1(ul.M(28.0f) + measureText, M10, d2);
            if (z4) {
                width2 = ul.M(17.0f) + T1;
            } else {
                width2 = getWidth() - ul.M(17.0f);
            }
            float f8 = M10 / 2.0f;
            RectF rectF = this.K;
            rectF.set(width2 - T1, M - f8, width2, M + f8);
            float f9 = 1.0f - (d * d);
            float a2 = this.V.a(0.08f) * (1.0f - d);
            canvas.save();
            canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
            int r1 = svb.r1(f9, x0);
            Paint paint = this.w;
            paint.setColor(r1);
            canvas.drawRoundRect(rectF, f8, f8, paint);
            int x04 = svb.x0(null, svb.Hi, false);
            canvas.save();
            this.L.rewind();
            this.L.addRoundRect(rectF, f8, f8, Path.Direction.CW);
            canvas.clipPath(this.L);
            float M11 = ul.M(16.0f);
            if (d2 < 1.0f) {
                textPaint3.setColor(svb.r1((1.0f - d2) * f9, x04));
                canvas.save();
                canvas.translate(0.0f, (-d2) * M11);
                z3 = z4;
                canvas.scale(1.0f, 1.0f - (0.4f * d2), rectF.centerX(), rectF.centerY());
                canvas.drawText(this.I, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + ul.M(5.0f), textPaint3);
                canvas.restore();
            } else {
                z3 = z4;
            }
            int i3 = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
            if (i3 > 0) {
                long uptimeMillis = SystemClock.uptimeMillis();
                i = i3;
                long j = this.a0;
                if (j != 0) {
                    this.W = ((((float) (uptimeMillis - j)) * 0.36f) + this.W) % 360.0f;
                }
                this.a0 = uptimeMillis;
                float M12 = ul.M(8.0f);
                float A = xg4.A(1.0f, d2, M11, rectF.centerY());
                float centerX = rectF.centerX() - M12;
                float f10 = A - M12;
                float centerX2 = rectF.centerX() + M12;
                float f11 = A + M12;
                RectF rectF2 = this.J;
                rectF2.set(centerX, f10, centerX2, f11);
                if (d3 < 1.0f) {
                    canvas.save();
                    float f12 = 1.0f - (d3 * 0.5f);
                    canvas.scale(f12, f12, rectF2.centerX(), rectF2.centerY());
                    int r12 = svb.r1((1.0f - d3) * d2 * f9, x04);
                    Paint paint2 = this.s;
                    paint2.setColor(r12);
                    canvas.drawArc(rectF2, this.W - 90.0f, Math.max(0.1f, Math.min(0.9f, e)) * 360.0f, false, paint2);
                    canvas.restore();
                }
                if (d3 > 0.0f) {
                    float centerX3 = rectF.centerX();
                    float centerY = rectF.centerY();
                    this.Q.rewind();
                    this.Q.moveTo(centerX3 - ul.M(f2), ul.M(0.5f) + centerY);
                    this.Q.lineTo(centerX3 - ul.M(1.75f), ul.M(4.25f) + centerY);
                    this.Q.lineTo(centerX3 + ul.M(5.75f), centerY - ul.M(3.75f));
                    Path path = this.Q;
                    PathMeasure pathMeasure = this.R;
                    pathMeasure.setPath(path, false);
                    this.S.rewind();
                    pathMeasure.getSegment(0.0f, pathMeasure.getLength() * d3, this.S, true);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint3 = this.T;
                    paint3.setStyle(style);
                    paint3.setStrokeWidth(ul.O(2.33f));
                    paint3.setStrokeCap(Paint.Cap.ROUND);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint3.setColor(svb.r1(f9, x04));
                    canvas.drawPath(this.S, paint3);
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
            this.a0 = 0L;
        }
        if (this.f) {
            if (z3) {
                M4 = f4;
            } else {
                M4 = ul.M(21.0f);
            }
            float height = getHeight() - 1;
            int width3 = getWidth();
            if (z3) {
                width3 -= ul.M(21.0f);
            }
            canvas.drawLine(M4, height, width3, getHeight() - 1, svb.j0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        CharSequence charSequence;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.b);
        if (this.e != null && !this.c0) {
            sb.append(", ");
            sb.append(this.e);
        }
        boolean z = false;
        if (this.d0) {
            sb.append(", ");
            sb.append(fg6.a0(null, null, 2131744941, Integer.valueOf(Math.round(this.i0 * 100.0f))));
        } else if (!this.b0) {
            sb.append(", ");
            if (this.c0) {
                i = 2131744918;
            } else {
                i = 2131744940;
            }
            sb.append(fg6.M0(i, null));
        } else if (this.e0) {
            sb.append(", ");
            sb.append(fg6.M0(2131744939, null));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.b0) {
            charSequence = "android.widget.CheckBox";
        } else {
            charSequence = "android.widget.Button";
        }
        accessibilityNodeInfo.setClassName(charSequence);
        accessibilityNodeInfo.setCheckable(this.b0);
        if (this.b0 && this.g0) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        if (!this.b0 && !this.d0) {
            if (this.c0) {
                str = this.G;
            } else {
                str = this.F;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, str));
        }
        if (this.e0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296268, this.H));
        }
        if (this.k0 != null && this.l0 != null) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296269, fg6.M0(2131744938, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.k0;
        if (view != null) {
            int a = (int) (a() + ul.M(18.0f));
            int M2 = ul.M(34.0f);
            if (this.h == null) {
                f = 25.0f;
            } else {
                f = 21.5f;
            }
            int round = Math.round(ul.M(f) - (M2 / 2.0f));
            if (fg6.a0) {
                M = ez6.x(21.0f, getWidth(), a);
            } else {
                M = ul.M(21.0f);
            }
            view.layout(M - ul.M(6.0f), round, ul.M(6.0f) + M + a, M2 + round);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M(f) + (this.f ? 1 : 0), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iwa.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        b4a b4aVar;
        if (i == 2131296268 && this.e0) {
            b();
            return true;
        } else if (i == 2131296269 && this.k0 != null && (b4aVar = this.l0) != null) {
            b4aVar.run();
            return true;
        } else {
            return super.performAccessibilityAction(i, bundle);
        }
    }
}

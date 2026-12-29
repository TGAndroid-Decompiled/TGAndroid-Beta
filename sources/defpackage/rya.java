package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.a;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class rya extends FrameLayout {
    public oya A0;
    public float H;
    public final boolean I;
    public String J;
    public boolean K;
    public final yp3 L;
    public final ki2 M;
    public final TextPaint N;
    public final Paint O;
    public final Paint P;
    public final TextPaint Q;
    public final TextPaint R;
    public final no4 S;
    public final String T;
    public final String U;
    public final String V;
    public String W;
    public final String a;
    public final RectF a0;
    public String b;
    public final RectF b0;
    public Drawable c;
    private final Path c0;
    public String d;
    public final sn d0;
    public kz3 e;
    public final sn e0;
    public final sn f;
    public final sn f0;
    public final sn g0;
    public kz3 h;
    private final Path h0;
    public final PathMeasure i0;
    private final Path j0;
    public final Paint k0;
    public long l0;
    public final m61 m0;
    public kz3 n;
    public float n0;
    public long o0;
    public boolean p0;
    public boolean q0;
    public final TextPaint r;
    public boolean r0;
    public int s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public int w;
    public float w0;
    public float x;
    public final String[] x0;
    public float y;
    public final View y0;
    public t8a z0;

    public rya(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        yp3 yp3Var;
        String[] strArr;
        int i;
        float f;
        float f2;
        Paint paint = new Paint(1);
        i63 i63Var = i63.h;
        this.f = new sn(this, 0L, 400L, i63Var);
        this.r = new TextPaint(1);
        this.s = -1;
        TextPaint textPaint = new TextPaint(1);
        this.N = textPaint;
        Paint paint2 = new Paint(1);
        this.O = paint2;
        this.P = new Paint(1);
        TextPaint textPaint2 = new TextPaint(1);
        this.Q = textPaint2;
        this.R = new TextPaint(1);
        no4 no4Var = new no4(this, (byte) 2);
        this.S = no4Var;
        sn snVar = new sn(this, 0L, 320L, i63Var);
        String M0 = fj6.M0(2131744749, null);
        this.T = M0;
        this.U = fj6.M0(2131744705, null);
        this.V = fj6.M0(2131744692, null);
        this.W = M0;
        this.a0 = new RectF();
        this.b0 = new RectF();
        this.c0 = new Path();
        sn snVar2 = new sn(this, 0L, 300L, i63Var);
        this.d0 = snVar2;
        sn snVar3 = new sn(this, 0L, 420L, i63Var);
        this.e0 = snVar3;
        sn snVar4 = new sn(this, 0L, 420L, i63Var);
        this.f0 = snVar4;
        this.g0 = new sn(this, 0L, 380L, i63Var);
        this.h0 = new Path();
        this.i0 = new PathMeasure();
        this.j0 = new Path();
        this.k0 = new Paint(1);
        this.m0 = new m61(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.I = z;
        this.K = z2;
        if (str != null) {
            yp3Var = DictationAsr.j0(str);
        } else {
            yp3Var = null;
        }
        this.L = yp3Var;
        if (yp3Var != null) {
            strArr = yp3Var.d(str);
        } else {
            strArr = new String[0];
        }
        this.x0 = strArr;
        if (strArr.length > 1) {
            View view = new View(context);
            this.y0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = nq3.S(DictationAsr.M0(yp3Var, str));
            oq1.r(paint, Paint.Style.STROKE, 1.66f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(nm.M(16.0f));
        g();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(nm.O(2.0f));
        textPaint2.setTextSize(nm.M(14.0f));
        no4Var.w(nm.M(14.0f));
        no4Var.m(0.3f, 400L, 6.0f, i63Var);
        no4Var.B = 0.2f;
        no4Var.K = true;
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        no4Var.b = i;
        textPaint2.setTypeface(nm.o());
        ki2 ki2Var = new ki2(26, null, context);
        this.M = ki2Var;
        ki2Var.setDrawUnchecked(false);
        ki2Var.b(-1, -1, yle.xi);
        ki2Var.setDrawBackgroundAsArc(-1);
        addView(ki2Var, euh.d(26, 26.0f, (fj6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        ki2Var.setImportantForAccessibility(2);
        View view2 = this.y0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        f();
        snVar2.f(true, this.w0);
        float f3 = 1.0f;
        if (this.p0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        snVar.f(true, f);
        if (d()) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        snVar3.f(true, f2);
        if (!this.r0 && !e() && (d() || !this.v0)) {
            f3 = 0.0f;
        }
        snVar4.f(true, f3);
    }

    public final float a() {
        int i;
        TextPaint textPaint = this.N;
        textPaint.setTextSize(nm.M(16.0f));
        this.R.setTextSize(nm.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.T;
            TextPaint textPaint2 = this.Q;
            float max = Math.max(Math.max(textPaint2.measureText(str), textPaint2.measureText(this.V)), textPaint2.measureText(this.U)) + nm.M(28.0f);
            int width = getWidth() - nm.M(21.0f);
            int i2 = 0;
            if (this.h != null) {
                i = nm.M(26.0f);
            } else {
                i = 0;
            }
            int i3 = width - i;
            if (this.y0 != null) {
                i2 = nm.M(18.0f);
            }
            float M = (((i3 - i2) - nm.M(21.0f)) - max) - nm.M(17.0f);
            if (measureText > M && M > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, M / measureText) * nm.M(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        float f;
        int i;
        yp3 yp3Var = this.L;
        if (yp3Var == null) {
            f = 50.0f;
        } else {
            f = 64.0f;
        }
        float M = nm.M(f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(nm.M(16.0f));
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        if (yp3Var == null) {
            float f2 = fontMetrics.descent;
            float f3 = fontMetrics.ascent;
            this.y = ((M - (f2 - f3)) / 2.0f) - f3;
            this.x = M / 2.0f;
            return;
        }
        no4 no4Var = this.S;
        no4Var.a.getFontMetricsInt();
        int C = nu8.C(5.5f, nm.M(21.5f), nm.M(43.0f) - nm.M(12.0f));
        if (this.s < 0) {
            this.s = new StaticLayout("0", no4Var.a, nm.M(100.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineBaseline(0);
            Rect rect = new Rect();
            textPaint.getTextBounds("H", 0, 1, rect);
            this.w = -rect.top;
        }
        float f4 = ((M - ((i + C) + this.s)) / 2.0f) + this.w;
        this.y = f4;
        this.x = sh4.x(fontMetrics.ascent, fontMetrics.descent, 2.0f, f4);
        this.H = f4 + C;
    }

    public final void c() {
        if (this.r0) {
            return;
        }
        if (!this.p0) {
            if (this.q0) {
                String str = this.a;
                DictationAsr.f0(str);
                if (DictationAsr.M()) {
                    DictationAsr.C0(str);
                } else {
                    DictationAsr.E0(str, true);
                }
            } else {
                DictationAsr.E(this.L, this.a);
            }
        } else if (this.s0) {
            this.t0 = true;
            yp3 J0 = DictationAsr.J0(this.a);
            if (J0 != null && DictationAsr.N(J0)) {
                DictationAsr.F(J0, true);
                Context context = a.b;
                if (context == null) {
                    ExecutorService executorService = DictationLid.a;
                } else {
                    DictationLid.a(context, true, true);
                }
            }
        }
        oya oyaVar = this.A0;
        if (oyaVar != null) {
            oyaVar.run();
        } else {
            f();
        }
    }

    public final boolean d() {
        if (this.p0 && !this.s0 && !this.r0 && !e()) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if (this.l0 != 0 && SystemClock.uptimeMillis() - this.l0 < 1800) {
            return true;
        }
        return false;
    }

    public final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rya.f():void");
    }

    public final void g() {
        String r;
        kz3 kz3Var;
        yp3 yp3Var = this.L;
        if (yp3Var == null) {
            r = null;
        } else {
            View view = this.y0;
            String str = this.a;
            if (view != null) {
                str = DictationAsr.M0(yp3Var, str);
            }
            r = nq3.r(str);
        }
        if (r != null && r.equals(this.d)) {
            return;
        }
        this.d = r;
        if (r != null) {
            kz3Var = oz3.g(r);
            oz3.k(r);
        } else {
            kz3Var = null;
        }
        if (this.h != null && kz3Var != null && !kz3Var.a()) {
            this.n = kz3Var;
            oz3.k(r);
            invalidate();
            return;
        }
        if (this.h != null && kz3Var != null && isAttachedToWindow()) {
            this.e = this.h;
            this.f.f(true, 0.0f);
        }
        this.h = kz3Var;
        this.n = null;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rya.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        CharSequence charSequence;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.b);
        if (this.J != null && !this.q0) {
            sb.append(", ");
            sb.append(this.J);
        }
        boolean z = false;
        if (this.r0) {
            sb.append(", ");
            sb.append(fj6.a0(null, null, 2131744762, Integer.valueOf(Math.round(this.w0 * 100.0f))));
        } else if (!this.p0) {
            sb.append(", ");
            if (this.q0) {
                i = 2131744739;
            } else {
                i = 2131744761;
            }
            sb.append(fj6.M0(i, null));
        } else if (this.s0) {
            sb.append(", ");
            sb.append(fj6.M0(2131744760, null));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.p0) {
            charSequence = "android.widget.CheckBox";
        } else {
            charSequence = "android.widget.Button";
        }
        accessibilityNodeInfo.setClassName(charSequence);
        accessibilityNodeInfo.setCheckable(this.p0);
        if (this.p0 && this.u0) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        if (!this.p0 && !this.r0) {
            if (this.q0) {
                str = this.U;
            } else {
                str = this.T;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, str));
        }
        if (this.s0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296268, this.V));
        }
        if (this.y0 != null && this.z0 != null) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296269, fj6.M0(2131744759, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.y0;
        if (view != null) {
            b();
            int a = (int) (a() + nm.M(18.0f));
            int M = nm.M(34.0f);
            int round = Math.round(this.x - (M / 2.0f));
            int i6 = 0;
            if (fj6.a0) {
                int width = getWidth() - nm.M(21.0f);
                if (this.h != null) {
                    i6 = nm.M(26.0f);
                }
                i5 = (width - i6) - a;
            } else {
                int M2 = nm.M(21.0f);
                if (this.h != null) {
                    i6 = nm.M(26.0f);
                }
                i5 = M2 + i6;
            }
            view.layout(i5 - nm.M(6.0f), round, nm.M(6.0f) + i5 + a, M + round);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.L == null) {
            f = 50.0f;
        } else {
            f = 64.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(f) + (this.K ? 1 : 0), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rya.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        t8a t8aVar;
        if (i == 2131296268 && this.s0) {
            c();
            return true;
        } else if (i == 2131296269 && this.y0 != null && (t8aVar = this.z0) != null) {
            t8aVar.run();
            return true;
        } else {
            return super.performAccessibilityAction(i, bundle);
        }
    }
}

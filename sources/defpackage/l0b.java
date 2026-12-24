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
public final class l0b extends FrameLayout {
    public float E;
    public final boolean F;
    public String G;
    public boolean H;
    public final np3 I;
    public final yi2 J;
    public final TextPaint K;
    public final Paint L;
    public final Paint M;
    public final TextPaint N;
    public final TextPaint O;
    public final pn4 P;
    public final String Q;
    public final String R;
    public final String S;
    public String T;
    public final RectF U;
    public final RectF V;
    private final Path W;
    public final String a;
    public final gn a0;
    public String b;
    public final gn b0;
    public Drawable c;
    public final gn c0;
    public String d;
    public final gn d0;
    public oy3 e;
    private final Path e0;
    public final gn f;
    public final PathMeasure f0;
    private final Path g0;
    public oy3 h;
    public final Paint h0;
    public long i0;
    public final b61 j0;
    public float k0;
    public long l0;
    public boolean m0;
    public oy3 n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final TextPaint r;
    public boolean r0;
    public int s;
    public boolean s0;
    public float t0;
    public final String[] u0;
    public final View v0;
    public int w;
    public qma w0;
    public float x;
    public i0b x0;
    public float y;

    public l0b(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        np3 np3Var;
        String[] strArr;
        int i;
        float f;
        float f2;
        Paint paint = new Paint(1);
        a73 a73Var = a73.h;
        this.f = new gn(this, 0L, 400L, a73Var);
        this.r = new TextPaint(1);
        this.s = -1;
        TextPaint textPaint = new TextPaint(1);
        this.K = textPaint;
        Paint paint2 = new Paint(1);
        this.L = paint2;
        this.M = new Paint(1);
        TextPaint textPaint2 = new TextPaint(1);
        this.N = textPaint2;
        this.O = new TextPaint(1);
        pn4 pn4Var = new pn4(this, (byte) 2);
        this.P = pn4Var;
        gn gnVar = new gn(this, 0L, 320L, a73Var);
        String M0 = wi6.M0(2131744810, null);
        this.Q = M0;
        this.R = wi6.M0(2131744766, null);
        this.S = wi6.M0(2131744753, null);
        this.T = M0;
        this.U = new RectF();
        this.V = new RectF();
        this.W = new Path();
        gn gnVar2 = new gn(this, 0L, 300L, a73Var);
        this.a0 = gnVar2;
        gn gnVar3 = new gn(this, 0L, 420L, a73Var);
        this.b0 = gnVar3;
        gn gnVar4 = new gn(this, 0L, 420L, a73Var);
        this.c0 = gnVar4;
        this.d0 = new gn(this, 0L, 380L, a73Var);
        this.e0 = new Path();
        this.f0 = new PathMeasure();
        this.g0 = new Path();
        this.h0 = new Paint(1);
        this.j0 = new b61(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.F = z;
        this.H = z2;
        if (str != null) {
            np3Var = DictationAsr.j0(str);
        } else {
            np3Var = null;
        }
        this.I = np3Var;
        if (np3Var != null) {
            strArr = np3Var.d(str);
        } else {
            strArr = new String[0];
        }
        this.u0 = strArr;
        if (strArr.length > 1) {
            View view = new View(context);
            this.v0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = cq3.R(DictationAsr.M0(np3Var, str));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.O(1.66f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(bm.M(16.0f));
        g();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(bm.O(2.0f));
        textPaint2.setTextSize(bm.M(14.0f));
        pn4Var.w(bm.M(14.0f));
        pn4Var.m(0.3f, 400L, 6.0f, a73Var);
        pn4Var.B = 0.2f;
        pn4Var.K = true;
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        pn4Var.b = i;
        textPaint2.setTypeface(bm.o());
        yi2 yi2Var = new yi2(26, null, context);
        this.J = yi2Var;
        yi2Var.setDrawUnchecked(false);
        yi2Var.b(-1, -1, p0c.xi);
        yi2Var.setDrawBackgroundAsArc(-1);
        addView(yi2Var, o6f.d(26, 26.0f, (wi6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        yi2Var.setImportantForAccessibility(2);
        View view2 = this.v0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        f();
        gnVar2.f(true, this.t0);
        float f3 = 1.0f;
        if (this.m0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        gnVar.f(true, f);
        if (d()) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        gnVar3.f(true, f2);
        if (!this.o0 && !e() && (d() || !this.s0)) {
            f3 = 0.0f;
        }
        gnVar4.f(true, f3);
    }

    public final float a() {
        int i;
        TextPaint textPaint = this.K;
        textPaint.setTextSize(bm.M(16.0f));
        this.O.setTextSize(bm.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.Q;
            TextPaint textPaint2 = this.N;
            float max = Math.max(Math.max(textPaint2.measureText(str), textPaint2.measureText(this.S)), textPaint2.measureText(this.R)) + bm.M(28.0f);
            int width = getWidth() - bm.M(21.0f);
            int i2 = 0;
            if (this.h != null) {
                i = bm.M(26.0f);
            } else {
                i = 0;
            }
            int i3 = width - i;
            if (this.v0 != null) {
                i2 = bm.M(18.0f);
            }
            float M = (((i3 - i2) - bm.M(21.0f)) - max) - bm.M(17.0f);
            if (measureText > M && M > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, M / measureText) * bm.M(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        float f;
        int i;
        np3 np3Var = this.I;
        if (np3Var == null) {
            f = 50.0f;
        } else {
            f = 64.0f;
        }
        float M = bm.M(f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(bm.M(16.0f));
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        if (np3Var == null) {
            float f2 = fontMetrics.descent;
            float f3 = fontMetrics.ascent;
            this.y = ((M - (f2 - f3)) / 2.0f) - f3;
            this.x = M / 2.0f;
            return;
        }
        pn4 pn4Var = this.P;
        pn4Var.a.getFontMetricsInt();
        int C = vu8.C(5.5f, bm.M(21.5f), bm.M(43.0f) - bm.M(12.0f));
        if (this.s < 0) {
            this.s = new StaticLayout("0", pn4Var.a, bm.M(100.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineBaseline(0);
            Rect rect = new Rect();
            textPaint.getTextBounds("H", 0, 1, rect);
            this.w = -rect.top;
        }
        float f4 = ((M - ((i + C) + this.s)) / 2.0f) + this.w;
        this.y = f4;
        this.x = ho4.w(fontMetrics.ascent, fontMetrics.descent, 2.0f, f4);
        this.E = f4 + C;
    }

    public final void c() {
        if (this.o0) {
            return;
        }
        if (!this.m0) {
            if (this.n0) {
                String str = this.a;
                DictationAsr.f0(str);
                if (DictationAsr.M()) {
                    DictationAsr.C0(str);
                } else {
                    DictationAsr.E0(str, true);
                }
            } else {
                DictationAsr.E(this.I, this.a);
            }
        } else if (this.p0) {
            this.q0 = true;
            np3 J0 = DictationAsr.J0(this.a);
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
        i0b i0bVar = this.x0;
        if (i0bVar != null) {
            i0bVar.run();
        } else {
            f();
        }
    }

    public final boolean d() {
        if (this.m0 && !this.p0 && !this.o0 && !e()) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if (this.i0 != 0 && SystemClock.uptimeMillis() - this.i0 < 1800) {
            return true;
        }
        return false;
    }

    public final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0b.f():void");
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0b.g():void");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0b.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        CharSequence charSequence;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.b);
        if (this.G != null && !this.n0) {
            sb.append(", ");
            sb.append(this.G);
        }
        boolean z = false;
        if (this.o0) {
            sb.append(", ");
            sb.append(wi6.a0(null, null, 2131744823, Integer.valueOf(Math.round(this.t0 * 100.0f))));
        } else if (!this.m0) {
            sb.append(", ");
            if (this.n0) {
                i = 2131744800;
            } else {
                i = 2131744822;
            }
            sb.append(wi6.M0(i, null));
        } else if (this.p0) {
            sb.append(", ");
            sb.append(wi6.M0(2131744821, null));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.m0) {
            charSequence = "android.widget.CheckBox";
        } else {
            charSequence = "android.widget.Button";
        }
        accessibilityNodeInfo.setClassName(charSequence);
        accessibilityNodeInfo.setCheckable(this.m0);
        if (this.m0 && this.r0) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        if (!this.m0 && !this.o0) {
            if (this.n0) {
                str = this.R;
            } else {
                str = this.Q;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, str));
        }
        if (this.p0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296268, this.S));
        }
        if (this.v0 != null && this.w0 != null) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(2131296269, wi6.M0(2131744820, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.v0;
        if (view != null) {
            b();
            int a = (int) (a() + bm.M(18.0f));
            int M = bm.M(34.0f);
            int round = Math.round(this.x - (M / 2.0f));
            int i6 = 0;
            if (wi6.a0) {
                int width = getWidth() - bm.M(21.0f);
                if (this.h != null) {
                    i6 = bm.M(26.0f);
                }
                i5 = (width - i6) - a;
            } else {
                int M2 = bm.M(21.0f);
                if (this.h != null) {
                    i6 = bm.M(26.0f);
                }
                i5 = M2 + i6;
            }
            view.layout(i5 - bm.M(6.0f), round, bm.M(6.0f) + i5 + a, M + round);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.I == null) {
            f = 50.0f;
        } else {
            f = 64.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f) + (this.H ? 1 : 0), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0b.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        qma qmaVar;
        if (i == 2131296268 && this.p0) {
            c();
            return true;
        } else if (i == 2131296269 && this.v0 != null && (qmaVar = this.w0) != null) {
            qmaVar.run();
            return true;
        } else {
            return super.performAccessibilityAction(i, bundle);
        }
    }
}

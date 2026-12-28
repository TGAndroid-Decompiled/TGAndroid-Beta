package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Stack;
public final class gmf implements o8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public xxa F;
    public ValueAnimator G;
    public boolean H;
    public final dmf I;
    public final sn J;
    public final sn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final sn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final l61 Y;
    public xxa Z;
    public final wh2 a;
    public float a0;
    public final wie b;
    public xxa b0;
    public float c0;
    public emf d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final qof k;
    public qo1 k0;
    public final pa9 l;
    public ucc l0;
    public fmf m;
    public boolean m0;
    public boolean n;
    public qfe n0;
    public boolean o;
    public qfe o0;
    public float p;
    public qfe p0;
    public float q;
    public qfe q0;
    public float r;
    public boolean r0;
    public float s;
    public vh2 s0;
    public float t;
    public int t0;
    public final fm u0;
    public long v;
    public int v0;
    public final sn w0;
    public final bmf x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final prf u = new prf();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public gmf(wh2 wh2Var, wie wieVar) {
        Paint paint = new Paint(1);
        this.L = paint;
        Paint paint2 = new Paint(1);
        this.O = paint2;
        Path path = new Path();
        this.W = path;
        Paint paint3 = new Paint(1);
        this.X = paint3;
        this.a0 = 1.0f;
        this.t0 = -10624001;
        this.u0 = new fm(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = wh2Var;
        this.b = wieVar;
        this.i = wh2Var.getResources().getDrawable(2131232846).mutate();
        Context context = wh2Var.getContext();
        qof qofVar = qof.K;
        if (qofVar == null) {
            qofVar = new qof(context.getApplicationContext());
            qof.K = qofVar;
        }
        this.k = qofVar;
        pa9 pa9Var = new pa9(2131624372, nm.M(42.0f), nm.M(42.0f), false, null);
        this.l = pa9Var;
        pa9Var.N(wh2Var);
        pa9Var.G(0);
        wh2Var.addOnAttachStateChangeListener(new vn0(this, wh2Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(nm.O(1.0f));
        vh2 vh2Var = new vh2(wh2Var, (byte) 2);
        h63 h63Var = h63.h;
        this.Q = new sn(1.0f, vh2Var, 0L, 180L, h63Var);
        this.K = new sn(new vh2(wh2Var, (byte) 2), 320L, h63Var, 0);
        this.J = new sn(new vh2(wh2Var, (byte) 2), 320L, h63Var, 0);
        dmf dmfVar = new dmf(wh2Var, wh2Var);
        this.I = dmfVar;
        dmfVar.y = -1;
        t45.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(nm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(nm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, nm.M(48.0f), nm.M(48.0f), new int[]{16777215, aje.q1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-nm.M(10.0f), 0.0f, nm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        l61 l61Var = new l61(wh2Var);
        this.Y = l61Var;
        l61Var.f = new cmf(this, (byte) 0);
        this.w0 = new sn(1.0f, new vh2(wh2Var, (byte) 2), 0L, 400L, h63Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            xxa xxaVar = new xxa(new op4(this.C));
            this.F = xxaVar;
            yxa yxaVar = new yxa(f);
            yxaVar.a(0.55f);
            yxaVar.b(280.0f);
            xxaVar.m = yxaVar;
            this.F.f(0.001f);
            this.F.b(new amf(this, (byte) 0));
        }
        this.F.c(f);
    }

    @Override
    public final void b(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gmf.b(android.graphics.Canvas):void");
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final float f(int i) {
        return nm.M(11.0f) + i;
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        vh2 vh2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        l61 l61Var = this.Y;
        wh2 wh2Var = this.a;
        int i = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            fmf fmfVar = this.m;
            if (fmfVar != null && fmfVar.n) {
                if (this.w.contains((int) x2, (int) y2)) {
                    if (!this.D && this.C <= 1.001f) {
                        this.A = p();
                        this.B = this.k.I * 0.14f;
                    }
                    ValueAnimator valueAnimator = this.G;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.G = null;
                    }
                    this.D = false;
                    this.x = motionEvent.getPointerId(0);
                    this.y = motionEvent.getX();
                    this.z = motionEvent.getY();
                    this.r0 = false;
                    l61Var.c(false);
                    if (wh2Var.getParent() != null) {
                        wh2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    a(3.0f);
                    return true;
                }
            }
        } else if (this.x != -1) {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 != 1) {
                if (actionMasked2 != 2) {
                    if (actionMasked2 != 3) {
                        if (actionMasked2 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.x) {
                            if (motionEvent.getActionIndex() == 0) {
                                i = 1;
                            }
                            this.x = motionEvent.getPointerId(i);
                            this.y = motionEvent.getX(i);
                            this.z = motionEvent.getY(i);
                        }
                        return true;
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.x);
                    if (findPointerIndex < 0) {
                        r();
                        return true;
                    }
                    float f3 = 0.013962634f / nm.p;
                    this.A = rh4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = rh4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    wh2Var.invalidate();
                    return true;
                }
            }
            r();
            return true;
        }
        float M = nm.M(4.0f);
        if (x >= M && x <= getWidth() - M && y >= M && y <= nm.M(140.0f) - M) {
            z = true;
        } else {
            z = false;
        }
        qfe qfeVar = this.q0;
        ArrayList arrayList = this.c;
        if (qfeVar != null) {
            ucc uccVar = this.l0;
            if ((uccVar.comment_encrypted || uccVar.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - nm.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((pxa) obj).getBounds().contains((int) width, (int) M2)) {
                        z2 = true;
                        break;
                    }
                }
            }
        }
        z2 = false;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (motionEvent.getAction() == 0) {
            this.r0 = z3;
            l61Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                l61Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z5 = this.r0;
            if (motionEvent.getAction() == 1 && z5 && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.r0 = false;
            l61Var.c(false);
            if (z4 && z2) {
                ucc uccVar2 = this.l0;
                if (uccVar2.comment_encrypted_preparing) {
                    this.m0 = true;
                    qfe qfeVar2 = this.q0;
                    qfeVar2.p(nz3.m(uccVar2.comment, qfeVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    wh2Var.requestLayout();
                    wh2Var.invalidate();
                    return z5;
                }
            }
            if (z4 && (vh2Var = this.s0) != null) {
                vh2Var.run();
            }
            return z5;
        }
        return this.r0;
    }

    @Override
    public final float getHeight() {
        if (this.q0 == null) {
            return nm.M(140.0f);
        }
        return nm.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override
    public final float getWidth() {
        return nm.M(206.0f);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        return nm.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, nm.M(20.0f), nm.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, nm.M(20.0f), nm.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        wh2 wh2Var = this.a;
        if (wh2Var.isShown()) {
            nm.c4(wh2Var);
        }
        xxa xxaVar = this.Z;
        if (xxaVar != null) {
            xxaVar.d();
        }
        xxa xxaVar2 = new xxa(new op4(this.a0));
        this.Z = xxaVar2;
        yxa yxaVar = new yxa(1.0f);
        yxaVar.a(0.55f);
        yxaVar.b(280.0f);
        xxaVar2.m = yxaVar;
        this.Z.f(0.001f);
        xxa xxaVar3 = this.Z;
        xxaVar3.a = -3.0f;
        xxaVar3.b(new amf(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, nm.M(4.0f) * this.c0);
        l61 l61Var = this.Y;
        canvas.scale(emb.A(this.c0, 0.012f, 1.0f, l61Var.a(0.025f) * this.a0), emb.B(this.c0, 0.04f, 1.0f, l61Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + nm.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        emf emfVar = new emf(this, this.b);
        this.d0 = emfVar;
        emfVar.h(4969977, aje.q1(0.125f, -11807239), 4969977, aje.q1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(nm.O(2.0f));
        emf emfVar2 = this.d0;
        emfVar2.t = 2.0f;
        emfVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            sn snVar = this.K;
            if (snVar.i) {
                this.M = false;
                this.N = 0L;
            }
            snVar.f(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            qo1 qo1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (qo1Var != null) {
                nm.i3(qo1Var, 1L);
            }
        }
    }

    public final float p() {
        float f;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.v;
        if (j != 0) {
            float min = Math.min(0.1f, ((float) (uptimeMillis - j)) / 1000.0f);
            if (this.h0) {
                f = 1.7883515f;
            } else {
                f = 0.0f;
            }
            float f2 = -min;
            float exp = (float) Math.exp(f2 / 0.2f);
            float f3 = (min * f) + this.r;
            float f4 = this.s - f;
            this.r = (((1.0f - exp) * (0.2f * f4)) + f3) % 6.2831855f;
            this.s = (f4 * exp) + f;
            float exp2 = (float) Math.exp(f2 / 0.75f);
            float f5 = this.r;
            float f6 = this.t;
            this.r = (((1.0f - exp2) * (0.75f * f6)) + f5) % 6.2831855f;
            float f7 = f6 * exp2;
            this.t = f7;
            if (f7 < 0.001f) {
                this.t = 0.0f;
            }
        }
        this.v = uptimeMillis;
        return (this.k.H * 0.14f) + ((float) (((uptimeMillis / 1000.0d) * 0.5961171984672546d) % 6.283185307179586d)) + this.r;
    }

    public final void q(boolean z) {
        float f = 0.0f;
        if (z) {
            this.Q.f(true, 0.0f);
        } else if (this.E && this.h0) {
            this.P = SystemClock.elapsedRealtime();
        }
        this.E = z;
        fmf fmfVar = this.m;
        if (fmfVar != null) {
            if (!z) {
                f = 1.0f;
            }
            fmfVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        wh2 wh2Var = this.a;
        if (wh2Var.getParent() != null) {
            wh2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(h63.h);
        this.G.addUpdateListener(new iz1(this, (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d), (byte) 9));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            wh2 wh2Var = this.a;
            if (wh2Var.getParent() != null) {
                wh2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        xxa xxaVar = this.F;
        if (xxaVar != null) {
            xxaVar.d();
            this.F = null;
        }
        this.D = false;
        this.C = 1.0f;
        this.B = 0.0f;
        this.v = 0L;
        this.t = 0.0f;
        this.s = 0.0f;
        this.r = 0.0f;
        this.u.a.clear();
        fmf fmfVar = this.m;
        if (fmfVar != null) {
            fmfVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        xxa xxaVar = this.b0;
        if (xxaVar != null) {
            xxaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        wh2 wh2Var = this.a;
        wh2Var.invalidate();
        if (wh2Var.getParent() instanceof View) {
            ((View) wh2Var.getParent()).invalidate();
        }
    }

    public final void u(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pxa) obj).invalidateSelf();
        }
    }

    public final void v() {
        boolean z;
        if (this.m == null) {
            return;
        }
        if (this.x == -1 && !this.D) {
            this.A = p();
            this.B = this.k.I * 0.14f;
        }
        boolean z2 = true;
        if (this.x == -1 && !this.D && this.C <= 1.001f) {
            z = false;
        } else {
            z = true;
        }
        fmf fmfVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        fmfVar.r = f;
        fmfVar.s = f2;
        fmfVar.w = z2;
        fmfVar.x = z;
    }

    public final void w() {
        if (this.h0 && this.S != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.R = (((((float) (elapsedRealtime - this.S)) * 360.0f) / 4000.0f) + this.R) % 360.0f;
            this.S = elapsedRealtime;
        }
    }

    @Override
    public final void c() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void e(Canvas canvas) {
    }
}

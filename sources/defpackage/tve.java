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
import org.telegram.tgnet.TLRPC;
public final class tve implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public z8b F;
    public ValueAnimator G;
    public boolean H;
    public final qve I;
    public final go J;
    public final go K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final go Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final p71 Y;
    public z8b Z;
    public final jk2 a;
    public float a0;
    public final krd b;
    public z8b b0;
    public float c0;
    public rve d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final eye k;
    public bq1 k0;
    public final qj9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public sve m;
    public boolean m0;
    public boolean n;
    public eod n0;
    public boolean o;
    public eod o0;
    public float p;
    public eod p0;
    public float q;
    public eod q0;
    public float r;
    public boolean r0;
    public float s;
    public ik2 s0;
    public float t;
    public int t0;
    public final sm u0;
    public long v;
    public int v0;
    public final go w0;
    public final ove x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final e1f u = new e1f();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public tve(jk2 jk2Var, krd krdVar) {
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
        this.u0 = new sm(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = jk2Var;
        this.b = krdVar;
        this.i = jk2Var.getResources().getDrawable(2131232846).mutate();
        Context context = jk2Var.getContext();
        eye eyeVar = eye.K;
        if (eyeVar == null) {
            eyeVar = new eye(context.getApplicationContext());
            eye.K = eyeVar;
        }
        this.k = eyeVar;
        qj9 qj9Var = new qj9(2131624372, an.M(42.0f), an.M(42.0f), false, null);
        this.l = qj9Var;
        qj9Var.N(jk2Var);
        qj9Var.G(0);
        jk2Var.addOnAttachStateChangeListener(new ro0(this, jk2Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(an.O(1.0f));
        ik2 ik2Var = new ik2(jk2Var, (byte) 2);
        d93 d93Var = d93.h;
        this.Q = new go(1.0f, ik2Var, 0L, 180L, d93Var);
        this.K = new go(new ik2(jk2Var, (byte) 2), 320L, d93Var, 0);
        this.J = new go(new ik2(jk2Var, (byte) 2), 320L, d93Var, 0);
        qve qveVar = new qve(jk2Var, jk2Var);
        this.I = qveVar;
        qveVar.y = -1;
        u85.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(an.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(an.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, an.M(48.0f), an.M(48.0f), new int[]{16777215, ord.q1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-an.M(10.0f), 0.0f, an.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        p71 p71Var = new p71(jk2Var);
        this.Y = p71Var;
        p71Var.f = new pve(this, (byte) 0);
        this.w0 = new go(1.0f, new ik2(jk2Var, (byte) 2), 0L, 400L, d93Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            z8b z8bVar = new z8b(new mt4(this.C));
            this.F = z8bVar;
            a9b a9bVar = new a9b(f);
            a9bVar.a(0.55f);
            a9bVar.b(280.0f);
            z8bVar.m = a9bVar;
            this.F.f(0.001f);
            this.F.b(new nve(this, (byte) 0));
        }
        this.F.c(f);
    }

    @Override
    public final void b(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tve.b(android.graphics.Canvas):void");
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final float f(int i) {
        return an.M(11.0f) + i;
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ik2 ik2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        p71 p71Var = this.Y;
        jk2 jk2Var = this.a;
        int i = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            sve sveVar = this.m;
            if (sveVar != null && sveVar.n) {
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
                    p71Var.c(false);
                    if (jk2Var.getParent() != null) {
                        jk2Var.getParent().requestDisallowInterceptTouchEvent(true);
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
                    float f3 = 0.013962634f / an.p;
                    this.A = kl4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = kl4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    jk2Var.invalidate();
                    return true;
                }
            }
            r();
            return true;
        }
        float M = an.M(4.0f);
        if (x >= M && x <= getWidth() - M && y >= M && y <= an.M(140.0f) - M) {
            z = true;
        } else {
            z = false;
        }
        eod eodVar = this.q0;
        ArrayList arrayList = this.c;
        if (eodVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - an.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((r8b) obj).getBounds().contains((int) width, (int) M2)) {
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
            p71Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                p71Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z5 = this.r0;
            if (motionEvent.getAction() == 1 && z5 && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.r0 = false;
            p71Var.c(false);
            if (z4 && z2) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    eod eodVar2 = this.q0;
                    eodVar2.p(p24.m(tL_messageActionGramTransfer2.comment, eodVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    jk2Var.requestLayout();
                    jk2Var.invalidate();
                    return z5;
                }
            }
            if (z4 && (ik2Var = this.s0) != null) {
                ik2Var.run();
            }
            return z5;
        }
        return this.r0;
    }

    @Override
    public final float getHeight() {
        if (this.q0 == null) {
            return an.M(140.0f);
        }
        return an.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override
    public final float getWidth() {
        return an.M(206.0f);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        return an.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, an.M(20.0f), an.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, an.M(20.0f), an.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        jk2 jk2Var = this.a;
        if (jk2Var.isShown()) {
            an.c4(jk2Var);
        }
        z8b z8bVar = this.Z;
        if (z8bVar != null) {
            z8bVar.d();
        }
        z8b z8bVar2 = new z8b(new mt4(this.a0));
        this.Z = z8bVar2;
        a9b a9bVar = new a9b(1.0f);
        a9bVar.a(0.55f);
        a9bVar.b(280.0f);
        z8bVar2.m = a9bVar;
        this.Z.f(0.001f);
        z8b z8bVar3 = this.Z;
        z8bVar3.a = -3.0f;
        z8bVar3.b(new nve(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, an.M(4.0f) * this.c0);
        p71 p71Var = this.Y;
        canvas.scale(ayb.A(this.c0, 0.012f, 1.0f, p71Var.a(0.025f) * this.a0), ayb.B(this.c0, 0.04f, 1.0f, p71Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + an.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        rve rveVar = new rve(this, this.b);
        this.d0 = rveVar;
        rveVar.h(4969977, ord.q1(0.125f, -11807239), 4969977, ord.q1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(an.O(2.0f));
        rve rveVar2 = this.d0;
        rveVar2.t = 2.0f;
        rveVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            go goVar = this.K;
            if (goVar.i) {
                this.M = false;
                this.N = 0L;
            }
            goVar.f(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            bq1 bq1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (bq1Var != null) {
                an.i3(bq1Var, 1L);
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
        sve sveVar = this.m;
        if (sveVar != null) {
            if (!z) {
                f = 1.0f;
            }
            sveVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        jk2 jk2Var = this.a;
        if (jk2Var.getParent() != null) {
            jk2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(d93.h);
        this.G.addUpdateListener(new d12(this, (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d), (byte) 10));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            jk2 jk2Var = this.a;
            if (jk2Var.getParent() != null) {
                jk2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        z8b z8bVar = this.F;
        if (z8bVar != null) {
            z8bVar.d();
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
        sve sveVar = this.m;
        if (sveVar != null) {
            sveVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        z8b z8bVar = this.b0;
        if (z8bVar != null) {
            z8bVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        jk2 jk2Var = this.a;
        jk2Var.invalidate();
        if (jk2Var.getParent() instanceof View) {
            ((View) jk2Var.getParent()).invalidate();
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
            ((r8b) obj).invalidateSelf();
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
        sve sveVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        sveVar.r = f;
        sveVar.s = f2;
        sveVar.w = z2;
        sveVar.x = z;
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

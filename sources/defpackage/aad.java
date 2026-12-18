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
public final class aad implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public j7b F;
    public ValueAnimator G;
    public boolean H;
    public final x9d I;
    public final hn J;
    public final hn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final hn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final v61 Y;
    public j7b Z;
    public final oj2 a;
    public float a0;
    public final f6c b;
    public j7b b0;
    public float c0;
    public y9d d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final jcd k;
    public jp1 k0;
    public final bi9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public z9d m;
    public boolean m0;
    public boolean n;
    public y2c n0;
    public boolean o;
    public y2c o0;
    public float p;
    public y2c p0;
    public float q;
    public y2c q0;
    public float r;
    public boolean r0;
    public float s;
    public nj2 s0;
    public float t;
    public int t0;
    public final ul u0;
    public long v;
    public int v0;
    public final hn w0;
    public final v9d x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final hfd u = new hfd();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public aad(oj2 oj2Var, f6c f6cVar) {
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
        this.u0 = new ul(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = oj2Var;
        this.b = f6cVar;
        this.i = oj2Var.getResources().getDrawable(2131232845).mutate();
        Context context = oj2Var.getContext();
        jcd jcdVar = jcd.K;
        if (jcdVar == null) {
            jcdVar = new jcd(context.getApplicationContext());
            jcd.K = jcdVar;
        }
        this.k = jcdVar;
        bi9 bi9Var = new bi9(2131624371, cm.M(42.0f), cm.M(42.0f), false, null);
        this.l = bi9Var;
        bi9Var.N(oj2Var);
        bi9Var.G(0);
        oj2Var.addOnAttachStateChangeListener(new vn0(this, oj2Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(cm.O(1.0f));
        nj2 nj2Var = new nj2(oj2Var, (byte) 2);
        i83 i83Var = i83.h;
        this.Q = new hn(1.0f, nj2Var, 0L, 180L, i83Var);
        this.K = new hn(new nj2(oj2Var, (byte) 2), 320L, i83Var, 0);
        this.J = new hn(new nj2(oj2Var, (byte) 2), 320L, i83Var, 0);
        x9d x9dVar = new x9d(oj2Var, oj2Var);
        this.I = x9dVar;
        x9dVar.y = -1;
        r75.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(cm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(cm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, cm.M(48.0f), cm.M(48.0f), new int[]{16777215, j6c.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-cm.M(10.0f), 0.0f, cm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        v61 v61Var = new v61(oj2Var);
        this.Y = v61Var;
        v61Var.f = new w9d(this, (byte) 0);
        this.w0 = new hn(1.0f, new nj2(oj2Var, (byte) 2), 0L, 400L, i83Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            j7b j7bVar = new j7b(new ns4(this.C));
            this.F = j7bVar;
            k7b k7bVar = new k7b(f);
            k7bVar.a(0.55f);
            k7bVar.b(280.0f);
            j7bVar.m = k7bVar;
            this.F.f(0.001f);
            this.F.b(new u9d(this, (byte) 0));
        }
        this.F.c(f);
    }

    @Override
    public final void b(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aad.b(android.graphics.Canvas):void");
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final float f(int i) {
        return cm.M(11.0f) + i;
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        nj2 nj2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        v61 v61Var = this.Y;
        oj2 oj2Var = this.a;
        int i = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            z9d z9dVar = this.m;
            if (z9dVar != null && z9dVar.n) {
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
                    v61Var.c(false);
                    if (oj2Var.getParent() != null) {
                        oj2Var.getParent().requestDisallowInterceptTouchEvent(true);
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
                    float f3 = 0.013962634f / cm.p;
                    this.A = nk4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = nk4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    oj2Var.invalidate();
                    return true;
                }
            }
            r();
            return true;
        }
        float M = cm.M(4.0f);
        if (x >= M && x <= getWidth() - M && y >= M && y <= cm.M(140.0f) - M) {
            z = true;
        } else {
            z = false;
        }
        y2c y2cVar = this.q0;
        ArrayList arrayList = this.c;
        if (y2cVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - cm.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((b7b) obj).getBounds().contains((int) width, (int) M2)) {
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
            v61Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                v61Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z5 = this.r0;
            if (motionEvent.getAction() == 1 && z5 && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.r0 = false;
            v61Var.c(false);
            if (z4 && z2) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    y2c y2cVar2 = this.q0;
                    y2cVar2.p(m14.m(tL_messageActionGramTransfer2.comment, y2cVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    oj2Var.requestLayout();
                    oj2Var.invalidate();
                    return z5;
                }
            }
            if (z4 && (nj2Var = this.s0) != null) {
                nj2Var.run();
            }
            return z5;
        }
        return this.r0;
    }

    @Override
    public final float getHeight() {
        if (this.q0 == null) {
            return cm.M(140.0f);
        }
        return cm.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override
    public final float getWidth() {
        return cm.M(206.0f);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        return cm.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, cm.M(20.0f), cm.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, cm.M(20.0f), cm.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        oj2 oj2Var = this.a;
        if (oj2Var.isShown()) {
            cm.Z3(oj2Var);
        }
        j7b j7bVar = this.Z;
        if (j7bVar != null) {
            j7bVar.d();
        }
        j7b j7bVar2 = new j7b(new ns4(this.a0));
        this.Z = j7bVar2;
        k7b k7bVar = new k7b(1.0f);
        k7bVar.a(0.55f);
        k7bVar.b(280.0f);
        j7bVar2.m = k7bVar;
        this.Z.f(0.001f);
        j7b j7bVar3 = this.Z;
        j7bVar3.a = -3.0f;
        j7bVar3.b(new u9d(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, cm.M(4.0f) * this.c0);
        v61 v61Var = this.Y;
        canvas.scale(cyb.A(this.c0, 0.012f, 1.0f, v61Var.a(0.025f) * this.a0), cyb.B(this.c0, 0.04f, 1.0f, v61Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + cm.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        y9d y9dVar = new y9d(this, this.b);
        this.d0 = y9dVar;
        y9dVar.h(4969977, j6c.p1(0.125f, -11807239), 4969977, j6c.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(cm.O(2.0f));
        y9d y9dVar2 = this.d0;
        y9dVar2.t = 2.0f;
        y9dVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            hn hnVar = this.K;
            if (hnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            hnVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            jp1 jp1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (jp1Var != null) {
                cm.g3(jp1Var, 1L);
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
            this.Q.e(true, 0.0f);
        } else if (this.E && this.h0) {
            this.P = SystemClock.elapsedRealtime();
        }
        this.E = z;
        z9d z9dVar = this.m;
        if (z9dVar != null) {
            if (!z) {
                f = 1.0f;
            }
            z9dVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        oj2 oj2Var = this.a;
        if (oj2Var.getParent() != null) {
            oj2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(i83.h);
        this.G.addUpdateListener(new m02(this, (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d), (byte) 10));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            oj2 oj2Var = this.a;
            if (oj2Var.getParent() != null) {
                oj2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        j7b j7bVar = this.F;
        if (j7bVar != null) {
            j7bVar.d();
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
        z9d z9dVar = this.m;
        if (z9dVar != null) {
            z9dVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        j7b j7bVar = this.b0;
        if (j7bVar != null) {
            j7bVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        oj2 oj2Var = this.a;
        oj2Var.invalidate();
        if (oj2Var.getParent() instanceof View) {
            ((View) oj2Var.getParent()).invalidate();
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
            ((b7b) obj).invalidateSelf();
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
        z9d z9dVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        z9dVar.r = f;
        z9dVar.s = f2;
        z9dVar.w = z2;
        z9dVar.x = z;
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

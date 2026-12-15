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
public final class dzc implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public jza F;
    public ValueAnimator G;
    public boolean H;
    public final azc I;
    public final gn J;
    public final gn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final gn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final e61 Y;
    public jza Z;
    public final li2 a;
    public float a0;
    public final rxb b;
    public jza b0;
    public float c0;
    public bzc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final n1d k;
    public oo1 k0;
    public final ab9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public czc m;
    public boolean m0;
    public boolean n;
    public mub n0;
    public boolean o;
    public mub o0;
    public float p;
    public mub p0;
    public float q;
    public mub q0;
    public float r;
    public boolean r0;
    public float s;
    public ki2 s0;
    public float t;
    public int t0;
    public final tl u0;
    public long v;
    public int v0;
    public final gn w0;
    public final yyc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final l4d u = new l4d();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public dzc(li2 li2Var, rxb rxbVar) {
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
        this.u0 = new tl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = li2Var;
        this.b = rxbVar;
        this.i = li2Var.getResources().getDrawable(2131232841).mutate();
        Context context = li2Var.getContext();
        n1d n1dVar = n1d.H;
        if (n1dVar == null) {
            n1dVar = new n1d(context.getApplicationContext());
            n1d.H = n1dVar;
        }
        this.k = n1dVar;
        ab9 ab9Var = new ab9(2131624355, bm.M(42.0f), bm.M(42.0f), false, null);
        this.l = ab9Var;
        ab9Var.N(li2Var);
        ab9Var.G(0);
        li2Var.addOnAttachStateChangeListener(new en0(this, li2Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(bm.O(1.0f));
        ki2 ki2Var = new ki2(li2Var, (byte) 2);
        f73 f73Var = f73.h;
        this.Q = new gn(1.0f, ki2Var, 0L, 180L, f73Var);
        this.K = new gn(new ki2(li2Var, (byte) 2), 320L, f73Var, 0);
        this.J = new gn(new ki2(li2Var, (byte) 2), 320L, f73Var, 0);
        azc azcVar = new azc(li2Var, li2Var);
        this.I = azcVar;
        azcVar.y = -1;
        k35.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(bm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, bm.M(48.0f), bm.M(48.0f), new int[]{16777215, vxb.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-bm.M(10.0f), 0.0f, bm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        e61 e61Var = new e61(li2Var);
        this.Y = e61Var;
        e61Var.f = new zyc(this, (byte) 0);
        this.w0 = new gn(1.0f, new ki2(li2Var, (byte) 2), 0L, 400L, f73Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            jza jzaVar = new jza(new so4(this.C));
            this.F = jzaVar;
            kza kzaVar = new kza(f);
            kzaVar.a(0.55f);
            kzaVar.b(280.0f);
            jzaVar.m = kzaVar;
            this.F.f(0.001f);
            this.F.b(new xyc(this, (byte) 0));
        }
        this.F.c(f);
    }

    @Override
    public final void b(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dzc.b(android.graphics.Canvas):void");
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final float f(int i) {
        return bm.M(11.0f) + i;
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ki2 ki2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        e61 e61Var = this.Y;
        li2 li2Var = this.a;
        int i = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            czc czcVar = this.m;
            if (czcVar != null && czcVar.n) {
                if (this.w.contains((int) x2, (int) y2)) {
                    if (!this.D && this.C <= 1.001f) {
                        this.A = p();
                        this.B = this.k.F * 0.14f;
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
                    e61Var.c(false);
                    if (li2Var.getParent() != null) {
                        li2Var.getParent().requestDisallowInterceptTouchEvent(true);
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
                    float f3 = 0.013962634f / bm.p;
                    this.A = go4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = go4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    li2Var.invalidate();
                    return true;
                }
            }
            r();
            return true;
        }
        float M = bm.M(4.0f);
        if (x >= M && x <= getWidth() - M && y >= M && y <= bm.M(140.0f) - M) {
            z = true;
        } else {
            z = false;
        }
        mub mubVar = this.q0;
        ArrayList arrayList = this.c;
        if (mubVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - bm.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((zya) obj).getBounds().contains((int) width, (int) M2)) {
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
            e61Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                e61Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z5 = this.r0;
            if (motionEvent.getAction() == 1 && z5 && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.r0 = false;
            e61Var.c(false);
            if (z4 && z2) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    mub mubVar2 = this.q0;
                    mubVar2.p(oy3.m(tL_messageActionGramTransfer2.comment, mubVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    li2Var.requestLayout();
                    li2Var.invalidate();
                    return z5;
                }
            }
            if (z4 && (ki2Var = this.s0) != null) {
                ki2Var.run();
            }
            return z5;
        }
        return this.r0;
    }

    @Override
    public final float getHeight() {
        if (this.q0 == null) {
            return bm.M(140.0f);
        }
        return bm.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override
    public final float getWidth() {
        return bm.M(206.0f);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        return bm.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        li2 li2Var = this.a;
        if (li2Var.isShown()) {
            bm.Z3(li2Var);
        }
        jza jzaVar = this.Z;
        if (jzaVar != null) {
            jzaVar.d();
        }
        jza jzaVar2 = new jza(new so4(this.a0));
        this.Z = jzaVar2;
        kza kzaVar = new kza(1.0f);
        kzaVar.a(0.55f);
        kzaVar.b(280.0f);
        jzaVar2.m = kzaVar;
        this.Z.f(0.001f);
        jza jzaVar3 = this.Z;
        jzaVar3.a = -3.0f;
        jzaVar3.b(new xyc(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, bm.M(4.0f) * this.c0);
        e61 e61Var = this.Y;
        canvas.scale(c4c.f(this.c0, 0.012f, 1.0f, e61Var.a(0.025f) * this.a0), c4c.z(this.c0, 0.04f, 1.0f, e61Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + bm.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        bzc bzcVar = new bzc(this, this.b);
        this.d0 = bzcVar;
        bzcVar.h(4969977, vxb.p1(0.125f, -11807239), 4969977, vxb.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(bm.O(2.0f));
        bzc bzcVar2 = this.d0;
        bzcVar2.t = 2.0f;
        bzcVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            gn gnVar = this.K;
            if (gnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            gnVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            oo1 oo1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (oo1Var != null) {
                bm.g3(oo1Var, 1L);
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
        return (this.k.E * 0.14f) + ((float) (((uptimeMillis / 1000.0d) * 0.5961171984672546d) % 6.283185307179586d)) + this.r;
    }

    public final void q(boolean z) {
        float f = 0.0f;
        if (z) {
            this.Q.e(true, 0.0f);
        } else if (this.E && this.h0) {
            this.P = SystemClock.elapsedRealtime();
        }
        this.E = z;
        czc czcVar = this.m;
        if (czcVar != null) {
            if (!z) {
                f = 1.0f;
            }
            czcVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        li2 li2Var = this.a;
        if (li2Var.getParent() != null) {
            li2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(f73.h);
        this.G.addUpdateListener(new nz1(this, (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d), (byte) 9));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            li2 li2Var = this.a;
            if (li2Var.getParent() != null) {
                li2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        jza jzaVar = this.F;
        if (jzaVar != null) {
            jzaVar.d();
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
        czc czcVar = this.m;
        if (czcVar != null) {
            czcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        jza jzaVar = this.b0;
        if (jzaVar != null) {
            jzaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        li2 li2Var = this.a;
        li2Var.invalidate();
        if (li2Var.getParent() instanceof View) {
            ((View) li2Var.getParent()).invalidate();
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
            ((zya) obj).invalidateSelf();
        }
    }

    public final void v() {
        boolean z;
        if (this.m == null) {
            return;
        }
        if (this.x == -1 && !this.D) {
            this.A = p();
            this.B = this.k.F * 0.14f;
        }
        boolean z2 = true;
        if (this.x == -1 && !this.D && this.C <= 1.001f) {
            z = false;
        } else {
            z = true;
        }
        czc czcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        czcVar.r = f;
        czcVar.s = f2;
        czcVar.w = z2;
        czcVar.x = z;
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
    public final void e(Canvas canvas) {
    }

    @Override
    public final void h() {
    }
}

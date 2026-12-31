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
public final class dyf implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public ata F;
    public ValueAnimator G;
    public boolean H;
    public final ayf I;
    public final un J;
    public final un K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final un Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final a61 Y;
    public ata Z;
    public final kg2 a;
    public float a0;
    public final wue b;
    public ata b0;
    public float c0;
    public byf d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final k0g k;
    public zn1 k0;
    public final a79 l;
    public xbc l0;
    public cyf m;
    public boolean m0;
    public boolean n;
    public ore n0;
    public boolean o;
    public ore o0;
    public float p;
    public ore p0;
    public float q;
    public ore q0;
    public float r;
    public boolean r0;
    public float s;
    public jg2 s0;
    public float t;
    public int t0;
    public final hm u0;
    public long v;
    public int v0;
    public final un w0;
    public final yxf x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final g3g u = new g3g();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public dyf(kg2 kg2Var, wue wueVar) {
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
        this.u0 = new hm(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = kg2Var;
        this.b = wueVar;
        this.i = kg2Var.getResources().getDrawable(2131232846).mutate();
        Context context = kg2Var.getContext();
        k0g k0gVar = k0g.K;
        if (k0gVar == null) {
            k0gVar = new k0g(context.getApplicationContext());
            k0g.K = k0gVar;
        }
        this.k = k0gVar;
        a79 a79Var = new a79(2131624372, pm.M(42.0f), pm.M(42.0f), false, null);
        this.l = a79Var;
        a79Var.N(kg2Var);
        a79Var.G(0);
        kg2Var.addOnAttachStateChangeListener(new pn0(this, kg2Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(pm.O(1.0f));
        jg2 jg2Var = new jg2(kg2Var, (byte) 2);
        t43 t43Var = t43.h;
        this.Q = new un(1.0f, jg2Var, 0L, 180L, t43Var);
        this.K = new un(new jg2(kg2Var, (byte) 2), 320L, t43Var, 0);
        this.J = new un(new jg2(kg2Var, (byte) 2), 320L, t43Var, 0);
        ayf ayfVar = new ayf(kg2Var, kg2Var);
        this.I = ayfVar;
        ayfVar.y = -1;
        a25.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(pm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(pm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, pm.M(48.0f), pm.M(48.0f), new int[]{16777215, ave.q1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-pm.M(10.0f), 0.0f, pm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        a61 a61Var = new a61(kg2Var);
        this.Y = a61Var;
        a61Var.f = new zxf(this, (byte) 0);
        this.w0 = new un(1.0f, new jg2(kg2Var, (byte) 2), 0L, 400L, t43Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            ata ataVar = new ata(new dn4(this.C));
            this.F = ataVar;
            bta btaVar = new bta(f);
            btaVar.a(0.55f);
            btaVar.b(280.0f);
            ataVar.m = btaVar;
            this.F.f(0.001f);
            this.F.b(new xxf(this, (byte) 0));
        }
        this.F.c(f);
    }

    @Override
    public final void b(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dyf.b(android.graphics.Canvas):void");
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final float f(int i) {
        return pm.M(11.0f) + i;
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        jg2 jg2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        a61 a61Var = this.Y;
        kg2 kg2Var = this.a;
        int i = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            cyf cyfVar = this.m;
            if (cyfVar != null && cyfVar.n) {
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
                    a61Var.c(false);
                    if (kg2Var.getParent() != null) {
                        kg2Var.getParent().requestDisallowInterceptTouchEvent(true);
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
                    float f3 = 0.013962634f / pm.p;
                    this.A = of4.A(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = of4.A(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    kg2Var.invalidate();
                    return true;
                }
            }
            r();
            return true;
        }
        float M = pm.M(4.0f);
        if (x >= M && x <= getWidth() - M && y >= M && y <= pm.M(140.0f) - M) {
            z = true;
        } else {
            z = false;
        }
        ore oreVar = this.q0;
        ArrayList arrayList = this.c;
        if (oreVar != null) {
            xbc xbcVar = this.l0;
            if ((xbcVar.comment_encrypted || xbcVar.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - pm.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((ssa) obj).getBounds().contains((int) width, (int) M2)) {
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
            a61Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                a61Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z5 = this.r0;
            if (motionEvent.getAction() == 1 && z5 && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.r0 = false;
            a61Var.c(false);
            if (z4 && z2) {
                xbc xbcVar2 = this.l0;
                if (xbcVar2.comment_encrypted_preparing) {
                    this.m0 = true;
                    ore oreVar2 = this.q0;
                    oreVar2.p(wx3.m(xbcVar2.comment, oreVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    kg2Var.requestLayout();
                    kg2Var.invalidate();
                    return z5;
                }
            }
            if (z4 && (jg2Var = this.s0) != null) {
                jg2Var.run();
            }
            return z5;
        }
        return this.r0;
    }

    @Override
    public final float getHeight() {
        if (this.q0 == null) {
            return pm.M(140.0f);
        }
        return pm.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override
    public final float getWidth() {
        return pm.M(206.0f);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        return pm.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, pm.M(20.0f), pm.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, pm.M(20.0f), pm.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        kg2 kg2Var = this.a;
        if (kg2Var.isShown()) {
            pm.c4(kg2Var);
        }
        ata ataVar = this.Z;
        if (ataVar != null) {
            ataVar.d();
        }
        ata ataVar2 = new ata(new dn4(this.a0));
        this.Z = ataVar2;
        bta btaVar = new bta(1.0f);
        btaVar.a(0.55f);
        btaVar.b(280.0f);
        ataVar2.m = btaVar;
        this.Z.f(0.001f);
        ata ataVar3 = this.Z;
        ataVar3.a = -3.0f;
        ataVar3.b(new xxf(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, pm.M(4.0f) * this.c0);
        a61 a61Var = this.Y;
        canvas.scale(loa.A(this.c0, 0.012f, 1.0f, a61Var.a(0.025f) * this.a0), loa.B(this.c0, 0.04f, 1.0f, a61Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + pm.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        byf byfVar = new byf(this, this.b);
        this.d0 = byfVar;
        byfVar.g(4969977, ave.q1(0.125f, -11807239), 4969977, ave.q1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(pm.O(2.0f));
        byf byfVar2 = this.d0;
        byfVar2.t = 2.0f;
        byfVar2.l(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            un unVar = this.K;
            if (unVar.i) {
                this.M = false;
                this.N = 0L;
            }
            unVar.f(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            zn1 zn1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (zn1Var != null) {
                pm.i3(zn1Var, 1L);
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
        cyf cyfVar = this.m;
        if (cyfVar != null) {
            if (!z) {
                f = 1.0f;
            }
            cyfVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        kg2 kg2Var = this.a;
        if (kg2Var.getParent() != null) {
            kg2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(t43.h);
        this.G.addUpdateListener(new hy1(this, (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d), (byte) 10));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            kg2 kg2Var = this.a;
            if (kg2Var.getParent() != null) {
                kg2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        ata ataVar = this.F;
        if (ataVar != null) {
            ataVar.d();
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
        cyf cyfVar = this.m;
        if (cyfVar != null) {
            cyfVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        ata ataVar = this.b0;
        if (ataVar != null) {
            ataVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        kg2 kg2Var = this.a;
        kg2Var.invalidate();
        if (kg2Var.getParent() instanceof View) {
            ((View) kg2Var.getParent()).invalidate();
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
            ((ssa) obj).invalidateSelf();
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
        cyf cyfVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        cyfVar.r = f;
        cyfVar.s = f2;
        cyfVar.w = z2;
        cyfVar.x = z;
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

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
public final class mcd implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public g9b F;
    public ValueAnimator G;
    public boolean H;
    public final jcd I;
    public final io J;
    public final io K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final io Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final v71 Y;
    public g9b Z;
    public final sk2 a;
    public float a0;
    public final h8c b;
    public g9b b0;
    public float c0;
    public kcd d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final xed k;
    public hq1 k0;
    public final vj9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public lcd m;
    public boolean m0;
    public boolean n;
    public z4c n0;
    public boolean o;
    public z4c o0;
    public float p;
    public z4c p0;
    public float q;
    public z4c q0;
    public float r;
    public boolean r0;
    public float s;
    public rk2 s0;
    public float t;
    public int t0;
    public final um u0;
    public long v;
    public int v0;
    public final io w0;
    public final hcd x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final vhd u = new vhd();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public mcd(sk2 sk2Var, h8c h8cVar) {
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
        this.u0 = new um(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = sk2Var;
        this.b = h8cVar;
        this.i = sk2Var.getResources().getDrawable(2131232846).mutate();
        Context context = sk2Var.getContext();
        xed xedVar = xed.K;
        if (xedVar == null) {
            xedVar = new xed(context.getApplicationContext());
            xed.K = xedVar;
        }
        this.k = xedVar;
        vj9 vj9Var = new vj9(2131624372, cn.M(42.0f), cn.M(42.0f), false, null);
        this.l = vj9Var;
        vj9Var.N(sk2Var);
        vj9Var.G(0);
        sk2Var.addOnAttachStateChangeListener(new vo0(this, sk2Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(cn.O(1.0f));
        rk2 rk2Var = new rk2(sk2Var, (byte) 2);
        m93 m93Var = m93.h;
        this.Q = new io(1.0f, rk2Var, 0L, 180L, m93Var);
        this.K = new io(new rk2(sk2Var, (byte) 2), 320L, m93Var, 0);
        this.J = new io(new rk2(sk2Var, (byte) 2), 320L, m93Var, 0);
        jcd jcdVar = new jcd(sk2Var, sk2Var);
        this.I = jcdVar;
        jcdVar.y = -1;
        z85.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(cn.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(cn.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, cn.M(48.0f), cn.M(48.0f), new int[]{16777215, l8c.q1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-cn.M(10.0f), 0.0f, cn.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        v71 v71Var = new v71(sk2Var);
        this.Y = v71Var;
        v71Var.f = new icd(this, (byte) 0);
        this.w0 = new io(1.0f, new rk2(sk2Var, (byte) 2), 0L, 400L, m93Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            g9b g9bVar = new g9b(new tt4(this.C));
            this.F = g9bVar;
            h9b h9bVar = new h9b(f);
            h9bVar.a(0.55f);
            h9bVar.b(280.0f);
            g9bVar.m = h9bVar;
            this.F.f(0.001f);
            this.F.b(new gcd(this, (byte) 0));
        }
        this.F.c(f);
    }

    @Override
    public final void b(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mcd.b(android.graphics.Canvas):void");
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final float f(int i) {
        return cn.M(11.0f) + i;
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        rk2 rk2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        v71 v71Var = this.Y;
        sk2 sk2Var = this.a;
        int i = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            lcd lcdVar = this.m;
            if (lcdVar != null && lcdVar.n) {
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
                    v71Var.c(false);
                    if (sk2Var.getParent() != null) {
                        sk2Var.getParent().requestDisallowInterceptTouchEvent(true);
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
                    float f3 = 0.013962634f / cn.p;
                    this.A = rl4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = rl4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    sk2Var.invalidate();
                    return true;
                }
            }
            r();
            return true;
        }
        float M = cn.M(4.0f);
        if (x >= M && x <= getWidth() - M && y >= M && y <= cn.M(140.0f) - M) {
            z = true;
        } else {
            z = false;
        }
        z4c z4cVar = this.q0;
        ArrayList arrayList = this.c;
        if (z4cVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - cn.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((y8b) obj).getBounds().contains((int) width, (int) M2)) {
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
            v71Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                v71Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z5 = this.r0;
            if (motionEvent.getAction() == 1 && z5 && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.r0 = false;
            v71Var.c(false);
            if (z4 && z2) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    z4c z4cVar2 = this.q0;
                    z4cVar2.p(u24.m(tL_messageActionGramTransfer2.comment, z4cVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    sk2Var.requestLayout();
                    sk2Var.invalidate();
                    return z5;
                }
            }
            if (z4 && (rk2Var = this.s0) != null) {
                rk2Var.run();
            }
            return z5;
        }
        return this.r0;
    }

    @Override
    public final float getHeight() {
        if (this.q0 == null) {
            return cn.M(140.0f);
        }
        return cn.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override
    public final float getWidth() {
        return cn.M(206.0f);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        return cn.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        sk2 sk2Var = this.a;
        if (sk2Var.isShown()) {
            cn.b4(sk2Var);
        }
        g9b g9bVar = this.Z;
        if (g9bVar != null) {
            g9bVar.d();
        }
        g9b g9bVar2 = new g9b(new tt4(this.a0));
        this.Z = g9bVar2;
        h9b h9bVar = new h9b(1.0f);
        h9bVar.a(0.55f);
        h9bVar.b(280.0f);
        g9bVar2.m = h9bVar;
        this.Z.f(0.001f);
        g9b g9bVar3 = this.Z;
        g9bVar3.a = -3.0f;
        g9bVar3.b(new gcd(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, cn.M(4.0f) * this.c0);
        v71 v71Var = this.Y;
        canvas.scale(xyb.A(this.c0, 0.012f, 1.0f, v71Var.a(0.025f) * this.a0), xyb.B(this.c0, 0.04f, 1.0f, v71Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + cn.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        kcd kcdVar = new kcd(this, this.b);
        this.d0 = kcdVar;
        kcdVar.h(4969977, l8c.q1(0.125f, -11807239), 4969977, l8c.q1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(cn.O(2.0f));
        kcd kcdVar2 = this.d0;
        kcdVar2.t = 2.0f;
        kcdVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            io ioVar = this.K;
            if (ioVar.i) {
                this.M = false;
                this.N = 0L;
            }
            ioVar.f(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            hq1 hq1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (hq1Var != null) {
                cn.h3(hq1Var, 1L);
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
        lcd lcdVar = this.m;
        if (lcdVar != null) {
            if (!z) {
                f = 1.0f;
            }
            lcdVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        sk2 sk2Var = this.a;
        if (sk2Var.getParent() != null) {
            sk2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(m93.h);
        this.G.addUpdateListener(new k12(this, (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d), (byte) 10));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            sk2 sk2Var = this.a;
            if (sk2Var.getParent() != null) {
                sk2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        g9b g9bVar = this.F;
        if (g9bVar != null) {
            g9bVar.d();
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
        lcd lcdVar = this.m;
        if (lcdVar != null) {
            lcdVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        g9b g9bVar = this.b0;
        if (g9bVar != null) {
            g9bVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        sk2 sk2Var = this.a;
        sk2Var.invalidate();
        if (sk2Var.getParent() instanceof View) {
            ((View) sk2Var.getParent()).invalidate();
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
            ((y8b) obj).invalidateSelf();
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
        lcd lcdVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        lcdVar.r = f;
        lcdVar.s = f2;
        lcdVar.w = z2;
        lcdVar.x = z;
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

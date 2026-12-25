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
public final class cbd implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public h8b F;
    public ValueAnimator G;
    public boolean H;
    public final zad I;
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
    public final t71 Y;
    public h8b Z;
    public final qk2 a;
    public float a0;
    public final z6c b;
    public h8b b0;
    public float c0;
    public abd d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final mdd k;
    public fq1 k0;
    public final vi9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public bbd m;
    public boolean m0;
    public boolean n;
    public t3c n0;
    public boolean o;
    public t3c o0;
    public float p;
    public t3c p0;
    public float q;
    public t3c q0;
    public float r;
    public boolean r0;
    public float s;
    public pk2 s0;
    public float t;
    public int t0;
    public final um u0;
    public long v;
    public int v0;
    public final io w0;
    public final xad x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final mgd u = new mgd();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public cbd(qk2 qk2Var, z6c z6cVar) {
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
        this.a = qk2Var;
        this.b = z6cVar;
        this.i = qk2Var.getResources().getDrawable(2131232846).mutate();
        Context context = qk2Var.getContext();
        mdd mddVar = mdd.K;
        if (mddVar == null) {
            mddVar = new mdd(context.getApplicationContext());
            mdd.K = mddVar;
        }
        this.k = mddVar;
        vi9 vi9Var = new vi9(2131624372, cn.M(42.0f), cn.M(42.0f), false, null);
        this.l = vi9Var;
        vi9Var.N(qk2Var);
        vi9Var.G(0);
        qk2Var.addOnAttachStateChangeListener(new uo0(this, qk2Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(cn.O(1.0f));
        pk2 pk2Var = new pk2(qk2Var, (byte) 2);
        k93 k93Var = k93.h;
        this.Q = new io(1.0f, pk2Var, 0L, 180L, k93Var);
        this.K = new io(new pk2(qk2Var, (byte) 2), 320L, k93Var, 0);
        this.J = new io(new pk2(qk2Var, (byte) 2), 320L, k93Var, 0);
        zad zadVar = new zad(qk2Var, qk2Var);
        this.I = zadVar;
        zadVar.y = -1;
        y85.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(cn.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(cn.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, cn.M(48.0f), cn.M(48.0f), new int[]{16777215, d7c.q1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-cn.M(10.0f), 0.0f, cn.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        t71 t71Var = new t71(qk2Var);
        this.Y = t71Var;
        t71Var.f = new yad(this, (byte) 0);
        this.w0 = new io(1.0f, new pk2(qk2Var, (byte) 2), 0L, 400L, k93Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            h8b h8bVar = new h8b(new rt4(this.C));
            this.F = h8bVar;
            i8b i8bVar = new i8b(f);
            i8bVar.a(0.55f);
            i8bVar.b(280.0f);
            h8bVar.m = i8bVar;
            this.F.f(0.001f);
            this.F.b(new wad(this, (byte) 0));
        }
        this.F.c(f);
    }

    @Override
    public final void b(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cbd.b(android.graphics.Canvas):void");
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
        pk2 pk2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        t71 t71Var = this.Y;
        qk2 qk2Var = this.a;
        int i = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            bbd bbdVar = this.m;
            if (bbdVar != null && bbdVar.n) {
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
                    t71Var.c(false);
                    if (qk2Var.getParent() != null) {
                        qk2Var.getParent().requestDisallowInterceptTouchEvent(true);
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
                    this.A = pl4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = pl4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    qk2Var.invalidate();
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
        t3c t3cVar = this.q0;
        ArrayList arrayList = this.c;
        if (t3cVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - cn.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((z7b) obj).getBounds().contains((int) width, (int) M2)) {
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
            t71Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                t71Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z5 = this.r0;
            if (motionEvent.getAction() == 1 && z5 && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.r0 = false;
            t71Var.c(false);
            if (z4 && z2) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    t3c t3cVar2 = this.q0;
                    t3cVar2.p(s24.m(tL_messageActionGramTransfer2.comment, t3cVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    qk2Var.requestLayout();
                    qk2Var.invalidate();
                    return z5;
                }
            }
            if (z4 && (pk2Var = this.s0) != null) {
                pk2Var.run();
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
        qk2 qk2Var = this.a;
        if (qk2Var.isShown()) {
            cn.b4(qk2Var);
        }
        h8b h8bVar = this.Z;
        if (h8bVar != null) {
            h8bVar.d();
        }
        h8b h8bVar2 = new h8b(new rt4(this.a0));
        this.Z = h8bVar2;
        i8b i8bVar = new i8b(1.0f);
        i8bVar.a(0.55f);
        i8bVar.b(280.0f);
        h8bVar2.m = i8bVar;
        this.Z.f(0.001f);
        h8b h8bVar3 = this.Z;
        h8bVar3.a = -3.0f;
        h8bVar3.b(new wad(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, cn.M(4.0f) * this.c0);
        t71 t71Var = this.Y;
        canvas.scale(bxb.A(this.c0, 0.012f, 1.0f, t71Var.a(0.025f) * this.a0), bxb.B(this.c0, 0.04f, 1.0f, t71Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + cn.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        abd abdVar = new abd(this, this.b);
        this.d0 = abdVar;
        abdVar.h(4969977, d7c.q1(0.125f, -11807239), 4969977, d7c.q1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(cn.O(2.0f));
        abd abdVar2 = this.d0;
        abdVar2.t = 2.0f;
        abdVar2.m(this.h);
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
            fq1 fq1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (fq1Var != null) {
                cn.h3(fq1Var, 1L);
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
        bbd bbdVar = this.m;
        if (bbdVar != null) {
            if (!z) {
                f = 1.0f;
            }
            bbdVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        qk2 qk2Var = this.a;
        if (qk2Var.getParent() != null) {
            qk2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(k93.h);
        this.G.addUpdateListener(new i12(this, (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d), (byte) 9));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            qk2 qk2Var = this.a;
            if (qk2Var.getParent() != null) {
                qk2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        h8b h8bVar = this.F;
        if (h8bVar != null) {
            h8bVar.d();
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
        bbd bbdVar = this.m;
        if (bbdVar != null) {
            bbdVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        h8b h8bVar = this.b0;
        if (h8bVar != null) {
            h8bVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        qk2 qk2Var = this.a;
        qk2Var.invalidate();
        if (qk2Var.getParent() instanceof View) {
            ((View) qk2Var.getParent()).invalidate();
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
            ((z7b) obj).invalidateSelf();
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
        bbd bbdVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        bbdVar.r = f;
        bbdVar.s = f2;
        bbdVar.w = z2;
        bbdVar.x = z;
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

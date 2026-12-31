package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class vd5 extends FrameLayout implements tue, mf5 {
    public int H;
    public final TextPaint I;
    public final aj1 J;
    public float K;
    public boolean L;
    public nf5 M;
    public final uf5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final wd5 T;
    public final nd0 a;
    public s8d b;
    public iqb c;
    public final wf0 d;
    public long e;
    public fd2 f;
    public xyb h;
    public final Paint n;
    public final Paint r;
    public float s;
    public qe5 w;
    public String x;
    public String y;

    public vd5(wd5 wd5Var, Context context) {
        super(context);
        this.T = wd5Var;
        nd0 nd0Var = new nd0((wue) null);
        this.a = nd0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new uf5(pm.M(26.0f), pm.M(29.0f));
        nd0Var.s((int) (pm.M(18.0f) / 1.15f));
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.setRoundRadius(pm.M(20.0f));
        addView(wf0Var, g2i.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(ave.v0(null, ave.ch, false));
        paint2.setColor(ave.v0(null, ave.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pm.M(2.0f));
        textPaint.setColor(-1);
        aj1 aj1Var = new aj1((byte) 3, context, this);
        this.J = aj1Var;
        aj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(aj1Var, g2i.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        wd5 wd5Var = this.T;
        rd5 rd5Var = wd5Var.r;
        if (!rd5Var.L) {
            qe5 qe5Var = this.w;
            if (z) {
                if (qe5Var == null) {
                    this.w = qe5.c(wd5Var.h, wd5Var.n, null, this, null, this.f, wd5Var.c, rd5Var);
                    return;
                }
                return;
            }
            if (qe5Var != null) {
                qe5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = qp8.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, pm.M(22.0f) + E, pm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, pm.M(53.0f));
            aj1 aj1Var = this.J;
            if (aj1Var.getDrawable() != null) {
                aj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                aj1Var.draw(canvas);
                aj1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qe5 qe5Var = this.w;
        if (qe5Var != null && !qe5Var.b && !qe5Var.r && qe5Var.w && qe5Var.a.d.c.S && qe5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = pm.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), this.n);
            d(canvas);
        }
        wf0 wf0Var = this.d;
        float x = wf0Var.getX() + (wf0Var.getMeasuredWidth() / 2);
        float y = wf0Var.getY() + (wf0Var.getMeasuredHeight() / 2);
        uf5 uf5Var = this.N;
        uf5Var.f();
        uf5Var.a(canvas, x, y, this);
        float M = pm.M(46.0f) / pm.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        wf0Var.setScaleX(uf5Var.b() * f2);
        wf0Var.setScaleY(uf5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(fd2 fd2Var, xyb xybVar) {
        boolean z;
        float f;
        this.f = fd2Var;
        this.h = xybVar;
        long j = this.e;
        long G1 = z77.G1(xybVar.peer);
        this.e = G1;
        int i = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
        wd5 wd5Var = this.T;
        int i2 = wd5Var.d;
        wf0 wf0Var = this.d;
        nd0 nd0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            s8d b2 = gg7.w1(l5.a(i2).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            nd0Var.p(b2);
            this.y = iif.k(this.b, true);
            wf0Var.getImageReceiver().d = i2;
            wf0Var.n(tq5.l(zhf.w0, 1, this.b), "50_50", nd0Var, this.b);
        } else {
            iqb O0 = gg7.w1(l5.a(i2).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            nd0Var.o(O0);
            iqb iqbVar = this.c;
            if (iqbVar != null) {
                this.y = iqbVar.title;
                wf0Var.getImageReceiver().d = i2;
                wf0Var.n(tq5.a(1, this.c), "50_50", nd0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        dc5 dc5Var = wd5Var.n;
        if (fd2Var == null) {
            if (dc5Var.d != z77.G1(xybVar.peer)) {
                z2 = false;
            }
            this.L = z2;
            z3 = z2;
        } else {
            fd2 fd2Var2 = dc5Var.e;
            if (fd2Var2 != null) {
                z3 = fd2Var2.equals(fd2Var);
                this.L = z3;
            } else {
                this.L = false;
            }
        }
        if (!z) {
            if (z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            setSelectedProgress(f);
        }
        nf5 nf5Var = this.M;
        if (nf5Var != null) {
            nf5Var.h = xybVar;
            nf5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd5.f(boolean):void");
    }

    public wf0 getAvatarImageView() {
        return this.d;
    }

    public xyb getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public qe5 getRenderer() {
        return this.w;
    }

    public fd2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        qe5 qe5Var = this.w;
        if (qe5Var != null) {
            qe5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override
    public final void onAttachedToWindow() {
        nf5 nf5Var;
        super.onAttachedToWindow();
        wd5 wd5Var = this.T;
        rd5 rd5Var = wd5Var.r;
        if (wd5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (rd5Var.k4.size() > 0) {
            nf5Var = (nf5) of4.o(1, rd5Var.k4);
            this.M = nf5Var;
        } else {
            nf5Var = new nf5();
            this.M = nf5Var;
        }
        nf5Var.g = this;
        nf5Var.c = this.J;
        nf5Var.c(false);
        nf5 nf5Var2 = this.M;
        nf5Var2.h = this.h;
        nf5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        uf5 uf5Var = this.N;
        uf5Var.e(this, z);
        if (!this.M.e) {
            uf5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        nf5 nf5Var = this.M;
        if (nf5Var != null) {
            this.T.r.k4.add(nf5Var);
            nf5 nf5Var2 = this.M;
            nf5Var2.c = null;
            nf5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.I;
        textPaint.setTextSize(pm.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(pm.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        nf5 nf5Var = this.M;
        if (nf5Var != null) {
            nf5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            wf0 wf0Var = this.d;
            if (i == 0) {
                wf0Var.setTranslationY(0.0f);
                wf0Var.setScaleX(1.0f);
                wf0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                qe5 qe5Var = this.w;
                if (qe5Var != null) {
                    qe5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((wf0Var.getMeasuredHeight() / 2.0f) + wf0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((pm.M(46.0f) / pm.M(40.0f)) * f2);
            wf0Var.setTranslationY((-measuredHeight) * f2);
            wf0Var.setScaleX(M);
            wf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            qe5 qe5Var2 = this.w;
            if (qe5Var2 != null) {
                qe5Var2.invalidate();
            }
        }
    }

    public void setRenderer(qe5 qe5Var) {
        this.w = qe5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(ave.v0(null, ave.ch, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

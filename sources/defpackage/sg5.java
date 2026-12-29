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
public final class sg5 extends FrameLayout implements rle, li5 {
    public int H;
    public final TextPaint I;
    public final rj1 J;
    public float K;
    public boolean L;
    public mi5 M;
    public final ti5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final tg5 T;
    public final sd0 a;
    public k2d b;
    public bxb c;
    public final cg0 d;
    public long e;
    public pe2 f;
    public u3c h;
    public final Paint n;
    public final Paint r;
    public float s;
    public nh5 w;
    public String x;
    public String y;

    public sg5(tg5 tg5Var, Context context) {
        super(context);
        this.T = tg5Var;
        sd0 sd0Var = new sd0((ule) null);
        this.a = sd0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new ti5(nm.M(26.0f), nm.M(29.0f));
        sd0Var.s((int) (nm.M(18.0f) / 1.15f));
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.setRoundRadius(nm.M(20.0f));
        addView(cg0Var, euh.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(yle.v0(null, yle.ch, false));
        paint2.setColor(yle.v0(null, yle.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(nm.M(2.0f));
        textPaint.setColor(-1);
        rj1 rj1Var = new rj1((byte) 3, context, this);
        this.J = rj1Var;
        rj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(rj1Var, euh.c(24.0f, 24));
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
        tg5 tg5Var = this.T;
        og5 og5Var = tg5Var.r;
        if (!og5Var.L) {
            nh5 nh5Var = this.w;
            if (z) {
                if (nh5Var == null) {
                    this.w = nh5.c(tg5Var.h, tg5Var.n, null, this, null, this.f, tg5Var.c, og5Var);
                    return;
                }
                return;
            }
            if (nh5Var != null) {
                nh5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = nu8.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, nm.M(22.0f) + E, nm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, nm.M(53.0f));
            rj1 rj1Var = this.J;
            if (rj1Var.getDrawable() != null) {
                rj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                rj1Var.draw(canvas);
                rj1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nh5 nh5Var = this.w;
        if (nh5Var != null && !nh5Var.b && !nh5Var.r && nh5Var.w && nh5Var.a.d.c.S && nh5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = nm.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), this.n);
            d(canvas);
        }
        cg0 cg0Var = this.d;
        float x = cg0Var.getX() + (cg0Var.getMeasuredWidth() / 2);
        float y = cg0Var.getY() + (cg0Var.getMeasuredHeight() / 2);
        ti5 ti5Var = this.N;
        ti5Var.f();
        ti5Var.a(canvas, x, y, this);
        float M = nm.M(46.0f) / nm.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        cg0Var.setScaleX(ti5Var.b() * f2);
        cg0Var.setScaleY(ti5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(pe2 pe2Var, u3c u3cVar) {
        boolean z;
        float f;
        this.f = pe2Var;
        this.h = u3cVar;
        long j = this.e;
        long G1 = dc7.G1(u3cVar.peer);
        this.e = G1;
        int i = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
        tg5 tg5Var = this.T;
        int i2 = tg5Var.d;
        cg0 cg0Var = this.d;
        sd0 sd0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            k2d b2 = mk7.w1(j5.a(i2).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            sd0Var.p(b2);
            this.y = faf.k(this.b, true);
            cg0Var.getImageReceiver().d = i2;
            cg0Var.m(au5.l(t9f.w0, 1, this.b), "50_50", sd0Var, this.b);
        } else {
            bxb O0 = mk7.w1(j5.a(i2).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            sd0Var.o(O0);
            bxb bxbVar = this.c;
            if (bxbVar != null) {
                this.y = bxbVar.title;
                cg0Var.getImageReceiver().d = i2;
                cg0Var.m(au5.a(1, this.c), "50_50", sd0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        ye5 ye5Var = tg5Var.n;
        if (pe2Var == null) {
            if (ye5Var.d != dc7.G1(u3cVar.peer)) {
                z2 = false;
            }
            this.L = z2;
            z3 = z2;
        } else {
            pe2 pe2Var2 = ye5Var.e;
            if (pe2Var2 != null) {
                z3 = pe2Var2.equals(pe2Var);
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
        mi5 mi5Var = this.M;
        if (mi5Var != null) {
            mi5Var.h = u3cVar;
            mi5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg5.f(boolean):void");
    }

    public cg0 getAvatarImageView() {
        return this.d;
    }

    public u3c getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public nh5 getRenderer() {
        return this.w;
    }

    public pe2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        nh5 nh5Var = this.w;
        if (nh5Var != null) {
            nh5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override
    public final void onAttachedToWindow() {
        mi5 mi5Var;
        super.onAttachedToWindow();
        tg5 tg5Var = this.T;
        og5 og5Var = tg5Var.r;
        if (tg5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (og5Var.k4.size() > 0) {
            mi5Var = (mi5) sh4.n(1, og5Var.k4);
            this.M = mi5Var;
        } else {
            mi5Var = new mi5();
            this.M = mi5Var;
        }
        mi5Var.g = this;
        mi5Var.c = this.J;
        mi5Var.c(false);
        mi5 mi5Var2 = this.M;
        mi5Var2.h = this.h;
        mi5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        ti5 ti5Var = this.N;
        ti5Var.e(this, z);
        if (!this.M.e) {
            ti5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        mi5 mi5Var = this.M;
        if (mi5Var != null) {
            this.T.r.k4.add(mi5Var);
            mi5 mi5Var2 = this.M;
            mi5Var2.c = null;
            mi5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.I;
        textPaint.setTextSize(nm.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(nm.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        mi5 mi5Var = this.M;
        if (mi5Var != null) {
            mi5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            cg0 cg0Var = this.d;
            if (i == 0) {
                cg0Var.setTranslationY(0.0f);
                cg0Var.setScaleX(1.0f);
                cg0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                nh5 nh5Var = this.w;
                if (nh5Var != null) {
                    nh5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((cg0Var.getMeasuredHeight() / 2.0f) + cg0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((nm.M(46.0f) / nm.M(40.0f)) * f2);
            cg0Var.setTranslationY((-measuredHeight) * f2);
            cg0Var.setScaleX(M);
            cg0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            nh5 nh5Var2 = this.w;
            if (nh5Var2 != null) {
                nh5Var2.invalidate();
            }
        }
    }

    public void setRenderer(nh5 nh5Var) {
        this.w = nh5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(yle.v0(null, yle.ch, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

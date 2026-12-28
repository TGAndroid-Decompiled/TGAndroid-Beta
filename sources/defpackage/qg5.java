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
public final class qg5 extends FrameLayout implements tie, ji5 {
    public int H;
    public final TextPaint I;
    public final qj1 J;
    public float K;
    public boolean L;
    public ki5 M;
    public final ri5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final rg5 T;
    public final sd0 a;
    public qzc b;
    public tub c;
    public final cg0 d;
    public long e;
    public oe2 f;
    public d1c h;
    public final Paint n;
    public final Paint r;
    public float s;
    public lh5 w;
    public String x;
    public String y;

    public qg5(rg5 rg5Var, Context context) {
        super(context);
        this.T = rg5Var;
        sd0 sd0Var = new sd0((wie) null);
        this.a = sd0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new ri5(nm.M(26.0f), nm.M(29.0f));
        sd0Var.s((int) (nm.M(18.0f) / 1.15f));
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.setRoundRadius(nm.M(20.0f));
        addView(cg0Var, nqh.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(aje.v0(null, aje.ch, false));
        paint2.setColor(aje.v0(null, aje.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(nm.M(2.0f));
        textPaint.setColor(-1);
        qj1 qj1Var = new qj1((byte) 3, context, this);
        this.J = qj1Var;
        qj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(qj1Var, nqh.c(24.0f, 24));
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
        rg5 rg5Var = this.T;
        mg5 mg5Var = rg5Var.r;
        if (!mg5Var.L) {
            lh5 lh5Var = this.w;
            if (z) {
                if (lh5Var == null) {
                    this.w = lh5.c(rg5Var.h, rg5Var.n, null, this, null, this.f, rg5Var.c, mg5Var);
                    return;
                }
                return;
            }
            if (lh5Var != null) {
                lh5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = vs8.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, nm.M(22.0f) + E, nm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, nm.M(53.0f));
            qj1 qj1Var = this.J;
            if (qj1Var.getDrawable() != null) {
                qj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                qj1Var.draw(canvas);
                qj1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lh5 lh5Var = this.w;
        if (lh5Var != null && !lh5Var.b && !lh5Var.r && lh5Var.w && lh5Var.a.d.c.S && lh5Var.getAlpha() == 1.0f && !this.T.r.u4) {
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
        ri5 ri5Var = this.N;
        ri5Var.f();
        ri5Var.a(canvas, x, y, this);
        float M = nm.M(46.0f) / nm.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        cg0Var.setScaleX(ri5Var.b() * f2);
        cg0Var.setScaleY(ri5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(oe2 oe2Var, d1c d1cVar) {
        boolean z;
        float f;
        this.f = oe2Var;
        this.h = d1cVar;
        long j = this.e;
        long G1 = xa7.G1(d1cVar.peer);
        this.e = G1;
        int i = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
        rg5 rg5Var = this.T;
        int i2 = rg5Var.d;
        cg0 cg0Var = this.d;
        sd0 sd0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            qzc b2 = gj7.w1(j5.a(i2).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            sd0Var.p(b2);
            this.y = n6f.k(this.b, true);
            cg0Var.getImageReceiver().d = i2;
            cg0Var.m(yt5.l(b6f.w0, 1, this.b), "50_50", sd0Var, this.b);
        } else {
            tub O0 = gj7.w1(j5.a(i2).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            sd0Var.o(O0);
            tub tubVar = this.c;
            if (tubVar != null) {
                this.y = tubVar.title;
                cg0Var.getImageReceiver().d = i2;
                cg0Var.m(yt5.a(1, this.c), "50_50", sd0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        we5 we5Var = rg5Var.n;
        if (oe2Var == null) {
            if (we5Var.d != xa7.G1(d1cVar.peer)) {
                z2 = false;
            }
            this.L = z2;
            z3 = z2;
        } else {
            oe2 oe2Var2 = we5Var.e;
            if (oe2Var2 != null) {
                z3 = oe2Var2.equals(oe2Var);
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
        ki5 ki5Var = this.M;
        if (ki5Var != null) {
            ki5Var.h = d1cVar;
            ki5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg5.f(boolean):void");
    }

    public cg0 getAvatarImageView() {
        return this.d;
    }

    public d1c getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public lh5 getRenderer() {
        return this.w;
    }

    public oe2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        lh5 lh5Var = this.w;
        if (lh5Var != null) {
            lh5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override
    public final void onAttachedToWindow() {
        ki5 ki5Var;
        super.onAttachedToWindow();
        rg5 rg5Var = this.T;
        mg5 mg5Var = rg5Var.r;
        if (rg5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (mg5Var.k4.size() > 0) {
            ki5Var = (ki5) rh4.n(1, mg5Var.k4);
            this.M = ki5Var;
        } else {
            ki5Var = new ki5();
            this.M = ki5Var;
        }
        ki5Var.g = this;
        ki5Var.c = this.J;
        ki5Var.c(false);
        ki5 ki5Var2 = this.M;
        ki5Var2.h = this.h;
        ki5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        ri5 ri5Var = this.N;
        ri5Var.e(this, z);
        if (!this.M.e) {
            ri5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        ki5 ki5Var = this.M;
        if (ki5Var != null) {
            this.T.r.k4.add(ki5Var);
            ki5 ki5Var2 = this.M;
            ki5Var2.c = null;
            ki5Var2.c(false);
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
        ki5 ki5Var = this.M;
        if (ki5Var != null) {
            ki5Var.a(d);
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
                lh5 lh5Var = this.w;
                if (lh5Var != null) {
                    lh5Var.invalidate();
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
            lh5 lh5Var2 = this.w;
            if (lh5Var2 != null) {
                lh5Var2.invalidate();
            }
        }
    }

    public void setRenderer(lh5 lh5Var) {
        this.w = lh5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(aje.v0(null, aje.ch, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

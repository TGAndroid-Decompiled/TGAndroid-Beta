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
import org.telegram.tgnet.TLRPC;
public final class kd5 extends FrameLayout implements ptb, mf5 {
    public int E;
    public final TextPaint F;
    public final fj1 G;
    public float H;
    public boolean I;
    public nf5 J;
    public final uf5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final ld5 Q;
    public final pc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final bf0 d;
    public long e;
    public ne2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public ge5 w;
    public String x;
    public String y;

    public kd5(ld5 ld5Var, Context context) {
        super(context);
        this.Q = ld5Var;
        pc0 pc0Var = new pc0((stb) null);
        this.a = pc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new uf5(pl.M(26.0f), pl.M(29.0f));
        pc0Var.s((int) (pl.M(18.0f) / 1.15f));
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.setRoundRadius(pl.M(20.0f));
        addView(bf0Var, sye.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(wtb.w0(null, wtb.kh, false));
        paint2.setColor(wtb.w0(null, wtb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pl.M(2.0f));
        textPaint.setColor(-1);
        fj1 fj1Var = new fj1((byte) 2, context, this);
        this.G = fj1Var;
        fj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(fj1Var, sye.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        ld5 ld5Var = this.Q;
        fd5 fd5Var = ld5Var.r;
        if (!fd5Var.I) {
            ge5 ge5Var = this.w;
            if (z) {
                if (ge5Var == null) {
                    this.w = ge5.c(ld5Var.h, ld5Var.n, null, this, null, this.f, ld5Var.c, fd5Var);
                    return;
                }
                return;
            }
            if (ge5Var != null) {
                ge5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = op8.D(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, pl.M(22.0f) + D, pl.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, pl.M(53.0f));
            fj1 fj1Var = this.G;
            if (fj1Var.getDrawable() != null) {
                fj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                fj1Var.draw(canvas);
                fj1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ge5 ge5Var = this.w;
        if (ge5Var != null && !ge5Var.b && !ge5Var.r && ge5Var.w && ge5Var.a.d.c.P && ge5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = pl.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), this.n);
            d(canvas);
        }
        bf0 bf0Var = this.d;
        float x = bf0Var.getX() + (bf0Var.getMeasuredWidth() / 2);
        float y = bf0Var.getY() + (bf0Var.getMeasuredHeight() / 2);
        uf5 uf5Var = this.K;
        uf5Var.f();
        uf5Var.a(canvas, x, y, this);
        float M = pl.M(46.0f) / pl.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        bf0Var.setScaleX(uf5Var.b() * f2);
        bf0Var.setScaleY(uf5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(ne2 ne2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = ne2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long C1 = u87.C1(groupCallParticipant.peer);
        this.e = C1;
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        ld5 ld5Var = this.Q;
        int i2 = ld5Var.d;
        bf0 bf0Var = this.d;
        pc0 pc0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User X1 = ah7.s1(k5.a(i2).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            pc0Var.q(X1);
            this.y = mhc.k(this.b, true);
            bf0Var.getImageReceiver().d = i2;
            bf0Var.n(er5.l(ygc.t0, 1, this.b), "50_50", pc0Var, this.b);
        } else {
            TLRPC.Chat M0 = ah7.s1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            pc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                bf0Var.getImageReceiver().d = i2;
                bf0Var.n(er5.a(1, this.c), "50_50", pc0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        ab5 ab5Var = ld5Var.n;
        if (ne2Var == null) {
            if (ab5Var.d != u87.C1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            ne2 ne2Var2 = ab5Var.e;
            if (ne2Var2 != null) {
                z3 = ne2Var2.equals(ne2Var);
                this.I = z3;
            } else {
                this.I = false;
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
        nf5 nf5Var = this.J;
        if (nf5Var != null) {
            nf5Var.h = groupCallParticipant;
            nf5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd5.f(boolean):void");
    }

    public bf0 getAvatarImageView() {
        return this.d;
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public ge5 getRenderer() {
        return this.w;
    }

    public ne2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        ge5 ge5Var = this.w;
        if (ge5Var != null) {
            ge5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        nf5 nf5Var;
        super.onAttachedToWindow();
        ld5 ld5Var = this.Q;
        fd5 fd5Var = ld5Var.r;
        if (ld5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (fd5Var.h4.size() > 0) {
            nf5Var = (nf5) en4.l(1, fd5Var.h4);
            this.J = nf5Var;
        } else {
            nf5Var = new nf5();
            this.J = nf5Var;
        }
        nf5Var.g = this;
        nf5Var.c = this.G;
        nf5Var.c(false);
        nf5 nf5Var2 = this.J;
        nf5Var2.h = this.h;
        nf5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        uf5 uf5Var = this.K;
        uf5Var.e(this, z);
        if (!this.J.e) {
            uf5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        nf5 nf5Var = this.J;
        if (nf5Var != null) {
            this.Q.r.h4.add(nf5Var);
            nf5 nf5Var2 = this.J;
            nf5Var2.c = null;
            nf5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.F;
        textPaint.setTextSize(pl.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(pl.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        nf5 nf5Var = this.J;
        if (nf5Var != null) {
            nf5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            bf0 bf0Var = this.d;
            if (i == 0) {
                bf0Var.setTranslationY(0.0f);
                bf0Var.setScaleX(1.0f);
                bf0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                ge5 ge5Var = this.w;
                if (ge5Var != null) {
                    ge5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((bf0Var.getMeasuredHeight() / 2.0f) + bf0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((pl.M(46.0f) / pl.M(40.0f)) * f2);
            bf0Var.setTranslationY((-measuredHeight) * f2);
            bf0Var.setScaleX(M);
            bf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            ge5 ge5Var2 = this.w;
            if (ge5Var2 != null) {
                ge5Var2.invalidate();
            }
        }
    }

    public void setRenderer(ge5 ge5Var) {
        this.w = ge5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(wtb.w0(null, wtb.kh, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

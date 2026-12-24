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
public final class og5 extends FrameLayout implements h0c, oi5 {
    public int E;
    public final TextPaint F;
    public final lj1 G;
    public float H;
    public boolean I;
    public pi5 J;
    public final wi5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final pg5 Q;
    public final ad0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final mf0 d;
    public long e;
    public af2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public jh5 w;
    public String x;
    public String y;

    public og5(pg5 pg5Var, Context context) {
        super(context);
        this.Q = pg5Var;
        ad0 ad0Var = new ad0((k0c) null);
        this.a = ad0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new wi5(bm.M(26.0f), bm.M(29.0f));
        ad0Var.s((int) (bm.M(18.0f) / 1.15f));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var, o6f.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(p0c.v0(null, p0c.ch, false));
        paint2.setColor(p0c.v0(null, p0c.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(2.0f));
        textPaint.setColor(-1);
        lj1 lj1Var = new lj1((byte) 2, context, this);
        this.G = lj1Var;
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(lj1Var, o6f.c(24.0f, 24));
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
        pg5 pg5Var = this.Q;
        jg5 jg5Var = pg5Var.r;
        if (!jg5Var.I) {
            jh5 jh5Var = this.w;
            if (z) {
                if (jh5Var == null) {
                    this.w = jh5.c(pg5Var.h, pg5Var.n, null, this, null, this.f, pg5Var.c, jg5Var);
                    return;
                }
                return;
            }
            if (jh5Var != null) {
                jh5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = vu8.E(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, bm.M(22.0f) + E, bm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, bm.M(53.0f));
            lj1 lj1Var = this.G;
            if (lj1Var.getDrawable() != null) {
                lj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                lj1Var.draw(canvas);
                lj1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        jh5 jh5Var = this.w;
        if (jh5Var != null && !jh5Var.b && !jh5Var.r && jh5Var.w && jh5Var.a.d.c.P && jh5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = bm.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), this.n);
            d(canvas);
        }
        mf0 mf0Var = this.d;
        float x = mf0Var.getX() + (mf0Var.getMeasuredWidth() / 2);
        float y = mf0Var.getY() + (mf0Var.getMeasuredHeight() / 2);
        wi5 wi5Var = this.K;
        wi5Var.f();
        wi5Var.a(canvas, x, y, this);
        float M = bm.M(46.0f) / bm.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        mf0Var.setScaleX(wi5Var.b() * f2);
        mf0Var.setScaleY(wi5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(af2 af2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = af2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long F1 = fc7.F1(groupCallParticipant.peer);
        this.e = F1;
        int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        pg5 pg5Var = this.Q;
        int i2 = pg5Var.d;
        mf0 mf0Var = this.d;
        ad0 ad0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User Z1 = pk7.u1(k5.a(i2).a).Z1(Long.valueOf(this.e));
            this.b = Z1;
            this.c = null;
            ad0Var.q(Z1);
            this.y = moc.k(this.b, true);
            mf0Var.getImageReceiver().d = i2;
            mf0Var.n(gu5.l(znc.t0, 1, this.b), "50_50", ad0Var, this.b);
        } else {
            TLRPC.Chat M0 = pk7.u1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            ad0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                mf0Var.getImageReceiver().d = i2;
                mf0Var.n(gu5.a(1, this.c), "50_50", ad0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        de5 de5Var = pg5Var.n;
        if (af2Var == null) {
            if (de5Var.d != fc7.F1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            af2 af2Var2 = de5Var.e;
            if (af2Var2 != null) {
                z3 = af2Var2.equals(af2Var);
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
        pi5 pi5Var = this.J;
        if (pi5Var != null) {
            pi5Var.h = groupCallParticipant;
            pi5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.f(boolean):void");
    }

    public mf0 getAvatarImageView() {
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

    public jh5 getRenderer() {
        return this.w;
    }

    public af2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        jh5 jh5Var = this.w;
        if (jh5Var != null) {
            jh5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        pi5 pi5Var;
        super.onAttachedToWindow();
        pg5 pg5Var = this.Q;
        jg5 jg5Var = pg5Var.r;
        if (pg5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (jg5Var.h4.size() > 0) {
            pi5Var = (pi5) ho4.l(1, jg5Var.h4);
            this.J = pi5Var;
        } else {
            pi5Var = new pi5();
            this.J = pi5Var;
        }
        pi5Var.g = this;
        pi5Var.c = this.G;
        pi5Var.c(false);
        pi5 pi5Var2 = this.J;
        pi5Var2.h = this.h;
        pi5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        wi5 wi5Var = this.K;
        wi5Var.e(this, z);
        if (!this.J.e) {
            wi5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        pi5 pi5Var = this.J;
        if (pi5Var != null) {
            this.Q.r.h4.add(pi5Var);
            pi5 pi5Var2 = this.J;
            pi5Var2.c = null;
            pi5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.F;
        textPaint.setTextSize(bm.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(bm.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        pi5 pi5Var = this.J;
        if (pi5Var != null) {
            pi5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            mf0 mf0Var = this.d;
            if (i == 0) {
                mf0Var.setTranslationY(0.0f);
                mf0Var.setScaleX(1.0f);
                mf0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                jh5 jh5Var = this.w;
                if (jh5Var != null) {
                    jh5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((mf0Var.getMeasuredHeight() / 2.0f) + mf0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((bm.M(46.0f) / bm.M(40.0f)) * f2);
            mf0Var.setTranslationY((-measuredHeight) * f2);
            mf0Var.setScaleX(M);
            mf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            jh5 jh5Var2 = this.w;
            if (jh5Var2 != null) {
                jh5Var2.invalidate();
            }
        }
    }

    public void setRenderer(jh5 jh5Var) {
        this.w = jh5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(p0c.v0(null, p0c.ch, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

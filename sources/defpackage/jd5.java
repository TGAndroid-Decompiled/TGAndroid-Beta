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
public final class jd5 extends FrameLayout implements ptb, lf5 {
    public int E;
    public final TextPaint F;
    public final ej1 G;
    public float H;
    public boolean I;
    public mf5 J;
    public final tf5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final kd5 Q;
    public final oc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final af0 d;
    public long e;
    public me2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public fe5 w;
    public String x;
    public String y;

    public jd5(kd5 kd5Var, Context context) {
        super(context);
        this.Q = kd5Var;
        oc0 oc0Var = new oc0((stb) null);
        this.a = oc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new tf5(ol.M(26.0f), ol.M(29.0f));
        oc0Var.s((int) (ol.M(18.0f) / 1.15f));
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var, tye.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(xtb.w0(null, xtb.kh, false));
        paint2.setColor(xtb.w0(null, xtb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(ol.M(2.0f));
        textPaint.setColor(-1);
        ej1 ej1Var = new ej1((byte) 2, context, this);
        this.G = ej1Var;
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ej1Var, tye.c(24.0f, 24));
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
        kd5 kd5Var = this.Q;
        ed5 ed5Var = kd5Var.r;
        if (!ed5Var.I) {
            fe5 fe5Var = this.w;
            if (z) {
                if (fe5Var == null) {
                    this.w = fe5.c(kd5Var.h, kd5Var.n, null, this, null, this.f, kd5Var.c, ed5Var);
                    return;
                }
                return;
            }
            if (fe5Var != null) {
                fe5Var.setSecondaryView(null);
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
            canvas.drawText(this.x, ol.M(22.0f) + D, ol.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, ol.M(53.0f));
            ej1 ej1Var = this.G;
            if (ej1Var.getDrawable() != null) {
                ej1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                ej1Var.draw(canvas);
                ej1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fe5 fe5Var = this.w;
        if (fe5Var != null && !fe5Var.b && !fe5Var.r && fe5Var.w && fe5Var.a.d.c.P && fe5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = ol.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), this.n);
            d(canvas);
        }
        af0 af0Var = this.d;
        float x = af0Var.getX() + (af0Var.getMeasuredWidth() / 2);
        float y = af0Var.getY() + (af0Var.getMeasuredHeight() / 2);
        tf5 tf5Var = this.K;
        tf5Var.f();
        tf5Var.a(canvas, x, y, this);
        float M = ol.M(46.0f) / ol.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        af0Var.setScaleX(tf5Var.b() * f2);
        af0Var.setScaleY(tf5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(me2 me2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = me2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long B1 = t87.B1(groupCallParticipant.peer);
        this.e = B1;
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        kd5 kd5Var = this.Q;
        int i2 = kd5Var.d;
        af0 af0Var = this.d;
        oc0 oc0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User X1 = zg7.s1(k5.a(i2).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            oc0Var.q(X1);
            this.y = mhc.k(this.b, true);
            af0Var.getImageReceiver().d = i2;
            af0Var.n(dr5.l(ygc.t0, 1, this.b), "50_50", oc0Var, this.b);
        } else {
            TLRPC.Chat M0 = zg7.s1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            oc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                af0Var.getImageReceiver().d = i2;
                af0Var.n(dr5.a(1, this.c), "50_50", oc0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        za5 za5Var = kd5Var.n;
        if (me2Var == null) {
            if (za5Var.d != t87.B1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            me2 me2Var2 = za5Var.e;
            if (me2Var2 != null) {
                z3 = me2Var2.equals(me2Var);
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
        mf5 mf5Var = this.J;
        if (mf5Var != null) {
            mf5Var.h = groupCallParticipant;
            mf5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd5.f(boolean):void");
    }

    public af0 getAvatarImageView() {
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

    public fe5 getRenderer() {
        return this.w;
    }

    public me2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        fe5 fe5Var = this.w;
        if (fe5Var != null) {
            fe5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        mf5 mf5Var;
        super.onAttachedToWindow();
        kd5 kd5Var = this.Q;
        ed5 ed5Var = kd5Var.r;
        if (kd5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (ed5Var.h4.size() > 0) {
            mf5Var = (mf5) jg4.l(1, ed5Var.h4);
            this.J = mf5Var;
        } else {
            mf5Var = new mf5();
            this.J = mf5Var;
        }
        mf5Var.g = this;
        mf5Var.c = this.G;
        mf5Var.c(false);
        mf5 mf5Var2 = this.J;
        mf5Var2.h = this.h;
        mf5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        tf5 tf5Var = this.K;
        tf5Var.e(this, z);
        if (!this.J.e) {
            tf5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        mf5 mf5Var = this.J;
        if (mf5Var != null) {
            this.Q.r.h4.add(mf5Var);
            mf5 mf5Var2 = this.J;
            mf5Var2.c = null;
            mf5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.F;
        textPaint.setTextSize(ol.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(ol.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        mf5 mf5Var = this.J;
        if (mf5Var != null) {
            mf5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            af0 af0Var = this.d;
            if (i == 0) {
                af0Var.setTranslationY(0.0f);
                af0Var.setScaleX(1.0f);
                af0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                fe5 fe5Var = this.w;
                if (fe5Var != null) {
                    fe5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((af0Var.getMeasuredHeight() / 2.0f) + af0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((ol.M(46.0f) / ol.M(40.0f)) * f2);
            af0Var.setTranslationY((-measuredHeight) * f2);
            af0Var.setScaleX(M);
            af0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            fe5 fe5Var2 = this.w;
            if (fe5Var2 != null) {
                fe5Var2.invalidate();
            }
        }
    }

    public void setRenderer(fe5 fe5Var) {
        this.w = fe5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(xtb.w0(null, xtb.kh, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

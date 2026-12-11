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
public final class cf5 extends FrameLayout implements bwb, dh5 {
    public int E;
    public final TextPaint F;
    public final lj1 G;
    public float H;
    public boolean I;
    public eh5 J;
    public final lh5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final df5 Q;
    public final zc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final lf0 d;
    public long e;
    public ue2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public yf5 w;
    public String x;
    public String y;

    public cf5(df5 df5Var, Context context) {
        super(context);
        this.Q = df5Var;
        zc0 zc0Var = new zc0((ewb) null);
        this.a = zc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new lh5(am.M(26.0f), am.M(29.0f));
        zc0Var.s((int) (am.M(18.0f) / 1.15f));
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.setRoundRadius(am.M(20.0f));
        addView(lf0Var, b1f.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(jwb.x0(null, jwb.ih, false));
        paint2.setColor(jwb.x0(null, jwb.fh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(am.M(2.0f));
        textPaint.setColor(-1);
        lj1 lj1Var = new lj1((byte) 2, context, this);
        this.G = lj1Var;
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(lj1Var, b1f.c(24.0f, 24));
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
        df5 df5Var = this.Q;
        xe5 xe5Var = df5Var.r;
        if (!xe5Var.I) {
            yf5 yf5Var = this.w;
            if (z) {
                if (yf5Var == null) {
                    this.w = yf5.c(df5Var.h, df5Var.n, null, this, null, this.f, df5Var.c, xe5Var);
                    return;
                }
                return;
            }
            if (yf5Var != null) {
                yf5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = zr8.E(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, am.M(22.0f) + E, am.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, am.M(53.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yf5 yf5Var = this.w;
        if (yf5Var != null && !yf5Var.b && !yf5Var.r && yf5Var.w && yf5Var.a.d.c.P && yf5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = am.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, am.M(13.0f), am.M(13.0f), this.n);
            d(canvas);
        }
        lf0 lf0Var = this.d;
        float x = lf0Var.getX() + (lf0Var.getMeasuredWidth() / 2);
        float y = lf0Var.getY() + (lf0Var.getMeasuredHeight() / 2);
        lh5 lh5Var = this.K;
        lh5Var.f();
        lh5Var.a(canvas, x, y, this);
        float M = am.M(46.0f) / am.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        lf0Var.setScaleX(lh5Var.b() * f2);
        lf0Var.setScaleY(lh5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(ue2 ue2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = ue2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long C1 = ca7.C1(groupCallParticipant.peer);
        this.e = C1;
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        df5 df5Var = this.Q;
        int i2 = df5Var.d;
        lf0 lf0Var = this.d;
        zc0 zc0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User X1 = li7.s1(k5.a(i2).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            zc0Var.q(X1);
            this.y = rjc.k(this.b, true);
            lf0Var.getImageReceiver().d = i2;
            lf0Var.n(vs5.l(djc.t0, 1, this.b), "50_50", zc0Var, this.b);
        } else {
            TLRPC.Chat M0 = li7.s1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            zc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                lf0Var.getImageReceiver().d = i2;
                lf0Var.n(vs5.a(1, this.c), "50_50", zc0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        tc5 tc5Var = df5Var.n;
        if (ue2Var == null) {
            if (tc5Var.d != ca7.C1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            ue2 ue2Var2 = tc5Var.e;
            if (ue2Var2 != null) {
                z3 = ue2Var2.equals(ue2Var);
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
        eh5 eh5Var = this.J;
        if (eh5Var != null) {
            eh5Var.h = groupCallParticipant;
            eh5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf5.f(boolean):void");
    }

    public lf0 getAvatarImageView() {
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

    public yf5 getRenderer() {
        return this.w;
    }

    public ue2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        yf5 yf5Var = this.w;
        if (yf5Var != null) {
            yf5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        eh5 eh5Var;
        super.onAttachedToWindow();
        df5 df5Var = this.Q;
        xe5 xe5Var = df5Var.r;
        if (df5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (xe5Var.h4.size() > 0) {
            eh5Var = (eh5) ah4.l(1, xe5Var.h4);
            this.J = eh5Var;
        } else {
            eh5Var = new eh5();
            this.J = eh5Var;
        }
        eh5Var.g = this;
        eh5Var.c = this.G;
        eh5Var.c(false);
        eh5 eh5Var2 = this.J;
        eh5Var2.h = this.h;
        eh5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        lh5 lh5Var = this.K;
        lh5Var.e(this, z);
        if (!this.J.e) {
            lh5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        eh5 eh5Var = this.J;
        if (eh5Var != null) {
            this.Q.r.h4.add(eh5Var);
            eh5 eh5Var2 = this.J;
            eh5Var2.c = null;
            eh5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.F;
        textPaint.setTextSize(am.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(am.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        eh5 eh5Var = this.J;
        if (eh5Var != null) {
            eh5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            lf0 lf0Var = this.d;
            if (i == 0) {
                lf0Var.setTranslationY(0.0f);
                lf0Var.setScaleX(1.0f);
                lf0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                yf5 yf5Var = this.w;
                if (yf5Var != null) {
                    yf5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((lf0Var.getMeasuredHeight() / 2.0f) + lf0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((am.M(46.0f) / am.M(40.0f)) * f2);
            lf0Var.setTranslationY((-measuredHeight) * f2);
            lf0Var.setScaleX(M);
            lf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            yf5 yf5Var2 = this.w;
            if (yf5Var2 != null) {
                yf5Var2.invalidate();
            }
        }
    }

    public void setRenderer(yf5 yf5Var) {
        this.w = yf5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(jwb.x0(null, jwb.ih, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

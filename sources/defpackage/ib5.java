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
public final class ib5 extends FrameLayout implements tqb, kd5 {
    public int E;
    public final TextPaint F;
    public final dj1 G;
    public float H;
    public boolean I;
    public ld5 J;
    public final sd5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final jb5 Q;
    public final rc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final df0 d;
    public long e;
    public ce2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public ec5 w;
    public String x;
    public String y;

    public ib5(jb5 jb5Var, Context context) {
        super(context);
        this.Q = jb5Var;
        rc0 rc0Var = new rc0((wqb) null);
        this.a = rc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new sd5(hm.L(26.0f), hm.L(29.0f));
        rc0Var.s((int) (hm.L(18.0f) / 1.15f));
        df0 df0Var = new df0(context);
        this.d = df0Var;
        df0Var.setRoundRadius(hm.L(20.0f));
        addView(df0Var, dve.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(brb.w0(null, brb.kh, false));
        paint2.setColor(brb.w0(null, brb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(hm.L(2.0f));
        textPaint.setColor(-1);
        dj1 dj1Var = new dj1((byte) 2, context, this);
        this.G = dj1Var;
        dj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(dj1Var, dve.c(24.0f, 24));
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
        jb5 jb5Var = this.Q;
        db5 db5Var = jb5Var.r;
        if (!db5Var.J) {
            ec5 ec5Var = this.w;
            if (z) {
                if (ec5Var == null) {
                    this.w = ec5.c(jb5Var.h, jb5Var.n, null, this, null, this.f, jb5Var.c, db5Var);
                    return;
                }
                return;
            }
            if (ec5Var != null) {
                ec5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = um8.D(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, hm.L(22.0f) + D, hm.L(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, hm.L(53.0f));
            dj1 dj1Var = this.G;
            if (dj1Var.getDrawable() != null) {
                dj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                dj1Var.draw(canvas);
                dj1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ec5 ec5Var = this.w;
        if (ec5Var != null && !ec5Var.b && !ec5Var.r && ec5Var.w && ec5Var.a.d.c.P && ec5Var.getAlpha() == 1.0f && !this.Q.r.v4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = hm.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), this.n);
            d(canvas);
        }
        df0 df0Var = this.d;
        float x = df0Var.getX() + (df0Var.getMeasuredWidth() / 2);
        float y = df0Var.getY() + (df0Var.getMeasuredHeight() / 2);
        sd5 sd5Var = this.K;
        sd5Var.f();
        sd5Var.a(canvas, x, y, this);
        float L = hm.L(46.0f) / hm.L(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * L);
        df0Var.setScaleX(sd5Var.b() * f2);
        df0Var.setScaleY(sd5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(ce2 ce2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = ce2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long B1 = s67.B1(groupCallParticipant.peer);
        this.e = B1;
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        jb5 jb5Var = this.Q;
        int i2 = jb5Var.d;
        df0 df0Var = this.d;
        rc0 rc0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User Y1 = ye7.t1(k5.a(i2).a).Y1(Long.valueOf(this.e));
            this.b = Y1;
            this.c = null;
            rc0Var.q(Y1);
            this.y = nec.k(this.b, true);
            df0Var.getImageReceiver().d = i2;
            df0Var.n(ep5.l(aec.t0, 1, this.b), "50_50", rc0Var, this.b);
        } else {
            TLRPC.Chat N0 = ye7.t1(k5.a(i2).a).N0(Long.valueOf(-this.e));
            this.c = N0;
            this.b = null;
            rc0Var.p(N0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                df0Var.getImageReceiver().d = i2;
                df0Var.n(ep5.a(1, this.c), "50_50", rc0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        y85 y85Var = jb5Var.n;
        if (ce2Var == null) {
            if (y85Var.d != s67.B1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            ce2 ce2Var2 = y85Var.e;
            if (ce2Var2 != null) {
                z3 = ce2Var2.equals(ce2Var);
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
        ld5 ld5Var = this.J;
        if (ld5Var != null) {
            ld5Var.h = groupCallParticipant;
            ld5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib5.f(boolean):void");
    }

    public df0 getAvatarImageView() {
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

    public ec5 getRenderer() {
        return this.w;
    }

    public ce2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        ec5 ec5Var = this.w;
        if (ec5Var != null) {
            ec5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        ld5 ld5Var;
        super.onAttachedToWindow();
        jb5 jb5Var = this.Q;
        db5 db5Var = jb5Var.r;
        if (jb5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (db5Var.l4.size() > 0) {
            ld5Var = (ld5) te4.l(1, db5Var.l4);
            this.J = ld5Var;
        } else {
            ld5Var = new ld5();
            this.J = ld5Var;
        }
        ld5Var.g = this;
        ld5Var.c = this.G;
        ld5Var.c(false);
        ld5 ld5Var2 = this.J;
        ld5Var2.h = this.h;
        ld5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        sd5 sd5Var = this.K;
        sd5Var.e(this, z);
        if (!this.J.e) {
            sd5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        ld5 ld5Var = this.J;
        if (ld5Var != null) {
            this.Q.r.l4.add(ld5Var);
            ld5 ld5Var2 = this.J;
            ld5Var2.c = null;
            ld5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.F;
        textPaint.setTextSize(hm.L(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(hm.L(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        ld5 ld5Var = this.J;
        if (ld5Var != null) {
            ld5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            df0 df0Var = this.d;
            if (i == 0) {
                df0Var.setTranslationY(0.0f);
                df0Var.setScaleX(1.0f);
                df0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                ec5 ec5Var = this.w;
                if (ec5Var != null) {
                    ec5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((df0Var.getMeasuredHeight() / 2.0f) + df0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float L = f3 + ((hm.L(46.0f) / hm.L(40.0f)) * f2);
            df0Var.setTranslationY((-measuredHeight) * f2);
            df0Var.setScaleX(L);
            df0Var.setScaleY(L);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            ec5 ec5Var2 = this.w;
            if (ec5Var2 != null) {
                ec5Var2.invalidate();
            }
        }
    }

    public void setRenderer(ec5 ec5Var) {
        this.w = ec5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(brb.w0(null, brb.kh, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

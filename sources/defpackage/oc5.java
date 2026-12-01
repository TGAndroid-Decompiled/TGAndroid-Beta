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
public final class oc5 extends FrameLayout implements xsb, qe5 {
    public int E;
    public final TextPaint F;
    public final ri1 G;
    public float H;
    public boolean I;
    public re5 J;
    public final ye5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final pc5 Q;
    public final bc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final ne0 d;
    public long e;
    public zd2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public kd5 w;
    public String x;
    public String y;

    public oc5(pc5 pc5Var, Context context) {
        super(context);
        this.Q = pc5Var;
        bc0 bc0Var = new bc0((atb) null);
        this.a = bc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new ye5(gl.M(26.0f), gl.M(29.0f));
        bc0Var.s((int) (gl.M(18.0f) / 1.15f));
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var, vxe.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(etb.w0(null, etb.kh, false));
        paint2.setColor(etb.w0(null, etb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(gl.M(2.0f));
        textPaint.setColor(-1);
        ri1 ri1Var = new ri1((byte) 2, context, this);
        this.G = ri1Var;
        ri1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ri1Var, vxe.c(24.0f, 24));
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
        pc5 pc5Var = this.Q;
        jc5 jc5Var = pc5Var.r;
        if (!jc5Var.I) {
            kd5 kd5Var = this.w;
            if (z) {
                if (kd5Var == null) {
                    this.w = kd5.c(pc5Var.h, pc5Var.n, null, this, null, this.f, pc5Var.c, jc5Var);
                    return;
                }
                return;
            }
            if (kd5Var != null) {
                kd5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = zo8.D(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, gl.M(22.0f) + D, gl.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, gl.M(53.0f));
            ri1 ri1Var = this.G;
            if (ri1Var.getDrawable() != null) {
                ri1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                ri1Var.draw(canvas);
                ri1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        kd5 kd5Var = this.w;
        if (kd5Var != null && !kd5Var.b && !kd5Var.r && kd5Var.w && kd5Var.a.d.c.P && kd5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = gl.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), this.n);
            d(canvas);
        }
        ne0 ne0Var = this.d;
        float x = ne0Var.getX() + (ne0Var.getMeasuredWidth() / 2);
        float y = ne0Var.getY() + (ne0Var.getMeasuredHeight() / 2);
        ye5 ye5Var = this.K;
        ye5Var.f();
        ye5Var.a(canvas, x, y, this);
        float M = gl.M(46.0f) / gl.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        ne0Var.setScaleX(ye5Var.b() * f2);
        ne0Var.setScaleY(ye5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(zd2 zd2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = zd2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long B1 = z77.B1(groupCallParticipant.peer);
        this.e = B1;
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        pc5 pc5Var = this.Q;
        int i2 = pc5Var.d;
        ne0 ne0Var = this.d;
        bc0 bc0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User X1 = fg7.s1(k5.a(i2).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            bc0Var.q(X1);
            this.y = rgc.k(this.b, true);
            ne0Var.getImageReceiver().d = i2;
            ne0Var.n(iq5.l(dgc.t0, 1, this.b), "50_50", bc0Var, this.b);
        } else {
            TLRPC.Chat M0 = fg7.s1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            bc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                ne0Var.getImageReceiver().d = i2;
                ne0Var.n(iq5.a(1, this.c), "50_50", bc0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        ea5 ea5Var = pc5Var.n;
        if (zd2Var == null) {
            if (ea5Var.d != z77.B1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            zd2 zd2Var2 = ea5Var.e;
            if (zd2Var2 != null) {
                z3 = zd2Var2.equals(zd2Var);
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
        re5 re5Var = this.J;
        if (re5Var != null) {
            re5Var.h = groupCallParticipant;
            re5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc5.f(boolean):void");
    }

    public ne0 getAvatarImageView() {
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

    public kd5 getRenderer() {
        return this.w;
    }

    public zd2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        kd5 kd5Var = this.w;
        if (kd5Var != null) {
            kd5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        re5 re5Var;
        super.onAttachedToWindow();
        pc5 pc5Var = this.Q;
        jc5 jc5Var = pc5Var.r;
        if (pc5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (jc5Var.h4.size() > 0) {
            re5Var = (re5) nf4.m(1, jc5Var.h4);
            this.J = re5Var;
        } else {
            re5Var = new re5();
            this.J = re5Var;
        }
        re5Var.g = this;
        re5Var.c = this.G;
        re5Var.c(false);
        re5 re5Var2 = this.J;
        re5Var2.h = this.h;
        re5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        ye5 ye5Var = this.K;
        ye5Var.e(this, z);
        if (!this.J.e) {
            ye5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        re5 re5Var = this.J;
        if (re5Var != null) {
            this.Q.r.h4.add(re5Var);
            re5 re5Var2 = this.J;
            re5Var2.c = null;
            re5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.F;
        textPaint.setTextSize(gl.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(gl.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        re5 re5Var = this.J;
        if (re5Var != null) {
            re5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            ne0 ne0Var = this.d;
            if (i == 0) {
                ne0Var.setTranslationY(0.0f);
                ne0Var.setScaleX(1.0f);
                ne0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                kd5 kd5Var = this.w;
                if (kd5Var != null) {
                    kd5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((ne0Var.getMeasuredHeight() / 2.0f) + ne0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((gl.M(46.0f) / gl.M(40.0f)) * f2);
            ne0Var.setTranslationY((-measuredHeight) * f2);
            ne0Var.setScaleX(M);
            ne0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            kd5 kd5Var2 = this.w;
            if (kd5Var2 != null) {
                kd5Var2.invalidate();
            }
        }
    }

    public void setRenderer(kd5 kd5Var) {
        this.w = kd5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(etb.w0(null, etb.kh, false));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

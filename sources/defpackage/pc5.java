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
public final class pc5 extends FrameLayout implements vsb, re5 {
    public int E;
    public final TextPaint F;
    public final ri1 G;
    public float H;
    public boolean I;
    public se5 J;
    public final ze5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final qc5 Q;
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
    public ld5 w;
    public String x;
    public String y;

    public pc5(qc5 qc5Var, Context context) {
        super(context);
        this.Q = qc5Var;
        bc0 bc0Var = new bc0((ysb) null);
        this.a = bc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new ze5(gl.M(26.0f), gl.M(29.0f));
        bc0Var.s((int) (gl.M(18.0f) / 1.15f));
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var, uxe.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(ctb.w0(null, ctb.kh, false));
        paint2.setColor(ctb.w0(null, ctb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(gl.M(2.0f));
        textPaint.setColor(-1);
        ri1 ri1Var = new ri1((byte) 2, context, this);
        this.G = ri1Var;
        ri1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ri1Var, uxe.c(24.0f, 24));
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
        qc5 qc5Var = this.Q;
        jc5 jc5Var = qc5Var.r;
        if (!jc5Var.I) {
            ld5 ld5Var = this.w;
            if (z) {
                if (ld5Var == null) {
                    this.w = ld5.c(qc5Var.h, qc5Var.n, null, this, null, this.f, qc5Var.c, jc5Var);
                    return;
                }
                return;
            }
            if (ld5Var != null) {
                ld5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = yo8.D(24.0f, getMeasuredWidth() - this.E, 2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ld5 ld5Var = this.w;
        if (ld5Var != null && !ld5Var.b && !ld5Var.r && ld5Var.w && ld5Var.a.d.c.P && ld5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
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
        ze5 ze5Var = this.K;
        ze5Var.f();
        ze5Var.a(canvas, x, y, this);
        float M = gl.M(46.0f) / gl.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        ne0Var.setScaleX(ze5Var.b() * f2);
        ne0Var.setScaleY(ze5Var.b() * f2);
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
        long B1 = a87.B1(groupCallParticipant.peer);
        this.e = B1;
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        qc5 qc5Var = this.Q;
        int i2 = qc5Var.d;
        ne0 ne0Var = this.d;
        bc0 bc0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User X1 = fg7.s1(k5.a(i2).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            bc0Var.q(X1);
            this.y = ogc.k(this.b, true);
            ne0Var.getImageReceiver().d = i2;
            ne0Var.n(jq5.l(bgc.t0, 1, this.b), "50_50", bc0Var, this.b);
        } else {
            TLRPC.Chat M0 = fg7.s1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            bc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                ne0Var.getImageReceiver().d = i2;
                ne0Var.n(jq5.a(1, this.c), "50_50", bc0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        fa5 fa5Var = qc5Var.n;
        if (zd2Var == null) {
            if (fa5Var.d != a87.B1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            zd2 zd2Var2 = fa5Var.e;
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
        se5 se5Var = this.J;
        if (se5Var != null) {
            se5Var.h = groupCallParticipant;
            se5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc5.f(boolean):void");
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

    public ld5 getRenderer() {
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
        ld5 ld5Var = this.w;
        if (ld5Var != null) {
            ld5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        se5 se5Var;
        super.onAttachedToWindow();
        qc5 qc5Var = this.Q;
        jc5 jc5Var = qc5Var.r;
        if (qc5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (jc5Var.h4.size() > 0) {
            se5Var = (se5) of4.m(1, jc5Var.h4);
            this.J = se5Var;
        } else {
            se5Var = new se5();
            this.J = se5Var;
        }
        se5Var.g = this;
        se5Var.c = this.G;
        se5Var.c(false);
        se5 se5Var2 = this.J;
        se5Var2.h = this.h;
        se5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        ze5 ze5Var = this.K;
        ze5Var.e(this, z);
        if (!this.J.e) {
            ze5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        se5 se5Var = this.J;
        if (se5Var != null) {
            this.Q.r.h4.add(se5Var);
            se5 se5Var2 = this.J;
            se5Var2.c = null;
            se5Var2.c(false);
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
        se5 se5Var = this.J;
        if (se5Var != null) {
            se5Var.a(d);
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
                ld5 ld5Var = this.w;
                if (ld5Var != null) {
                    ld5Var.invalidate();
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
            ld5 ld5Var2 = this.w;
            if (ld5Var2 != null) {
                ld5Var2.invalidate();
            }
        }
    }

    public void setRenderer(ld5 ld5Var) {
        this.w = ld5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(ctb.w0(null, ctb.kh, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

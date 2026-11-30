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
public final class ma5 extends FrameLayout implements hqb, oc5 {
    public int E;
    public final TextPaint F;
    public final fi1 G;
    public float H;
    public boolean I;
    public pc5 J;
    public final wc5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final na5 Q;
    public final rb0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final de0 d;
    public long e;
    public ed2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public hb5 w;
    public String x;
    public String y;

    public ma5(na5 na5Var, Context context) {
        super(context);
        this.Q = na5Var;
        rb0 rb0Var = new rb0((kqb) null);
        this.a = rb0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new wc5(gl.M(26.0f), gl.M(29.0f));
        rb0Var.s((int) (gl.M(18.0f) / 1.15f));
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.setRoundRadius(gl.M(20.0f));
        addView(de0Var, que.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(pqb.w0(null, pqb.kh, false));
        paint2.setColor(pqb.w0(null, pqb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(gl.M(2.0f));
        textPaint.setColor(-1);
        fi1 fi1Var = new fi1((byte) 2, context, this);
        this.G = fi1Var;
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(fi1Var, que.c(24.0f, 24));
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
        na5 na5Var = this.Q;
        ha5 ha5Var = na5Var.r;
        if (!ha5Var.J) {
            hb5 hb5Var = this.w;
            if (z) {
                if (hb5Var == null) {
                    this.w = hb5.c(na5Var.h, na5Var.n, null, this, null, this.f, na5Var.c, ha5Var);
                    return;
                }
                return;
            }
            if (hb5Var != null) {
                hb5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = km8.D(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, gl.M(22.0f) + D, gl.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, gl.M(53.0f));
            fi1 fi1Var = this.G;
            if (fi1Var.getDrawable() != null) {
                fi1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                fi1Var.draw(canvas);
                fi1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hb5 hb5Var = this.w;
        if (hb5Var != null && !hb5Var.b && !hb5Var.r && hb5Var.w && hb5Var.a.d.c.P && hb5Var.getAlpha() == 1.0f && !this.Q.r.v4) {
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
        de0 de0Var = this.d;
        float x = de0Var.getX() + (de0Var.getMeasuredWidth() / 2);
        float y = de0Var.getY() + (de0Var.getMeasuredHeight() / 2);
        wc5 wc5Var = this.K;
        wc5Var.f();
        wc5Var.a(canvas, x, y, this);
        float M = gl.M(46.0f) / gl.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        de0Var.setScaleX(wc5Var.b() * f2);
        de0Var.setScaleY(wc5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(ed2 ed2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = ed2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long B1 = y57.B1(groupCallParticipant.peer);
        this.e = B1;
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        na5 na5Var = this.Q;
        int i2 = na5Var.d;
        de0 de0Var = this.d;
        rb0 rb0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User X1 = ce7.s1(k5.a(i2).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            rb0Var.q(X1);
            this.y = cec.k(this.b, true);
            de0Var.getImageReceiver().d = i2;
            de0Var.n(io5.l(pdc.t0, 1, this.b), "50_50", rb0Var, this.b);
        } else {
            TLRPC.Chat M0 = ce7.s1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            rb0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                de0Var.getImageReceiver().d = i2;
                de0Var.n(io5.a(1, this.c), "50_50", rb0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        d85 d85Var = na5Var.n;
        if (ed2Var == null) {
            if (d85Var.d != y57.B1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            ed2 ed2Var2 = d85Var.e;
            if (ed2Var2 != null) {
                z3 = ed2Var2.equals(ed2Var);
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
        pc5 pc5Var = this.J;
        if (pc5Var != null) {
            pc5Var.h = groupCallParticipant;
            pc5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma5.f(boolean):void");
    }

    public de0 getAvatarImageView() {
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

    public hb5 getRenderer() {
        return this.w;
    }

    public ed2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        hb5 hb5Var = this.w;
        if (hb5Var != null) {
            hb5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        pc5 pc5Var;
        super.onAttachedToWindow();
        na5 na5Var = this.Q;
        ha5 ha5Var = na5Var.r;
        if (na5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (ha5Var.l4.size() > 0) {
            pc5Var = (pc5) me4.l(1, ha5Var.l4);
            this.J = pc5Var;
        } else {
            pc5Var = new pc5();
            this.J = pc5Var;
        }
        pc5Var.g = this;
        pc5Var.c = this.G;
        pc5Var.c(false);
        pc5 pc5Var2 = this.J;
        pc5Var2.h = this.h;
        pc5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        wc5 wc5Var = this.K;
        wc5Var.e(this, z);
        if (!this.J.e) {
            wc5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        pc5 pc5Var = this.J;
        if (pc5Var != null) {
            this.Q.r.l4.add(pc5Var);
            pc5 pc5Var2 = this.J;
            pc5Var2.c = null;
            pc5Var2.c(false);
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
        pc5 pc5Var = this.J;
        if (pc5Var != null) {
            pc5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            de0 de0Var = this.d;
            if (i == 0) {
                de0Var.setTranslationY(0.0f);
                de0Var.setScaleX(1.0f);
                de0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                hb5 hb5Var = this.w;
                if (hb5Var != null) {
                    hb5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((de0Var.getMeasuredHeight() / 2.0f) + de0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((gl.M(46.0f) / gl.M(40.0f)) * f2);
            de0Var.setTranslationY((-measuredHeight) * f2);
            de0Var.setScaleX(M);
            de0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            hb5 hb5Var2 = this.w;
            if (hb5Var2 != null) {
                hb5Var2.invalidate();
            }
        }
    }

    public void setRenderer(hb5 hb5Var) {
        this.w = hb5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(pqb.w0(null, pqb.kh, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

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
public final class id5 extends FrameLayout implements otb, kf5 {
    public int E;
    public final TextPaint F;
    public final ej1 G;
    public float H;
    public boolean I;
    public lf5 J;
    public final sf5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final jd5 Q;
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
    public ee5 w;
    public String x;
    public String y;

    public id5(jd5 jd5Var, Context context) {
        super(context);
        this.Q = jd5Var;
        oc0 oc0Var = new oc0((rtb) null);
        this.a = oc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new sf5(ol.M(26.0f), ol.M(29.0f));
        oc0Var.s((int) (ol.M(18.0f) / 1.15f));
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var, sye.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(wtb.w0(null, wtb.kh, false));
        paint2.setColor(wtb.w0(null, wtb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(ol.M(2.0f));
        textPaint.setColor(-1);
        ej1 ej1Var = new ej1((byte) 2, context, this);
        this.G = ej1Var;
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ej1Var, sye.c(24.0f, 24));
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
        jd5 jd5Var = this.Q;
        dd5 dd5Var = jd5Var.r;
        if (!dd5Var.I) {
            ee5 ee5Var = this.w;
            if (z) {
                if (ee5Var == null) {
                    this.w = ee5.c(jd5Var.h, jd5Var.n, null, this, null, this.f, jd5Var.c, dd5Var);
                    return;
                }
                return;
            }
            if (ee5Var != null) {
                ee5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = np8.D(24.0f, getMeasuredWidth() - this.E, 2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ee5 ee5Var = this.w;
        if (ee5Var != null && !ee5Var.b && !ee5Var.r && ee5Var.w && ee5Var.a.d.c.P && ee5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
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
        sf5 sf5Var = this.K;
        sf5Var.f();
        sf5Var.a(canvas, x, y, this);
        float M = ol.M(46.0f) / ol.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        af0Var.setScaleX(sf5Var.b() * f2);
        af0Var.setScaleY(sf5Var.b() * f2);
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
        long B1 = s87.B1(groupCallParticipant.peer);
        this.e = B1;
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        jd5 jd5Var = this.Q;
        int i2 = jd5Var.d;
        af0 af0Var = this.d;
        oc0 oc0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User X1 = yg7.s1(k5.a(i2).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            oc0Var.q(X1);
            this.y = lhc.k(this.b, true);
            af0Var.getImageReceiver().d = i2;
            af0Var.n(cr5.l(xgc.t0, 1, this.b), "50_50", oc0Var, this.b);
        } else {
            TLRPC.Chat M0 = yg7.s1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            oc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                af0Var.getImageReceiver().d = i2;
                af0Var.n(cr5.a(1, this.c), "50_50", oc0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        ya5 ya5Var = jd5Var.n;
        if (me2Var == null) {
            if (ya5Var.d != s87.B1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            me2 me2Var2 = ya5Var.e;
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
        lf5 lf5Var = this.J;
        if (lf5Var != null) {
            lf5Var.h = groupCallParticipant;
            lf5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id5.f(boolean):void");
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

    public ee5 getRenderer() {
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
        ee5 ee5Var = this.w;
        if (ee5Var != null) {
            ee5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        lf5 lf5Var;
        super.onAttachedToWindow();
        jd5 jd5Var = this.Q;
        dd5 dd5Var = jd5Var.r;
        if (jd5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (dd5Var.h4.size() > 0) {
            lf5Var = (lf5) ig4.l(1, dd5Var.h4);
            this.J = lf5Var;
        } else {
            lf5Var = new lf5();
            this.J = lf5Var;
        }
        lf5Var.g = this;
        lf5Var.c = this.G;
        lf5Var.c(false);
        lf5 lf5Var2 = this.J;
        lf5Var2.h = this.h;
        lf5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        sf5 sf5Var = this.K;
        sf5Var.e(this, z);
        if (!this.J.e) {
            sf5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        lf5 lf5Var = this.J;
        if (lf5Var != null) {
            this.Q.r.h4.add(lf5Var);
            lf5 lf5Var2 = this.J;
            lf5Var2.c = null;
            lf5Var2.c(false);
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
        lf5 lf5Var = this.J;
        if (lf5Var != null) {
            lf5Var.a(d);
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
                ee5 ee5Var = this.w;
                if (ee5Var != null) {
                    ee5Var.invalidate();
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
            ee5 ee5Var2 = this.w;
            if (ee5Var2 != null) {
                ee5Var2.invalidate();
            }
        }
    }

    public void setRenderer(ee5 ee5Var) {
        this.w = ee5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(wtb.w0(null, wtb.kh, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

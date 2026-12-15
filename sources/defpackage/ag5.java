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
public final class ag5 extends FrameLayout implements xxb, bi5 {
    public int E;
    public final TextPaint F;
    public final oj1 G;
    public float H;
    public boolean I;
    public ci5 J;
    public final ji5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final bg5 Q;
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
    public wg5 w;
    public String x;
    public String y;

    public ag5(bg5 bg5Var, Context context) {
        super(context);
        this.Q = bg5Var;
        ad0 ad0Var = new ad0((ayb) null);
        this.a = ad0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new ji5(bm.M(26.0f), bm.M(29.0f));
        ad0Var.s((int) (bm.M(18.0f) / 1.15f));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var, j3f.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(eyb.v0(null, eyb.ch, false));
        paint2.setColor(eyb.v0(null, eyb.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(2.0f));
        textPaint.setColor(-1);
        oj1 oj1Var = new oj1((byte) 2, context, this);
        this.G = oj1Var;
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(oj1Var, j3f.c(24.0f, 24));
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
        bg5 bg5Var = this.Q;
        vf5 vf5Var = bg5Var.r;
        if (!vf5Var.I) {
            wg5 wg5Var = this.w;
            if (z) {
                if (wg5Var == null) {
                    this.w = wg5.c(bg5Var.h, bg5Var.n, null, this, null, this.f, bg5Var.c, vf5Var);
                    return;
                }
                return;
            }
            if (wg5Var != null) {
                wg5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = dt8.E(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, bm.M(22.0f) + E, bm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, bm.M(53.0f));
            oj1 oj1Var = this.G;
            if (oj1Var.getDrawable() != null) {
                oj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                oj1Var.draw(canvas);
                oj1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wg5 wg5Var = this.w;
        if (wg5Var != null && !wg5Var.b && !wg5Var.r && wg5Var.w && wg5Var.a.d.c.P && wg5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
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
        ji5 ji5Var = this.K;
        ji5Var.f();
        ji5Var.a(canvas, x, y, this);
        float M = bm.M(46.0f) / bm.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        mf0Var.setScaleX(ji5Var.b() * f2);
        mf0Var.setScaleY(ji5Var.b() * f2);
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
        long C1 = bb7.C1(groupCallParticipant.peer);
        this.e = C1;
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        bg5 bg5Var = this.Q;
        int i2 = bg5Var.d;
        mf0 mf0Var = this.d;
        ad0 ad0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User X1 = mj7.s1(k5.a(i2).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            ad0Var.q(X1);
            this.y = tlc.k(this.b, true);
            mf0Var.getImageReceiver().d = i2;
            mf0Var.n(tt5.l(glc.t0, 1, this.b), "50_50", ad0Var, this.b);
        } else {
            TLRPC.Chat M0 = mj7.s1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            ad0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                mf0Var.getImageReceiver().d = i2;
                mf0Var.n(tt5.a(1, this.c), "50_50", ad0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        rd5 rd5Var = bg5Var.n;
        if (af2Var == null) {
            if (rd5Var.d != bb7.C1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            af2 af2Var2 = rd5Var.e;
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
        ci5 ci5Var = this.J;
        if (ci5Var != null) {
            ci5Var.h = groupCallParticipant;
            ci5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag5.f(boolean):void");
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

    public wg5 getRenderer() {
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
        wg5 wg5Var = this.w;
        if (wg5Var != null) {
            wg5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        ci5 ci5Var;
        super.onAttachedToWindow();
        bg5 bg5Var = this.Q;
        vf5 vf5Var = bg5Var.r;
        if (bg5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (vf5Var.h4.size() > 0) {
            ci5Var = (ci5) jo4.l(1, vf5Var.h4);
            this.J = ci5Var;
        } else {
            ci5Var = new ci5();
            this.J = ci5Var;
        }
        ci5Var.g = this;
        ci5Var.c = this.G;
        ci5Var.c(false);
        ci5 ci5Var2 = this.J;
        ci5Var2.h = this.h;
        ci5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        ji5 ji5Var = this.K;
        ji5Var.e(this, z);
        if (!this.J.e) {
            ji5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        ci5 ci5Var = this.J;
        if (ci5Var != null) {
            this.Q.r.h4.add(ci5Var);
            ci5 ci5Var2 = this.J;
            ci5Var2.c = null;
            ci5Var2.c(false);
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
        ci5 ci5Var = this.J;
        if (ci5Var != null) {
            ci5Var.a(d);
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
                wg5 wg5Var = this.w;
                if (wg5Var != null) {
                    wg5Var.invalidate();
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
            wg5 wg5Var2 = this.w;
            if (wg5Var2 != null) {
                wg5Var2.invalidate();
            }
        }
    }

    public void setRenderer(wg5 wg5Var) {
        this.w = wg5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(eyb.v0(null, eyb.ch, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

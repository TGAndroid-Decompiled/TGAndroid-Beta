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
public final class dm5 extends FrameLayout implements e8c, do5 {
    public int H;
    public final TextPaint I;
    public final hl1 J;
    public float K;
    public boolean L;
    public eo5 M;
    public final lo5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final em5 T;
    public final le0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final yg0 d;
    public long e;
    public gh2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public ym5 w;
    public String x;
    public String y;

    public dm5(em5 em5Var, Context context) {
        super(context);
        this.T = em5Var;
        le0 le0Var = new le0((h8c) null);
        this.a = le0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new lo5(cn.M(26.0f), cn.M(29.0f));
        le0Var.s((int) (cn.M(18.0f) / 1.15f));
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var, mgf.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(l8c.v0(null, l8c.ch, false));
        paint2.setColor(l8c.v0(null, l8c.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(cn.M(2.0f));
        textPaint.setColor(-1);
        hl1 hl1Var = new hl1((byte) 2, context, this);
        this.J = hl1Var;
        hl1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(hl1Var, mgf.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        em5 em5Var = this.T;
        yl5 yl5Var = em5Var.r;
        if (!yl5Var.L) {
            ym5 ym5Var = this.w;
            if (z) {
                if (ym5Var == null) {
                    this.w = ym5.c(em5Var.h, em5Var.n, null, this, null, this.f, em5Var.c, yl5Var);
                    return;
                }
                return;
            }
            if (ym5Var != null) {
                ym5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = j19.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, cn.M(22.0f) + E, cn.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, cn.M(53.0f));
            hl1 hl1Var = this.J;
            if (hl1Var.getDrawable() != null) {
                hl1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                hl1Var.draw(canvas);
                hl1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ym5 ym5Var = this.w;
        if (ym5Var != null && !ym5Var.b && !ym5Var.r && ym5Var.w && ym5Var.a.d.c.S && ym5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = cn.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), this.n);
            d(canvas);
        }
        yg0 yg0Var = this.d;
        float x = yg0Var.getX() + (yg0Var.getMeasuredWidth() / 2);
        float y = yg0Var.getY() + (yg0Var.getMeasuredHeight() / 2);
        lo5 lo5Var = this.N;
        lo5Var.f();
        lo5Var.a(canvas, x, y, this);
        float M = cn.M(46.0f) / cn.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        yg0Var.setScaleX(lo5Var.b() * f2);
        yg0Var.setScaleY(lo5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(gh2 gh2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = gh2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long F1 = fi7.F1(groupCallParticipant.peer);
        this.e = F1;
        int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        em5 em5Var = this.T;
        int i2 = em5Var.d;
        yg0 yg0Var = this.d;
        le0 le0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User a2 = pq7.v1(k5.a(i2).a).a2(Long.valueOf(this.e));
            this.b = a2;
            this.c = null;
            le0Var.q(a2);
            this.y = uwc.k(this.b, true);
            yg0Var.getImageReceiver().d = i2;
            yg0Var.m(xz5.l(hwc.w0, 1, this.b), "50_50", le0Var, this.b);
        } else {
            TLRPC.Chat N0 = pq7.v1(k5.a(i2).a).N0(Long.valueOf(-this.e));
            this.c = N0;
            this.b = null;
            le0Var.p(N0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                yg0Var.getImageReceiver().d = i2;
                yg0Var.m(xz5.a(1, this.c), "50_50", le0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        tj5 tj5Var = em5Var.n;
        if (gh2Var == null) {
            if (tj5Var.d != fi7.F1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.L = z2;
            z3 = z2;
        } else {
            gh2 gh2Var2 = tj5Var.e;
            if (gh2Var2 != null) {
                z3 = gh2Var2.equals(gh2Var);
                this.L = z3;
            } else {
                this.L = false;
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
        eo5 eo5Var = this.M;
        if (eo5Var != null) {
            eo5Var.h = groupCallParticipant;
            eo5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm5.f(boolean):void");
    }

    public yg0 getAvatarImageView() {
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

    public ym5 getRenderer() {
        return this.w;
    }

    public gh2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        ym5 ym5Var = this.w;
        if (ym5Var != null) {
            ym5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override
    public final void onAttachedToWindow() {
        eo5 eo5Var;
        super.onAttachedToWindow();
        em5 em5Var = this.T;
        yl5 yl5Var = em5Var.r;
        if (em5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (yl5Var.k4.size() > 0) {
            eo5Var = (eo5) rl4.n(1, yl5Var.k4);
            this.M = eo5Var;
        } else {
            eo5Var = new eo5();
            this.M = eo5Var;
        }
        eo5Var.g = this;
        eo5Var.c = this.J;
        eo5Var.c(false);
        eo5 eo5Var2 = this.M;
        eo5Var2.h = this.h;
        eo5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        lo5 lo5Var = this.N;
        lo5Var.e(this, z);
        if (!this.M.e) {
            lo5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        eo5 eo5Var = this.M;
        if (eo5Var != null) {
            this.T.r.k4.add(eo5Var);
            eo5 eo5Var2 = this.M;
            eo5Var2.c = null;
            eo5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.I;
        textPaint.setTextSize(cn.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(cn.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        eo5 eo5Var = this.M;
        if (eo5Var != null) {
            eo5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            yg0 yg0Var = this.d;
            if (i == 0) {
                yg0Var.setTranslationY(0.0f);
                yg0Var.setScaleX(1.0f);
                yg0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                ym5 ym5Var = this.w;
                if (ym5Var != null) {
                    ym5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((yg0Var.getMeasuredHeight() / 2.0f) + yg0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((cn.M(46.0f) / cn.M(40.0f)) * f2);
            yg0Var.setTranslationY((-measuredHeight) * f2);
            yg0Var.setScaleX(M);
            yg0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            ym5 ym5Var2 = this.w;
            if (ym5Var2 != null) {
                ym5Var2.invalidate();
            }
        }
    }

    public void setRenderer(ym5 ym5Var) {
        this.w = ym5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(l8c.v0(null, l8c.ch, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

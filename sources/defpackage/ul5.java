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
public final class ul5 extends FrameLayout implements hrd, un5 {
    public int H;
    public final TextPaint I;
    public final bl1 J;
    public float K;
    public boolean L;
    public vn5 M;
    public final co5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final vl5 T;
    public final je0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final vg0 d;
    public long e;
    public xg2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public pm5 w;
    public String x;
    public String y;

    public ul5(vl5 vl5Var, Context context) {
        super(context);
        this.T = vl5Var;
        je0 je0Var = new je0((krd) null);
        this.a = je0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new co5(an.M(26.0f), an.M(29.0f));
        je0Var.s((int) (an.M(18.0f) / 1.15f));
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var, tzg.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(ord.v0(null, ord.ch, false));
        paint2.setColor(ord.v0(null, ord.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(an.M(2.0f));
        textPaint.setColor(-1);
        bl1 bl1Var = new bl1((byte) 2, context, this);
        this.J = bl1Var;
        bl1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(bl1Var, tzg.c(24.0f, 24));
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
        vl5 vl5Var = this.T;
        pl5 pl5Var = vl5Var.r;
        if (!pl5Var.L) {
            pm5 pm5Var = this.w;
            if (z) {
                if (pm5Var == null) {
                    this.w = pm5.c(vl5Var.h, vl5Var.n, null, this, null, this.f, vl5Var.c, pl5Var);
                    return;
                }
                return;
            }
            if (pm5Var != null) {
                pm5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = g19.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, an.M(22.0f) + E, an.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, an.M(53.0f));
            bl1 bl1Var = this.J;
            if (bl1Var.getDrawable() != null) {
                bl1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                bl1Var.draw(canvas);
                bl1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pm5 pm5Var = this.w;
        if (pm5Var != null && !pm5Var.b && !pm5Var.r && pm5Var.w && pm5Var.a.d.c.S && pm5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = an.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), this.n);
            d(canvas);
        }
        vg0 vg0Var = this.d;
        float x = vg0Var.getX() + (vg0Var.getMeasuredWidth() / 2);
        float y = vg0Var.getY() + (vg0Var.getMeasuredHeight() / 2);
        co5 co5Var = this.N;
        co5Var.f();
        co5Var.a(canvas, x, y, this);
        float M = an.M(46.0f) / an.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        vg0Var.setScaleX(co5Var.b() * f2);
        vg0Var.setScaleY(co5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(xg2 xg2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = xg2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long F1 = vh7.F1(groupCallParticipant.peer);
        this.e = F1;
        int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        vl5 vl5Var = this.T;
        int i2 = vl5Var.d;
        vg0 vg0Var = this.d;
        je0 je0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User b2 = kq7.w1(k5.a(i2).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            je0Var.q(b2);
            this.y = zfe.k(this.b, true);
            vg0Var.getImageReceiver().d = i2;
            vg0Var.m(oz5.l(mfe.w0, 1, this.b), "50_50", je0Var, this.b);
        } else {
            TLRPC.Chat O0 = kq7.w1(k5.a(i2).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            je0Var.p(O0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                vg0Var.getImageReceiver().d = i2;
                vg0Var.m(oz5.a(1, this.c), "50_50", je0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        kj5 kj5Var = vl5Var.n;
        if (xg2Var == null) {
            if (kj5Var.d != vh7.F1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.L = z2;
            z3 = z2;
        } else {
            xg2 xg2Var2 = kj5Var.e;
            if (xg2Var2 != null) {
                z3 = xg2Var2.equals(xg2Var);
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
        vn5 vn5Var = this.M;
        if (vn5Var != null) {
            vn5Var.h = groupCallParticipant;
            vn5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.f(boolean):void");
    }

    public vg0 getAvatarImageView() {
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

    public pm5 getRenderer() {
        return this.w;
    }

    public xg2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        pm5 pm5Var = this.w;
        if (pm5Var != null) {
            pm5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override
    public final void onAttachedToWindow() {
        vn5 vn5Var;
        super.onAttachedToWindow();
        vl5 vl5Var = this.T;
        pl5 pl5Var = vl5Var.r;
        if (vl5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (pl5Var.k4.size() > 0) {
            vn5Var = (vn5) kl4.n(1, pl5Var.k4);
            this.M = vn5Var;
        } else {
            vn5Var = new vn5();
            this.M = vn5Var;
        }
        vn5Var.g = this;
        vn5Var.c = this.J;
        vn5Var.c(false);
        vn5 vn5Var2 = this.M;
        vn5Var2.h = this.h;
        vn5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        co5 co5Var = this.N;
        co5Var.e(this, z);
        if (!this.M.e) {
            co5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        vn5 vn5Var = this.M;
        if (vn5Var != null) {
            this.T.r.k4.add(vn5Var);
            vn5 vn5Var2 = this.M;
            vn5Var2.c = null;
            vn5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.I;
        textPaint.setTextSize(an.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(an.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        vn5 vn5Var = this.M;
        if (vn5Var != null) {
            vn5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            vg0 vg0Var = this.d;
            if (i == 0) {
                vg0Var.setTranslationY(0.0f);
                vg0Var.setScaleX(1.0f);
                vg0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                pm5 pm5Var = this.w;
                if (pm5Var != null) {
                    pm5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((vg0Var.getMeasuredHeight() / 2.0f) + vg0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((an.M(46.0f) / an.M(40.0f)) * f2);
            vg0Var.setTranslationY((-measuredHeight) * f2);
            vg0Var.setScaleX(M);
            vg0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            pm5 pm5Var2 = this.w;
            if (pm5Var2 != null) {
                pm5Var2.invalidate();
            }
        }
    }

    public void setRenderer(pm5 pm5Var) {
        this.w = pm5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(ord.v0(null, ord.ch, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
public final class ut3 extends View {
    public float H;
    public boolean I;
    public final sn J;
    public boolean K;
    public float L;
    public final sn M;
    public final sn N;
    public final RectF O;
    public final RectF P;
    public final RectF Q;
    public final RectF R;
    public boolean S;
    public tt3 T;
    public Runnable U;
    public final Paint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final m61 h;
    public ic9 n;
    public final StaticLayout r;
    public final float s;
    public final float w;
    public StaticLayout x;
    public float y;

    public ut3(Context context, String str) {
        super(context);
        float f;
        float f2;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.c = textPaint2;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        Paint paint4 = new Paint(1);
        this.f = paint4;
        this.h = new m61(this);
        this.I = false;
        this.J = new sn(0.0f, this, 0L, 350L, i63.h);
        this.K = true;
        this.L = 0.0f;
        this.M = new sn(this);
        this.N = new sn(this);
        this.O = new RectF();
        this.P = new RectF();
        this.Q = new RectF();
        this.R = new RectF();
        paint.setColor(1509949440);
        textPaint.setColor(-1);
        textPaint2.setColor(-1);
        paint2.setColor(-869783512);
        paint3.setColor(-1);
        paint4.setColor(872415231);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(nm.M(4.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setStrokeWidth(nm.M(4.0f));
        textPaint.setTextSize(nm.M(14.0f));
        textPaint2.setTextSize(nm.O(14.66f));
        StaticLayout staticLayout = new StaticLayout(str, textPaint, nm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.r = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = staticLayout.getLineWidth(0);
        } else {
            f = 0.0f;
        }
        this.s = f;
        if (staticLayout.getLineCount() > 0) {
            f2 = staticLayout.getLineLeft(0);
        } else {
            f2 = 0.0f;
        }
        this.w = f2;
        this.I = true;
        invalidate();
    }

    public final void a() {
        tt3 tt3Var = this.T;
        if (tt3Var != null) {
            nm.r(tt3Var);
            this.T = null;
        }
        this.I = false;
        invalidate();
    }

    public final void b(int i, int i2, String str) {
        float f;
        ic9 ic9Var = this.n;
        if (ic9Var != null) {
            ic9Var.setCallback(null);
            this.n.y(true);
        }
        ic9 ic9Var2 = new ic9(i, nm.M(36.0f), nm.M(36.0f));
        this.n = ic9Var2;
        ic9Var2.setCallback(this);
        this.n.start();
        StaticLayout staticLayout = new StaticLayout(str, this.c, nm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.x = staticLayout;
        float f2 = 0.0f;
        if (staticLayout.getLineCount() > 0) {
            f = this.x.getLineWidth(0);
        } else {
            f = 0.0f;
        }
        this.y = f;
        if (this.x.getLineCount() > 0) {
            f2 = this.x.getLineLeft(0);
        }
        this.H = f2;
        this.K = false;
        invalidate();
        tt3 tt3Var = this.T;
        if (tt3Var != null) {
            nm.r(tt3Var);
        }
        tt3 tt3Var2 = new tt3(this, (byte) 1);
        this.T = tt3Var2;
        nm.i3(tt3Var2, i2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        RectF rectF;
        float f6;
        int saveCount = canvas.getSaveCount();
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f7 = this.J.f(false, f);
        if (this.K) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        float f8 = this.M.f(false, f2);
        float f9 = 1.0f - f8;
        Paint paint = this.a;
        paint.setAlpha((int) (90.0f * f9 * f7));
        Canvas canvas2 = canvas;
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float max = Math.max(this.s, nm.M(54.0f)) + nm.M(42.0f);
        int M = nm.M(111.0f);
        StaticLayout staticLayout = this.r;
        float height = staticLayout.getHeight() + M;
        RectF rectF2 = this.O;
        rectF2.set((getWidth() - max) / 2.0f, (getHeight() - height) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + height) / 2.0f);
        float M2 = nm.M(74.0f) + this.y;
        float M3 = nm.M(48.0f);
        RectF rectF3 = this.P;
        rectF3.set((getWidth() - M2) / 2.0f, (getHeight() - M3) / 2.0f, (getWidth() + M2) / 2.0f, (getHeight() + M3) / 2.0f);
        RectF rectF4 = this.Q;
        nm.Z1(f8, rectF2, rectF3, rectF4);
        int i = (f7 > 1.0f ? 1 : (f7 == 1.0f ? 0 : -1));
        if (i < 0 && this.K) {
            f3 = 42.0f;
            RectF rectF5 = this.R;
            rectF5.set(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() / 2.0f, getHeight() / 2.0f);
            nm.Z1(f7, rectF5, rectF4, rectF4);
        } else {
            f3 = 42.0f;
        }
        if (i < 0 && !this.K) {
            canvas2.scale(nm.V1(0.8f, 1.0f, f7), nm.V1(0.8f, 1.0f, f7), rectF4.centerX(), rectF4.centerY());
        }
        Paint paint2 = this.d;
        paint2.setAlpha((int) (204.0f * f7));
        canvas2.drawRoundRect(rectF4, nm.M(10.0f), nm.M(10.0f), paint2);
        canvas2.save();
        canvas2.clipRect(rectF4);
        if (f8 < 1.0f) {
            float f10 = f9 * f7;
            float f11 = this.N.f(false, this.L);
            float centerX = rectF2.centerX();
            float M4 = rectF2.top + nm.M(48.0f);
            float M5 = nm.M(25.0f);
            Paint paint3 = this.f;
            paint3.setAlpha((int) (51.0f * f10));
            canvas2.drawCircle(centerX, M4, M5, paint3);
            RectF rectF6 = nm.P;
            f6 = 255.0f;
            rectF6.set(centerX - M5, M4 - M5, centerX + M5, M5 + M4);
            int i2 = (int) (f10 * 255.0f);
            Paint paint4 = this.e;
            paint4.setAlpha(i2);
            paint4.setStrokeWidth(nm.M(4.0f));
            f4 = f7;
            f5 = 2.0f;
            rectF = rectF3;
            canvas.drawArc(rectF6, -90.0f, 360.0f * f11, false, paint4);
            float a = this.h.a(0.15f);
            canvas.save();
            canvas.scale(a, a, centerX, M4);
            paint4.setStrokeWidth(nm.M(3.4f));
            canvas.drawLine(centerX - nm.M(7.0f), M4 - nm.M(7.0f), nm.M(7.0f) + centerX, nm.M(7.0f) + M4, paint4);
            canvas2 = canvas;
            canvas2.drawLine(centerX - nm.M(7.0f), M4 + nm.M(7.0f), centerX + nm.M(7.0f), M4 - nm.M(7.0f), paint4);
            canvas2.restore();
            canvas2.save();
            canvas2.translate((rectF2.left + nm.M(21.0f)) - this.w, (rectF2.bottom - nm.M(18.0f)) - staticLayout.getHeight());
            this.b.setAlpha(i2);
            staticLayout.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = f7;
            f5 = 2.0f;
            rectF = rectF3;
            f6 = 255.0f;
        }
        if (f8 > 0.0f) {
            float f12 = f4 * f8;
            ic9 ic9Var = this.n;
            if (ic9Var != null) {
                ic9Var.setAlpha((int) (f12 * f6));
                this.n.setBounds((int) (rectF.left + nm.M(9.0f)), (int) (rectF.top + nm.M(6.0f)), (int) (rectF.left + nm.M(45.0f)), (int) (rectF.top + nm.M(f3)));
                this.n.draw(canvas2);
            }
            if (this.x != null) {
                canvas2.save();
                y69.m(this.x.getHeight(), f5, rectF.centerY(), (rectF.left + nm.M(52.0f)) - this.H, canvas2);
                this.c.setAlpha((int) (f12 * f6));
                this.x.draw(canvas2);
                canvas2.restore();
            }
        }
        canvas2.restoreToCount(saveCount);
        if (f4 <= 0.0f && !this.I && !this.S) {
            this.S = true;
            post(new tt3(this, (byte) 0));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.Q.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        m61 m61Var = this.h;
        if (action == 0 && (this.K || contains)) {
            m61Var.c(contains);
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (m61Var.i) {
                if (contains) {
                    if (this.K) {
                        Runnable runnable = this.U;
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        a();
                    }
                }
                m61Var.c(false);
                return true;
            }
        } else if (motionEvent.getAction() == 3) {
            m61Var.c(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnCancelListener(Runnable runnable) {
        this.U = runnable;
    }

    public void setProgress(float f) {
        this.L = f;
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.n && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public ut3(Context context) {
        this(context, fj6.M0(2131746451, null));
    }
}

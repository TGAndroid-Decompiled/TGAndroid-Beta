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
public final class fs3 extends View {
    public float E;
    public boolean F;
    public final tm G;
    public boolean H;
    public float I;
    public final tm J;
    public final tm K;
    public final RectF L;
    public final RectF M;
    public final RectF N;
    public final RectF O;
    public boolean P;
    public es3 Q;
    public Runnable R;
    public final Paint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final t51 h;
    public k79 n;
    public final StaticLayout r;
    public final float s;
    public final float w;
    public StaticLayout x;
    public float y;

    public fs3(Context context, String str) {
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
        this.h = new t51(this);
        this.F = false;
        this.G = new tm(0.0f, this, 0L, 350L, j63.h);
        this.H = true;
        this.I = 0.0f;
        this.J = new tm(this);
        this.K = new tm(this);
        this.L = new RectF();
        this.M = new RectF();
        this.N = new RectF();
        this.O = new RectF();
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
        paint3.setStrokeWidth(ol.M(4.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setStrokeWidth(ol.M(4.0f));
        textPaint.setTextSize(ol.M(14.0f));
        textPaint2.setTextSize(ol.O(14.66f));
        StaticLayout staticLayout = new StaticLayout(str, textPaint, ol.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        this.F = true;
        invalidate();
    }

    public final void a() {
        es3 es3Var = this.Q;
        if (es3Var != null) {
            ol.r(es3Var);
            this.Q = null;
        }
        this.F = false;
        invalidate();
    }

    public final void b(int i, int i2, String str) {
        float f;
        k79 k79Var = this.n;
        if (k79Var != null) {
            k79Var.setCallback(null);
            this.n.y(true);
        }
        k79 k79Var2 = new k79(i, ol.M(36.0f), ol.M(36.0f));
        this.n = k79Var2;
        k79Var2.setCallback(this);
        this.n.start();
        StaticLayout staticLayout = new StaticLayout(str, this.c, ol.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        this.E = f2;
        this.H = false;
        invalidate();
        es3 es3Var = this.Q;
        if (es3Var != null) {
            ol.r(es3Var);
        }
        es3 es3Var2 = new es3(this, (byte) 1);
        this.Q = es3Var2;
        ol.e3(es3Var2, i2);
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
        if (this.F) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.G.e(false, f);
        if (this.H) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        float e2 = this.J.e(false, f2);
        float f7 = 1.0f - e2;
        Paint paint = this.a;
        paint.setAlpha((int) (90.0f * f7 * e));
        Canvas canvas2 = canvas;
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float max = Math.max(this.s, ol.M(54.0f)) + ol.M(42.0f);
        int M = ol.M(111.0f);
        StaticLayout staticLayout = this.r;
        float height = staticLayout.getHeight() + M;
        RectF rectF2 = this.L;
        rectF2.set((getWidth() - max) / 2.0f, (getHeight() - height) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + height) / 2.0f);
        float M2 = ol.M(74.0f) + this.y;
        float M3 = ol.M(48.0f);
        RectF rectF3 = this.M;
        rectF3.set((getWidth() - M2) / 2.0f, (getHeight() - M3) / 2.0f, (getWidth() + M2) / 2.0f, (getHeight() + M3) / 2.0f);
        RectF rectF4 = this.N;
        ol.W1(e2, rectF2, rectF3, rectF4);
        int i = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        if (i < 0 && this.H) {
            f3 = 42.0f;
            RectF rectF5 = this.O;
            rectF5.set(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() / 2.0f, getHeight() / 2.0f);
            ol.W1(e, rectF5, rectF4, rectF4);
        } else {
            f3 = 42.0f;
        }
        if (i < 0 && !this.H) {
            canvas2.scale(ol.S1(0.8f, 1.0f, e), ol.S1(0.8f, 1.0f, e), rectF4.centerX(), rectF4.centerY());
        }
        Paint paint2 = this.d;
        paint2.setAlpha((int) (204.0f * e));
        canvas2.drawRoundRect(rectF4, ol.M(10.0f), ol.M(10.0f), paint2);
        canvas2.save();
        canvas2.clipRect(rectF4);
        if (e2 < 1.0f) {
            float f8 = f7 * e;
            float e3 = this.K.e(false, this.I);
            float centerX = rectF2.centerX();
            float M4 = rectF2.top + ol.M(48.0f);
            float M5 = ol.M(25.0f);
            Paint paint3 = this.f;
            paint3.setAlpha((int) (51.0f * f8));
            canvas2.drawCircle(centerX, M4, M5, paint3);
            RectF rectF6 = ol.P;
            f6 = 255.0f;
            rectF6.set(centerX - M5, M4 - M5, centerX + M5, M5 + M4);
            int i2 = (int) (f8 * 255.0f);
            Paint paint4 = this.e;
            paint4.setAlpha(i2);
            paint4.setStrokeWidth(ol.M(4.0f));
            f4 = e;
            f5 = 2.0f;
            rectF = rectF3;
            canvas.drawArc(rectF6, -90.0f, 360.0f * e3, false, paint4);
            float a = this.h.a(0.15f);
            canvas.save();
            canvas.scale(a, a, centerX, M4);
            paint4.setStrokeWidth(ol.M(3.4f));
            canvas.drawLine(centerX - ol.M(7.0f), M4 - ol.M(7.0f), ol.M(7.0f) + centerX, ol.M(7.0f) + M4, paint4);
            canvas2 = canvas;
            canvas2.drawLine(centerX - ol.M(7.0f), M4 + ol.M(7.0f), centerX + ol.M(7.0f), M4 - ol.M(7.0f), paint4);
            canvas2.restore();
            canvas2.save();
            canvas2.translate((rectF2.left + ol.M(21.0f)) - this.w, (rectF2.bottom - ol.M(18.0f)) - staticLayout.getHeight());
            this.b.setAlpha(i2);
            staticLayout.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = e;
            f5 = 2.0f;
            rectF = rectF3;
            f6 = 255.0f;
        }
        if (e2 > 0.0f) {
            float f9 = f4 * e2;
            k79 k79Var = this.n;
            if (k79Var != null) {
                k79Var.setAlpha((int) (f9 * f6));
                this.n.setBounds((int) (rectF.left + ol.M(9.0f)), (int) (rectF.top + ol.M(6.0f)), (int) (rectF.left + ol.M(45.0f)), (int) (rectF.top + ol.M(f3)));
                this.n.draw(canvas2);
            }
            if (this.x != null) {
                canvas2.save();
                cn9.n(this.x.getHeight(), f5, rectF.centerY(), (rectF.left + ol.M(52.0f)) - this.E, canvas2);
                this.c.setAlpha((int) (f9 * f6));
                this.x.draw(canvas2);
                canvas2.restore();
            }
        }
        canvas2.restoreToCount(saveCount);
        if (f4 <= 0.0f && !this.F && !this.P) {
            this.P = true;
            post(new es3(this, (byte) 0));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.N.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        t51 t51Var = this.h;
        if (action == 0 && (this.H || contains)) {
            t51Var.c(contains);
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (t51Var.i) {
                if (contains) {
                    if (this.H) {
                        Runnable runnable = this.R;
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        a();
                    }
                }
                t51Var.c(false);
                return true;
            }
        } else if (motionEvent.getAction() == 3) {
            t51Var.c(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnCancelListener(Runnable runnable) {
        this.R = runnable;
    }

    public void setProgress(float f) {
        this.I = f;
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.n && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public fs3(Context context) {
        this(context, of6.M0(2131746634, null));
    }
}

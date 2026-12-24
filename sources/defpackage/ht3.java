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
public final class ht3 extends View {
    public float E;
    public boolean F;
    public final gn G;
    public boolean H;
    public float I;
    public final gn J;
    public final gn K;
    public final RectF L;
    public final RectF M;
    public final RectF N;
    public final RectF O;
    public boolean P;
    public gt3 Q;
    public Runnable R;
    public final Paint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final b61 h;
    public cd9 n;
    public final StaticLayout r;
    public final float s;
    public final float w;
    public StaticLayout x;
    public float y;

    public ht3(Context context, String str) {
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
        this.h = new b61(this);
        this.F = false;
        this.G = new gn(0.0f, this, 0L, 350L, a73.h);
        this.H = true;
        this.I = 0.0f;
        this.J = new gn(this);
        this.K = new gn(this);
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
        paint3.setStrokeWidth(bm.M(4.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setStrokeWidth(bm.M(4.0f));
        textPaint.setTextSize(bm.M(14.0f));
        textPaint2.setTextSize(bm.O(14.66f));
        StaticLayout staticLayout = new StaticLayout(str, textPaint, bm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        gt3 gt3Var = this.Q;
        if (gt3Var != null) {
            bm.r(gt3Var);
            this.Q = null;
        }
        this.F = false;
        invalidate();
    }

    public final void b(int i, int i2, String str) {
        float f;
        cd9 cd9Var = this.n;
        if (cd9Var != null) {
            cd9Var.setCallback(null);
            this.n.y(true);
        }
        cd9 cd9Var2 = new cd9(i, bm.M(36.0f), bm.M(36.0f));
        this.n = cd9Var2;
        cd9Var2.setCallback(this);
        this.n.start();
        StaticLayout staticLayout = new StaticLayout(str, this.c, bm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        gt3 gt3Var = this.Q;
        if (gt3Var != null) {
            bm.r(gt3Var);
        }
        gt3 gt3Var2 = new gt3(this, (byte) 1);
        this.Q = gt3Var2;
        bm.h3(gt3Var2, i2);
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
        float f7 = this.G.f(false, f);
        if (this.H) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        float f8 = this.J.f(false, f2);
        float f9 = 1.0f - f8;
        Paint paint = this.a;
        paint.setAlpha((int) (90.0f * f9 * f7));
        Canvas canvas2 = canvas;
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float max = Math.max(this.s, bm.M(54.0f)) + bm.M(42.0f);
        int M = bm.M(111.0f);
        StaticLayout staticLayout = this.r;
        float height = staticLayout.getHeight() + M;
        RectF rectF2 = this.L;
        rectF2.set((getWidth() - max) / 2.0f, (getHeight() - height) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + height) / 2.0f);
        float M2 = bm.M(74.0f) + this.y;
        float M3 = bm.M(48.0f);
        RectF rectF3 = this.M;
        rectF3.set((getWidth() - M2) / 2.0f, (getHeight() - M3) / 2.0f, (getWidth() + M2) / 2.0f, (getHeight() + M3) / 2.0f);
        RectF rectF4 = this.N;
        bm.Z1(f8, rectF2, rectF3, rectF4);
        int i = (f7 > 1.0f ? 1 : (f7 == 1.0f ? 0 : -1));
        if (i < 0 && this.H) {
            f3 = 42.0f;
            RectF rectF5 = this.O;
            rectF5.set(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() / 2.0f, getHeight() / 2.0f);
            bm.Z1(f7, rectF5, rectF4, rectF4);
        } else {
            f3 = 42.0f;
        }
        if (i < 0 && !this.H) {
            canvas2.scale(bm.V1(0.8f, 1.0f, f7), bm.V1(0.8f, 1.0f, f7), rectF4.centerX(), rectF4.centerY());
        }
        Paint paint2 = this.d;
        paint2.setAlpha((int) (204.0f * f7));
        canvas2.drawRoundRect(rectF4, bm.M(10.0f), bm.M(10.0f), paint2);
        canvas2.save();
        canvas2.clipRect(rectF4);
        if (f8 < 1.0f) {
            float f10 = f9 * f7;
            float f11 = this.K.f(false, this.I);
            float centerX = rectF2.centerX();
            float M4 = rectF2.top + bm.M(48.0f);
            float M5 = bm.M(25.0f);
            Paint paint3 = this.f;
            paint3.setAlpha((int) (51.0f * f10));
            canvas2.drawCircle(centerX, M4, M5, paint3);
            RectF rectF6 = bm.P;
            f6 = 255.0f;
            rectF6.set(centerX - M5, M4 - M5, centerX + M5, M5 + M4);
            int i2 = (int) (f10 * 255.0f);
            Paint paint4 = this.e;
            paint4.setAlpha(i2);
            paint4.setStrokeWidth(bm.M(4.0f));
            f4 = f7;
            f5 = 2.0f;
            rectF = rectF3;
            canvas.drawArc(rectF6, -90.0f, 360.0f * f11, false, paint4);
            float a = this.h.a(0.15f);
            canvas.save();
            canvas.scale(a, a, centerX, M4);
            paint4.setStrokeWidth(bm.M(3.4f));
            canvas.drawLine(centerX - bm.M(7.0f), M4 - bm.M(7.0f), bm.M(7.0f) + centerX, bm.M(7.0f) + M4, paint4);
            canvas2 = canvas;
            canvas2.drawLine(centerX - bm.M(7.0f), M4 + bm.M(7.0f), centerX + bm.M(7.0f), M4 - bm.M(7.0f), paint4);
            canvas2.restore();
            canvas2.save();
            canvas2.translate((rectF2.left + bm.M(21.0f)) - this.w, (rectF2.bottom - bm.M(18.0f)) - staticLayout.getHeight());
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
            cd9 cd9Var = this.n;
            if (cd9Var != null) {
                cd9Var.setAlpha((int) (f12 * f6));
                this.n.setBounds((int) (rectF.left + bm.M(9.0f)), (int) (rectF.top + bm.M(6.0f)), (int) (rectF.left + bm.M(45.0f)), (int) (rectF.top + bm.M(f3)));
                this.n.draw(canvas2);
            }
            if (this.x != null) {
                canvas2.save();
                nu9.n(this.x.getHeight(), f5, rectF.centerY(), (rectF.left + bm.M(52.0f)) - this.E, canvas2);
                this.c.setAlpha((int) (f12 * f6));
                this.x.draw(canvas2);
                canvas2.restore();
            }
        }
        canvas2.restoreToCount(saveCount);
        if (f4 <= 0.0f && !this.F && !this.P) {
            this.P = true;
            post(new gt3(this, (byte) 0));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.N.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        b61 b61Var = this.h;
        if (action == 0 && (this.H || contains)) {
            b61Var.c(contains);
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (b61Var.i) {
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
                b61Var.c(false);
                return true;
            }
        } else if (motionEvent.getAction() == 3) {
            b61Var.c(false);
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

    public ht3(Context context) {
        this(context, wi6.M0(2131746512, null));
    }
}

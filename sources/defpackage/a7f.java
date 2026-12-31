package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
public final class a7f extends FrameLayout implements vx5 {
    public final wf0 a;
    public final Paint b;
    public boolean c;
    public StaticLayout d;
    public StaticLayout e;
    public StaticLayout f;
    public String h;
    public boolean n;
    public boolean r;
    public boolean s;
    public Drawable w;
    public Drawable x;
    public final b7f y;

    public a7f(b7f b7fVar, Context context) {
        super(context);
        this.y = b7fVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        addView(wf0Var, g2i.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override
    public final void c(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void d(Canvas canvas, float f) {
        int u0 = ave.u0(ave.X5, this.y.e);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), paint);
        draw(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout;
        float f;
        float f2;
        float f3;
        int i;
        Drawable drawable;
        Drawable drawable2;
        b7f b7fVar = this.y;
        TextPaint textPaint = b7fVar.t0;
        wue wueVar = b7fVar.e;
        int i2 = (getTranslationY() > 0.0f ? 1 : (getTranslationY() == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 != 0) {
            paint.setColor(ave.u0(ave.X5, wueVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(ave.q1(0.06f, ave.u0(ave.A6, wueVar)));
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), paint);
        }
        int M = pm.M(12.0f);
        int width = getWidth() - pm.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(pm.M(26.0f) + M, ((pm.M(20.0f) - this.d.getHeight()) / 2.0f) + pm.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - staticLayout.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((pm.M(20.0f) - this.f.getHeight()) / 2.0f) + pm.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - pm.M(6.0f);
        } else {
            f = f4;
        }
        int u0 = ave.u0(ave.s6, wueVar);
        if (this.r && (drawable2 = this.x) != null) {
            drawable2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M2 = pm.M(13.0f);
            int i3 = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i3 - M2, pm.M(14.0f), i3, pm.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= pm.M(6.0f) + M2;
        } else {
            f2 = 12.0f;
            f3 = 2.0f;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M3 = pm.M(f2);
            int i4 = (int) f;
            this.w.setBounds(i4 - M3, pm.M(14.0f), i4, pm.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, pm.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(pm.M(23.0f), textPaint.measureText(this.h) + pm.M(14.0f));
            if (this.n) {
                i = ave.P8;
            } else {
                i = ave.O8;
            }
            paint.setColor(ave.u0(i, wueVar));
            RectF rectF2 = pm.P;
            rectF2.set(f4 - max, pm.M(34.0f), f4, pm.M(57.0f));
            canvas2.drawRoundRect(rectF2, pm.M(11.5f), pm.M(11.5f), paint);
            textPaint.setColor(ave.u0(ave.Q8, wueVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (this.c && !this.s) {
            paint.setColor(ave.u0(ave.X6, wueVar));
            canvas2.drawRect(M, getHeight() - 1, f4, getHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        StaticLayout staticLayout = this.e;
        if (staticLayout != null && staticLayout.getText().length() > 0) {
            i3 = this.e.getHeight();
        } else {
            i3 = 0;
        }
        int M = pm.M(34.0f) + i3;
        if (i3 > pm.M(24.0f)) {
            f = 6.0f;
        } else {
            f = 10.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(48.0f), pm.M(f) + M), 1073741824));
    }

    @Override
    public final void setScrimHidden(boolean z) {
        of4.a(this, z);
    }

    @Override
    public final void setTranslationY(float f) {
        boolean z;
        boolean z2 = false;
        if (getTranslationY() != 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (f != 0.0f) {
            z2 = true;
        }
        if (z != z2) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}

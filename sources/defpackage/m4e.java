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
public final class m4e extends FrameLayout implements x66 {
    public final vg0 a;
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
    public final n4e y;

    public m4e(n4e n4eVar, Context context) {
        super(context);
        this.y = n4eVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        addView(vg0Var, tzg.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        int u0 = ord.u0(ord.X5, this.y.e);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), paint);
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
        n4e n4eVar = this.y;
        TextPaint textPaint = n4eVar.t0;
        krd krdVar = n4eVar.e;
        int i2 = (getTranslationY() > 0.0f ? 1 : (getTranslationY() == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 != 0) {
            paint.setColor(ord.u0(ord.X5, krdVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(ord.q1(0.06f, ord.u0(ord.A6, krdVar)));
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), paint);
        }
        int M = an.M(12.0f);
        int width = getWidth() - an.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(an.M(26.0f) + M, ((an.M(20.0f) - this.d.getHeight()) / 2.0f) + an.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - staticLayout.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((an.M(20.0f) - this.f.getHeight()) / 2.0f) + an.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - an.M(6.0f);
        } else {
            f = f4;
        }
        int u0 = ord.u0(ord.s6, krdVar);
        if (this.r && (drawable2 = this.x) != null) {
            drawable2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M2 = an.M(13.0f);
            int i3 = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i3 - M2, an.M(14.0f), i3, an.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= an.M(6.0f) + M2;
        } else {
            f2 = 12.0f;
            f3 = 2.0f;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M3 = an.M(f2);
            int i4 = (int) f;
            this.w.setBounds(i4 - M3, an.M(14.0f), i4, an.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, an.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(an.M(23.0f), textPaint.measureText(this.h) + an.M(14.0f));
            if (this.n) {
                i = ord.P8;
            } else {
                i = ord.O8;
            }
            paint.setColor(ord.u0(i, krdVar));
            RectF rectF2 = an.P;
            rectF2.set(f4 - max, an.M(34.0f), f4, an.M(57.0f));
            canvas2.drawRoundRect(rectF2, an.M(11.5f), an.M(11.5f), paint);
            textPaint.setColor(ord.u0(ord.Q8, krdVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (this.c && !this.s) {
            paint.setColor(ord.u0(ord.X6, krdVar));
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
        int M = an.M(34.0f) + i3;
        if (i3 > an.M(24.0f)) {
            f = 6.0f;
        } else {
            f = 10.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(an.M(48.0f), an.M(f) + M), 1073741824));
    }

    @Override
    public final void setScrimHidden(boolean z) {
        kl4.b(this, z);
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

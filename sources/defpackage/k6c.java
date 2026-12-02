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
public final class k6c extends FrameLayout implements by5 {
    public final af0 a;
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
    public final l6c y;

    public k6c(l6c l6cVar, Context context) {
        super(context);
        this.y = l6cVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        addView(af0Var, tye.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        int v0 = xtb.v0(xtb.d6, this.y.e);
        Paint paint = this.b;
        paint.setColor(v0);
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), paint);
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
        l6c l6cVar = this.y;
        TextPaint textPaint = l6cVar.q0;
        stb stbVar = l6cVar.e;
        int i2 = (getTranslationY() > 0.0f ? 1 : (getTranslationY() == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 != 0) {
            paint.setColor(xtb.v0(xtb.d6, stbVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(xtb.p1(0.06f, xtb.v0(xtb.G6, stbVar)));
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), paint);
        }
        int M = ol.M(12.0f);
        int width = getWidth() - ol.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(ol.M(26.0f) + M, ((ol.M(20.0f) - this.d.getHeight()) / 2.0f) + ol.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - staticLayout.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((ol.M(20.0f) - this.f.getHeight()) / 2.0f) + ol.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - ol.M(6.0f);
        } else {
            f = f4;
        }
        int v0 = xtb.v0(xtb.y6, stbVar);
        if (this.r && (drawable2 = this.x) != null) {
            drawable2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            int M2 = ol.M(13.0f);
            int i3 = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i3 - M2, ol.M(14.0f), i3, ol.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= ol.M(6.0f) + M2;
        } else {
            f2 = 12.0f;
            f3 = 2.0f;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            int M3 = ol.M(f2);
            int i4 = (int) f;
            this.w.setBounds(i4 - M3, ol.M(14.0f), i4, ol.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, ol.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(ol.M(23.0f), textPaint.measureText(this.h) + ol.M(14.0f));
            if (this.n) {
                i = xtb.V8;
            } else {
                i = xtb.U8;
            }
            paint.setColor(xtb.v0(i, stbVar));
            RectF rectF2 = ol.P;
            rectF2.set(f4 - max, ol.M(34.0f), f4, ol.M(57.0f));
            canvas2.drawRoundRect(rectF2, ol.M(11.5f), ol.M(11.5f), paint);
            textPaint.setColor(xtb.v0(xtb.W8, stbVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (this.c && !this.s) {
            paint.setColor(xtb.v0(xtb.d7, stbVar));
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
        int M = ol.M(34.0f) + i3;
        if (i3 > ol.M(24.0f)) {
            f = 6.0f;
        } else {
            f = 10.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(48.0f), ol.M(f) + M), 1073741824));
    }

    @Override
    public final void setScrimHidden(boolean z) {
        jg4.a(this, z);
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

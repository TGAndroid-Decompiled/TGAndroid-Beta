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
public final class r5c extends FrameLayout implements gx5 {
    public final ne0 a;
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
    public final s5c y;

    public r5c(s5c s5cVar, Context context) {
        super(context);
        this.y = s5cVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        addView(ne0Var, vxe.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        int v0 = etb.v0(etb.d6, this.y.e);
        Paint paint = this.b;
        paint.setColor(v0);
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), paint);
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
        s5c s5cVar = this.y;
        TextPaint textPaint = s5cVar.q0;
        atb atbVar = s5cVar.e;
        int i2 = (getTranslationY() > 0.0f ? 1 : (getTranslationY() == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 != 0) {
            paint.setColor(etb.v0(etb.d6, atbVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(etb.p1(0.06f, etb.v0(etb.G6, atbVar)));
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), paint);
        }
        int M = gl.M(12.0f);
        int width = getWidth() - gl.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(gl.M(26.0f) + M, ((gl.M(20.0f) - this.d.getHeight()) / 2.0f) + gl.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - staticLayout.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((gl.M(20.0f) - this.f.getHeight()) / 2.0f) + gl.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - gl.M(6.0f);
        } else {
            f = f4;
        }
        int v0 = etb.v0(etb.y6, atbVar);
        if (this.r && (drawable2 = this.x) != null) {
            drawable2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            int M2 = gl.M(13.0f);
            int i3 = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i3 - M2, gl.M(14.0f), i3, gl.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= gl.M(6.0f) + M2;
        } else {
            f2 = 12.0f;
            f3 = 2.0f;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            int M3 = gl.M(f2);
            int i4 = (int) f;
            this.w.setBounds(i4 - M3, gl.M(14.0f), i4, gl.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, gl.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(gl.M(23.0f), textPaint.measureText(this.h) + gl.M(14.0f));
            if (this.n) {
                i = etb.V8;
            } else {
                i = etb.U8;
            }
            paint.setColor(etb.v0(i, atbVar));
            RectF rectF2 = gl.P;
            rectF2.set(f4 - max, gl.M(34.0f), f4, gl.M(57.0f));
            canvas2.drawRoundRect(rectF2, gl.M(11.5f), gl.M(11.5f), paint);
            textPaint.setColor(etb.v0(etb.W8, atbVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (this.c && !this.s) {
            paint.setColor(etb.v0(etb.d7, atbVar));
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
        int M = gl.M(34.0f) + i3;
        if (i3 > gl.M(24.0f)) {
            f = 6.0f;
        } else {
            f = 10.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(48.0f), gl.M(f) + M), 1073741824));
    }

    @Override
    public final void setScrimHidden(boolean z) {
        nf4.a(this, z);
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

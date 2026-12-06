package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class sla extends Drawable {
    public final Paint a;
    public final d99 b;
    public final Drawable c;
    public final nvb d;
    public int e;
    public int f;
    public int g;

    public sla(Context context, View view, boolean z, int i, nvb nvbVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = 255;
        this.d = nvbVar;
        this.e = svb.w0(svb.Wk, nvbVar);
        this.f = svb.w0(svb.Xk, nvbVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, ul.M(56.0f), ul.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (z) {
            d99 d99Var = new d99(2131624235, ul.M(42.0f), ul.M(42.0f), true, null);
            this.b = d99Var;
            d99Var.N(view);
            ul.f3(new gm1(d99Var, (byte) 8), 450L);
            this.c = null;
            return;
        }
        this.b = null;
        Drawable e = f10.e(context, i);
        this.c = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = this.a;
        nvb nvbVar = this.d;
        try {
            int w0 = svb.w0(svb.Wk, nvbVar);
            int w02 = svb.w0(svb.Xk, nvbVar);
            if (w0 != this.e || w02 != this.f) {
                this.e = w0;
                this.f = w02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, ul.M(56.0f), ul.M(56.0f), new int[]{w0, w02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getBounds().width(), getBounds().height());
        paint.setAlpha(this.g);
        float min = (this.g / 255.0f) * (Math.min(getBounds().width(), getBounds().height()) / 2.0f);
        canvas.drawRoundRect(rectF, min, min, paint);
        canvas.restore();
        Drawable drawable = this.b;
        if (drawable != null) {
            f = 20.0f;
        } else {
            f = 15.0f;
        }
        int M = ul.M(f);
        Rect rect = ul.Q;
        rect.set(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
        if (drawable == null) {
            drawable = this.c;
        }
        if (drawable != null) {
            drawable.setBounds(rect);
            drawable.setAlpha(this.g);
            drawable.draw(canvas);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return ul.M(56.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return ul.M(56.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.g = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

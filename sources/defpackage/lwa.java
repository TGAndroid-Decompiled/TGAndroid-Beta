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
public final class lwa extends Drawable {
    public final Paint a;
    public final vi9 b;
    public final Drawable c;
    public final z6c d;
    public int e;
    public int f;
    public int g;

    public lwa(Context context, View view, boolean z, int i, z6c z6cVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = 255;
        this.d = z6cVar;
        this.e = d7c.u0(d7c.Qk, z6cVar);
        this.f = d7c.u0(d7c.Rk, z6cVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, cn.M(56.0f), cn.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (z) {
            vi9 vi9Var = new vi9(2131624249, cn.M(42.0f), cn.M(42.0f), true, null);
            this.b = vi9Var;
            vi9Var.N(view);
            cn.h3(new l55(vi9Var, (byte) 8), 450L);
            this.c = null;
            return;
        }
        this.b = null;
        Drawable e = y50.e(context, i);
        this.c = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = this.a;
        z6c z6cVar = this.d;
        try {
            int u0 = d7c.u0(d7c.Qk, z6cVar);
            int u02 = d7c.u0(d7c.Rk, z6cVar);
            if (u0 != this.e || u02 != this.f) {
                this.e = u0;
                this.f = u02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, cn.M(56.0f), cn.M(56.0f), new int[]{u0, u02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = cn.P;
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
        int M = cn.M(f);
        Rect rect = cn.Q;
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
        return cn.M(56.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return cn.M(56.0f);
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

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
public final class hla extends Drawable {
    public final Paint a;
    public final u89 b;
    public final Drawable c;
    public final hvb d;
    public int e;
    public int f;
    public int g;

    public hla(Context context, View view, boolean z, int i, hvb hvbVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = 255;
        this.d = hvbVar;
        this.e = lvb.v0(lvb.Yk, hvbVar);
        this.f = lvb.v0(lvb.Zk, hvbVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, pl.M(56.0f), pl.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (z) {
            u89 u89Var = new u89(2131624234, pl.M(42.0f), pl.M(42.0f), true, null);
            this.b = u89Var;
            u89Var.N(view);
            pl.f3(new am1(u89Var, (byte) 8), 450L);
            this.c = null;
            return;
        }
        this.b = null;
        Drawable e = a10.e(context, i);
        this.c = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = this.a;
        hvb hvbVar = this.d;
        try {
            int v0 = lvb.v0(lvb.Yk, hvbVar);
            int v02 = lvb.v0(lvb.Zk, hvbVar);
            if (v0 != this.e || v02 != this.f) {
                this.e = v0;
                this.f = v02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, pl.M(56.0f), pl.M(56.0f), new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = pl.P;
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
        int M = pl.M(f);
        Rect rect = pl.Q;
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
        return pl.M(56.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return pl.M(56.0f);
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

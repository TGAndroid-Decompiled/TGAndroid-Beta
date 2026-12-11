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
public final class ima extends Drawable {
    public final Paint a;
    public final z99 b;
    public final Drawable c;
    public final ewb d;
    public int e;
    public int f;
    public int g;

    public ima(Context context, View view, boolean z, int i, ewb ewbVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = 255;
        this.d = ewbVar;
        this.e = jwb.w0(jwb.Wk, ewbVar);
        this.f = jwb.w0(jwb.Xk, ewbVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, am.M(56.0f), am.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (z) {
            z99 z99Var = new z99(2131624235, am.M(42.0f), am.M(42.0f), true, null);
            this.b = z99Var;
            z99Var.N(view);
            am.g3(new im1(z99Var, (byte) 8), 450L);
            this.c = null;
            return;
        }
        this.b = null;
        Drawable e = j10.e(context, i);
        this.c = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = this.a;
        ewb ewbVar = this.d;
        try {
            int w0 = jwb.w0(jwb.Wk, ewbVar);
            int w02 = jwb.w0(jwb.Xk, ewbVar);
            if (w0 != this.e || w02 != this.f) {
                this.e = w0;
                this.f = w02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, am.M(56.0f), am.M(56.0f), new int[]{w0, w02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = am.P;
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
        int M = am.M(f);
        Rect rect = am.Q;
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
        return am.M(56.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return am.M(56.0f);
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

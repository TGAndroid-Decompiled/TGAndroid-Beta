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
public final class hja extends Drawable {
    public final Paint a;
    public final o69 b;
    public final Drawable c;
    public final vsb d;
    public int e;
    public int f;
    public int g;

    public hja(Context context, View view, boolean z, int i, vsb vsbVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = 255;
        this.d = vsbVar;
        this.e = zsb.v0(zsb.Yk, vsbVar);
        this.f = zsb.v0(zsb.Zk, vsbVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, gl.M(56.0f), gl.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (z) {
            o69 o69Var = new o69(2131624234, gl.M(42.0f), gl.M(42.0f), true, null);
            this.b = o69Var;
            o69Var.M(view);
            gl.e3(new nl1(o69Var, (byte) 8), 450L);
            this.c = null;
            return;
        }
        this.b = null;
        Drawable e = m00.e(context, i);
        this.c = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = this.a;
        vsb vsbVar = this.d;
        try {
            int v0 = zsb.v0(zsb.Yk, vsbVar);
            int v02 = zsb.v0(zsb.Zk, vsbVar);
            if (v0 != this.e || v02 != this.f) {
                this.e = v0;
                this.f = v02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, gl.M(56.0f), gl.M(56.0f), new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = gl.P;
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
        int M = gl.M(f);
        Rect rect = gl.Q;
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
        return gl.M(56.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return gl.M(56.0f);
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

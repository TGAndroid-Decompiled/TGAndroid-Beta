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
public final class gha extends Drawable {
    public final Paint a;
    public final q49 b;
    public final Drawable c;
    public final wqb d;
    public int e;
    public int f;
    public int g;

    public gha(Context context, View view, boolean z, int i, wqb wqbVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = 255;
        this.d = wqbVar;
        this.e = brb.v0(brb.Yk, wqbVar);
        this.f = brb.v0(brb.Zk, wqbVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, hm.L(56.0f), hm.L(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (z) {
            q49 q49Var = new q49(2131624232, hm.L(42.0f), hm.L(42.0f), true, null);
            this.b = q49Var;
            q49Var.M(view);
            hm.d3(new zl1(q49Var, (byte) 8), 450L);
            this.c = null;
            return;
        }
        this.b = null;
        Drawable e = b10.e(context, i);
        this.c = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = this.a;
        wqb wqbVar = this.d;
        try {
            int v0 = brb.v0(brb.Yk, wqbVar);
            int v02 = brb.v0(brb.Zk, wqbVar);
            if (v0 != this.e || v02 != this.f) {
                this.e = v0;
                this.f = v02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, hm.L(56.0f), hm.L(56.0f), new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = hm.P;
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
        int L = hm.L(f);
        Rect rect = hm.Q;
        rect.set(getBounds().centerX() - L, getBounds().centerY() - L, getBounds().centerX() + L, getBounds().centerY() + L);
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
        return hm.L(56.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return hm.L(56.0f);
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

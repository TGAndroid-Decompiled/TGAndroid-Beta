package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
public final class sxb extends Drawable {
    public bo0 a;
    public int b;
    public int c;
    public int f;
    public xa5 j;
    public boolean l;
    public float m;
    public float d = 1.0f;
    public final RectF e = new RectF();
    public final Paint g = new Paint(1);
    public final ab5 h = new ab5();
    public final float[] i = new float[8];
    public int k = n9c.b;

    public final void a() {
        this.k = n9c.b;
        bo0 bo0Var = this.a;
        if (bo0Var == null) {
            return;
        }
        this.b = l8c.q1(this.d, bo0Var.k0());
        this.c = l8c.q1(this.d, this.a.F0());
        this.j = new xa5(cn.O(1.0f), this.b, cn.O(0.6666667f), this.c, 0.0f, 0, 1.0f, 1.0f, 1.0f, 0.0f);
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.k != n9c.b) {
            try {
                a();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float min = (Math.min(getBounds().width(), getBounds().height()) / 2.0f) - this.f;
        RectF rectF = this.e;
        rectF.set(centerX - min, centerY - min, centerX + min, centerY + min);
        if (this.l) {
            rectF.set(getBounds());
            min = this.m;
        }
        Paint paint = this.g;
        if (Color.alpha(paint.getColor()) > 0) {
            canvas.drawCircle(centerX, centerY, min, paint);
        }
        if (this.j != null) {
            Arrays.fill(this.i, min);
            this.h.a(canvas, rectF.left, rectF.top, rectF.right, rectF.bottom, this.i, this.j, 1.0f);
        }
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.d = i / 255.0f;
        a();
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

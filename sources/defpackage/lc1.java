package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class lc1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final t69 h;
    public final lgb i;
    public final lgb j;

    public lc1(lgb lgbVar, lgb lgbVar2) {
        this.j = lgbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = lgbVar2;
        t69 t69Var = new t69(2131623976, gl.M(28.0f), gl.M(28.0f), false, null);
        this.h = t69Var;
        t69Var.p0 = true;
        paint.setColor(-2406842);
        t69Var.a0 = true;
        t69Var.L(-2406842, "Cup Red");
        t69Var.L(-2406842, "Box");
        t69Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        t69 t69Var = this.h;
        if (z) {
            t69Var.setAlpha((int) (this.b * 255.0f * this.c));
        }
        Paint paint = this.a;
        paint.setAlpha((int) (this.b * 255.0f * this.c));
        long currentTimeMillis = System.currentTimeMillis() - this.d;
        if (!this.e && !this.g) {
            float f = this.b - (((float) currentTimeMillis) / 600.0f);
            this.b = f;
            if (f <= 0.0f) {
                this.b = 0.0f;
                this.e = true;
            }
        } else {
            float f2 = (((float) currentTimeMillis) / 600.0f) + this.b;
            this.b = f2;
            if (f2 >= 1.0f) {
                this.b = 1.0f;
                this.e = false;
            }
        }
        this.d = System.currentTimeMillis();
        t69Var.setBounds(getBounds());
        if (this.g) {
            t69Var.draw(canvas);
        }
        if (!this.g || !t69Var.p()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), gl.M(5.0f), paint);
        }
        this.j.invalidate();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.c = i / 255.0f;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

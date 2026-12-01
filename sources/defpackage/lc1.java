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
    public final o69 h;
    public final hgb i;
    public final hgb j;

    public lc1(hgb hgbVar, hgb hgbVar2) {
        this.j = hgbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = hgbVar2;
        o69 o69Var = new o69(2131623976, gl.M(28.0f), gl.M(28.0f), false, null);
        this.h = o69Var;
        o69Var.p0 = true;
        paint.setColor(-2406842);
        o69Var.a0 = true;
        o69Var.L(-2406842, "Cup Red");
        o69Var.L(-2406842, "Box");
        o69Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        o69 o69Var = this.h;
        if (z) {
            o69Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        o69Var.setBounds(getBounds());
        if (this.g) {
            o69Var.draw(canvas);
        }
        if (!this.g || !o69Var.p()) {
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

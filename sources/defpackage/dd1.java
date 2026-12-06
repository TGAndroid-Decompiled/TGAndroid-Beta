package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class dd1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final d99 h;
    public final ajb i;
    public final ajb j;

    public dd1(ajb ajbVar, ajb ajbVar2) {
        this.j = ajbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = ajbVar2;
        d99 d99Var = new d99(2131623976, ul.M(28.0f), ul.M(28.0f), false, null);
        this.h = d99Var;
        d99Var.p0 = true;
        paint.setColor(-2406842);
        d99Var.a0 = true;
        d99Var.M(-2406842, "Cup Red");
        d99Var.M(-2406842, "Box");
        d99Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        d99 d99Var = this.h;
        if (z) {
            d99Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        d99Var.setBounds(getBounds());
        if (this.g) {
            d99Var.draw(canvas);
        }
        if (!this.g || !d99Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), ul.M(5.0f), paint);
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

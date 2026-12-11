package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class id1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final z99 h;
    public final rjb i;
    public final rjb j;

    public id1(rjb rjbVar, rjb rjbVar2) {
        this.j = rjbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = rjbVar2;
        z99 z99Var = new z99(2131623976, am.M(28.0f), am.M(28.0f), false, null);
        this.h = z99Var;
        z99Var.p0 = true;
        paint.setColor(-2406842);
        z99Var.a0 = true;
        z99Var.M(-2406842, "Cup Red");
        z99Var.M(-2406842, "Box");
        z99Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        z99 z99Var = this.h;
        if (z) {
            z99Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        z99Var.setBounds(getBounds());
        if (this.g) {
            z99Var.draw(canvas);
        }
        if (!this.g || !z99Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), am.M(5.0f), paint);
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

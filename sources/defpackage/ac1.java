package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class ac1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final j49 h;
    public final zdb i;
    public final zdb j;

    public ac1(zdb zdbVar, zdb zdbVar2) {
        this.j = zdbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = zdbVar2;
        j49 j49Var = new j49(2131623976, gl.M(28.0f), gl.M(28.0f), false, null);
        this.h = j49Var;
        j49Var.p0 = true;
        paint.setColor(-2406842);
        j49Var.a0 = true;
        j49Var.L(-2406842, "Cup Red");
        j49Var.L(-2406842, "Box");
        j49Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        j49 j49Var = this.h;
        if (z) {
            j49Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        j49Var.setBounds(getBounds());
        if (this.g) {
            j49Var.draw(canvas);
        }
        if (!this.g || !j49Var.p()) {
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

package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class ad1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final q49 h;
    public final ieb i;
    public final ieb j;

    public ad1(ieb iebVar, ieb iebVar2) {
        this.j = iebVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = iebVar2;
        q49 q49Var = new q49(2131623976, hm.L(28.0f), hm.L(28.0f), false, null);
        this.h = q49Var;
        q49Var.p0 = true;
        paint.setColor(-2406842);
        q49Var.a0 = true;
        q49Var.L(-2406842, "Cup Red");
        q49Var.L(-2406842, "Box");
        q49Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        q49 q49Var = this.h;
        if (z) {
            q49Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        q49Var.setBounds(getBounds());
        if (this.g) {
            q49Var.draw(canvas);
        }
        if (!this.g || !q49Var.p()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), hm.L(5.0f), paint);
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

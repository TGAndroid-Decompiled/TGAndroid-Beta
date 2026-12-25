package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class af1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final vi9 h;
    public final kub i;
    public final kub j;

    public af1(kub kubVar, kub kubVar2) {
        this.j = kubVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = kubVar2;
        vi9 vi9Var = new vi9(2131623976, cn.M(28.0f), cn.M(28.0f), false, null);
        this.h = vi9Var;
        vi9Var.q0 = true;
        paint.setColor(-2406842);
        vi9Var.d0 = true;
        vi9Var.M(-2406842, "Cup Red");
        vi9Var.M(-2406842, "Box");
        vi9Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        vi9 vi9Var = this.h;
        if (z) {
            vi9Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        vi9Var.setBounds(getBounds());
        if (this.g) {
            vi9Var.draw(canvas);
        }
        if (!this.g || !vi9Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), cn.M(5.0f), paint);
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

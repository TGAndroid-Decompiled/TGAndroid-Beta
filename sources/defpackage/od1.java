package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class od1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final ic9 h;
    public final ilb i;
    public final ilb j;

    public od1(ilb ilbVar, ilb ilbVar2) {
        this.j = ilbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = ilbVar2;
        ic9 ic9Var = new ic9(2131623976, nm.M(28.0f), nm.M(28.0f), false, null);
        this.h = ic9Var;
        ic9Var.q0 = true;
        paint.setColor(-2406842);
        ic9Var.d0 = true;
        ic9Var.M(-2406842, "Cup Red");
        ic9Var.M(-2406842, "Box");
        ic9Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        ic9 ic9Var = this.h;
        if (z) {
            ic9Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        ic9Var.setBounds(getBounds());
        if (this.g) {
            ic9Var.draw(canvas);
        }
        if (!this.g || !ic9Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), nm.M(5.0f), paint);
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

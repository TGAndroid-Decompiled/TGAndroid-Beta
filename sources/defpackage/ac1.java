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
    public final p59 h;
    public final gfb i;
    public final gfb j;

    public ac1(gfb gfbVar, gfb gfbVar2) {
        this.j = gfbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = gfbVar2;
        p59 p59Var = new p59(2131623976, hl.M(28.0f), hl.M(28.0f), false, null);
        this.h = p59Var;
        p59Var.p0 = true;
        paint.setColor(-2406842);
        p59Var.a0 = true;
        p59Var.L(-2406842, "Cup Red");
        p59Var.L(-2406842, "Box");
        p59Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        p59 p59Var = this.h;
        if (z) {
            p59Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        p59Var.setBounds(getBounds());
        if (this.g) {
            p59Var.draw(canvas);
        }
        if (!this.g || !p59Var.p()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), hl.M(5.0f), paint);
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

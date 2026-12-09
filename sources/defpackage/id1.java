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
    public final ia9 h;
    public final wjb i;
    public final wjb j;

    public id1(wjb wjbVar, wjb wjbVar2) {
        this.j = wjbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = wjbVar2;
        ia9 ia9Var = new ia9(2131623976, bm.M(28.0f), bm.M(28.0f), false, null);
        this.h = ia9Var;
        ia9Var.p0 = true;
        paint.setColor(-2406842);
        ia9Var.a0 = true;
        ia9Var.M(-2406842, "Cup Red");
        ia9Var.M(-2406842, "Box");
        ia9Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        ia9 ia9Var = this.h;
        if (z) {
            ia9Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        ia9Var.setBounds(getBounds());
        if (this.g) {
            ia9Var.draw(canvas);
        }
        if (!this.g || !ia9Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), bm.M(5.0f), paint);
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

package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
public final class v15 extends Drawable {
    public final int a;
    public final RectF b;
    public final Path c;
    public final Paint d;
    public final n7b e;
    public boolean f;
    public sk4 g;
    public cm3 h;
    public boolean i;

    public v15(int i, int i2) {
        this.b = new RectF();
        this.c = new Path();
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = i;
        paint.setColor(i2);
        if (Build.VERSION.SDK_INT >= 29) {
            this.e = new n7b(1, 25);
        } else {
            this.e = null;
        }
    }

    public final void a() {
        boolean z;
        if (this.e != null && this.i && wc6.e(131072)) {
            z = true;
        } else {
            z = false;
        }
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            dj2 d = dj2.d();
            sk4 sk4Var = new sk4(this, (byte) 22);
            this.g = sk4Var;
            d.a(15, sk4Var);
        } else {
            dj2.d().g(this.g);
        }
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.drawPath(this.c, this.d);
        n7b n7bVar = this.e;
        if (n7bVar != null) {
            if (this.f || !this.i) {
                canvas.save();
                canvas.clipPath(this.c);
                if (this.g == null) {
                    n7bVar.d();
                }
                n7bVar.a(canvas, this.a);
                canvas.restore();
                if (this.g == null) {
                    invalidateSelf();
                }
            }
        }
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float min = Math.min(rect.width(), rect.height()) / 2.0f;
        RectF rectF = this.b;
        rectF.set(rect);
        this.c.rewind();
        this.c.addRoundRect(rectF, min, min, Path.Direction.CW);
        n7b n7bVar = this.e;
        if (n7bVar != null) {
            n7bVar.g(rectF);
        }
    }

    @Override
    public final void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }

    public v15(int i) {
        this(qo2.o(i, 128), i);
    }
}

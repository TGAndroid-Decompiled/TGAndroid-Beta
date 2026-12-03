package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
public final class h15 extends Drawable {
    public final int a;
    public final RectF b;
    public final Path c;
    public final Paint d;
    public final q5b e;
    public boolean f;
    public vl4 g;
    public xl3 h;
    public boolean i;

    public h15(int i, int i2) {
        this.b = new RectF();
        this.c = new Path();
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = i;
        paint.setColor(i2);
        if (Build.VERSION.SDK_INT >= 29) {
            this.e = new q5b(1, 25);
        } else {
            this.e = null;
        }
    }

    public final void a() {
        boolean z;
        if (this.e != null && this.i && hc6.e(131072)) {
            z = true;
        } else {
            z = false;
        }
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            zi2 d = zi2.d();
            vl4 vl4Var = new vl4(this, (byte) 21);
            this.g = vl4Var;
            d.a(15, vl4Var);
        } else {
            zi2.d().g(this.g);
        }
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.drawPath(this.c, this.d);
        q5b q5bVar = this.e;
        if (q5bVar != null) {
            if (this.f || !this.i) {
                canvas.save();
                canvas.clipPath(this.c);
                if (this.g == null) {
                    q5bVar.d();
                }
                q5bVar.a(canvas, this.a);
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
        q5b q5bVar = this.e;
        if (q5bVar != null) {
            q5bVar.g(rectF);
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

    public h15(int i) {
        this(mo2.o(i, 128), i);
    }
}

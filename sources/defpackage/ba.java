package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class ba extends Drawable {
    public final byte a;
    public int b;
    public Object c;

    public ba(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                return;
            default:
                this.b = 255;
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                uo8 uo8Var = (uo8) this.c;
                Drawable drawable = ord.L4;
                Rect bounds = getBounds();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > 0 && !bounds.isEmpty()) {
                    float f = intrinsicWidth;
                    float min = Math.min(1.0f, ((bounds.width() * 0.4f) * uo8Var.e0) / f) / uo8Var.e0;
                    int i = intrinsicWidth / 2;
                    int centerX = bounds.centerX() - i;
                    int centerY = bounds.centerY() - i;
                    drawable.setBounds(centerX, centerY, centerX + intrinsicWidth, intrinsicWidth + centerY);
                    drawable.setAlpha(this.b);
                    canvas.save();
                    float f2 = f / 2.0f;
                    canvas.scale(min, min, centerX + f2, centerY + f2);
                    drawable.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), Math.min(getBounds().width(), getBounds().height()) / 2.0f, (Paint) this.c);
                return;
        }
    }

    @Override
    public final int getAlpha() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            default:
                return super.getAlpha();
        }
    }

    @Override
    public final ColorFilter getColorFilter() {
        switch (this.a) {
            case 0:
                return (ColorFilter) this.c;
            default:
                return super.getColorFilter();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 3:
                return this.b;
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 3:
                return this.b;
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -1;
            case 1:
            case 2:
                return -3;
            default:
                return -2;
        }
    }

    @Override
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                this.b = i;
                return;
            case 1:
                if (this.b != i) {
                    this.b = i;
                    ((c00) this.c).run();
                    return;
                }
                return;
            case 2:
                this.b = i;
                return;
            default:
                ((Paint) this.c).setAlpha(i);
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                this.c = colorFilter;
                return;
            case 1:
            case 2:
            default:
                return;
        }
    }

    public ba(uo8 uo8Var) {
        this.a = (byte) 2;
        this.c = uo8Var;
        this.b = 255;
    }

    public ba(c00 c00Var) {
        this.a = (byte) 1;
        this.b = 255;
        this.c = c00Var;
    }

    private final void a(Canvas canvas) {
    }

    private final void b(Canvas canvas) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    private final void d(ColorFilter colorFilter) {
    }

    private final void e(ColorFilter colorFilter) {
    }
}

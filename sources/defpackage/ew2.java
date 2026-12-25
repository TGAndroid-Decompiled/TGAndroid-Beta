package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;
public final class ew2 extends o24 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public fw2 c;
    public fw2 d;
    public io e;
    public io f;
    public fw2 g;
    public fw2 h;

    public static void c(Canvas canvas, fw2 fw2Var, Rect rect, float f) {
        Paint paint;
        int i2;
        Bitmap bitmap = (Bitmap) fw2.e.get(fw2Var.c);
        if (bitmap != null) {
            if (fw2Var.d) {
                paint = gw2.b;
            } else {
                paint = i;
            }
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i3 < 0) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = 255;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (i3 < 0) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override
    public final boolean a() {
        fw2 fw2Var = this.c;
        SparseArray sparseArray = fw2.e;
        if (sparseArray.indexOfKey(fw2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        if (!a()) {
            this.c.a();
            this.d.a();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds;
        int i2;
        int i3;
        int i4;
        int i5;
        if (!a()) {
            b();
            Paint paint = s24.d;
            paint.setColor(this.b);
            Rect bounds2 = getBounds();
            canvas.drawCircle(bounds2.centerX(), bounds2.centerY(), bounds2.width() * 0.4f, paint);
            return;
        }
        if (this.a) {
            Rect bounds3 = getBounds();
            int centerX = bounds3.centerX();
            int centerY = bounds3.centerY();
            boolean z = this.a;
            if (z) {
                i2 = s24.c;
            } else {
                i2 = s24.b;
            }
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            if (z) {
                i3 = s24.c;
            } else {
                i3 = s24.b;
            }
            bounds.right = (i3 / 2) + centerX;
            if (z) {
                i4 = s24.c;
            } else {
                i4 = s24.b;
            }
            bounds.top = centerY - (i4 / 2);
            if (z) {
                i5 = s24.c;
            } else {
                i5 = s24.b;
            }
            bounds.bottom = (i5 / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (!canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            if (this.g != null) {
                io ioVar = this.e;
                if (ioVar == null) {
                    io ioVar2 = new io(0.0f, new dd2(this, (byte) 17), 0L, 320L, k93.g);
                    this.e = ioVar2;
                    ioVar = ioVar2;
                }
                float f = ioVar.f(false, 1.0f);
                c(canvas, this.g, rect, Math.min(1.0f, f * 1.5f));
                c(canvas, this.c, rect, 1.0f - f);
                if (f >= 1.0f) {
                    this.c = this.g;
                    this.g = null;
                }
            } else {
                c(canvas, this.c, rect, 1.0f);
            }
            if (this.h != null) {
                io ioVar3 = this.f;
                if (ioVar3 == null) {
                    io ioVar4 = new io(0.0f, new dd2(this, (byte) 17), 0L, 320L, k93.g);
                    this.f = ioVar4;
                    ioVar3 = ioVar4;
                }
                float f2 = ioVar3.f(false, 1.0f);
                c(canvas, this.h, rect, Math.min(1.0f, 1.5f * f2));
                c(canvas, this.d, rect, 1.0f - f2);
                if (f2 >= 1.0f) {
                    this.d = this.h;
                    this.h = null;
                    return;
                }
                return;
            }
            c(canvas, this.d, rect, 1.0f);
        }
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i2) {
        i.setAlpha(i2);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

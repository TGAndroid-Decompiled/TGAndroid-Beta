package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;
public final class dv2 extends i14 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public ev2 c;
    public ev2 d;
    public hn e;
    public hn f;
    public ev2 g;
    public ev2 h;

    public static void c(Canvas canvas, ev2 ev2Var, Rect rect, float f) {
        Paint paint;
        int i2;
        Bitmap bitmap = (Bitmap) ev2.e.get(ev2Var.c);
        if (bitmap != null) {
            if (ev2Var.d) {
                paint = fv2.b;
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
        ev2 ev2Var = this.c;
        SparseArray sparseArray = ev2.e;
        if (sparseArray.indexOfKey(ev2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0) {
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
            Paint paint = m14.d;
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
                i2 = m14.c;
            } else {
                i2 = m14.b;
            }
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            if (z) {
                i3 = m14.c;
            } else {
                i3 = m14.b;
            }
            bounds.right = (i3 / 2) + centerX;
            if (z) {
                i4 = m14.c;
            } else {
                i4 = m14.b;
            }
            bounds.top = centerY - (i4 / 2);
            if (z) {
                i5 = m14.c;
            } else {
                i5 = m14.b;
            }
            bounds.bottom = (i5 / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (!canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            if (this.g != null) {
                hn hnVar = this.e;
                if (hnVar == null) {
                    hn hnVar2 = new hn(0.0f, new og2(this, (byte) 14), 0L, 320L, i83.g);
                    this.e = hnVar2;
                    hnVar = hnVar2;
                }
                float e = hnVar.e(false, 1.0f);
                c(canvas, this.g, rect, Math.min(1.0f, e * 1.5f));
                c(canvas, this.c, rect, 1.0f - e);
                if (e >= 1.0f) {
                    this.c = this.g;
                    this.g = null;
                }
            } else {
                c(canvas, this.c, rect, 1.0f);
            }
            if (this.h != null) {
                hn hnVar3 = this.f;
                if (hnVar3 == null) {
                    hn hnVar4 = new hn(0.0f, new og2(this, (byte) 14), 0L, 320L, i83.g);
                    this.f = hnVar4;
                    hnVar3 = hnVar4;
                }
                float e2 = hnVar3.e(false, 1.0f);
                c(canvas, this.h, rect, Math.min(1.0f, 1.5f * e2));
                c(canvas, this.d, rect, 1.0f - e2);
                if (e2 >= 1.0f) {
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

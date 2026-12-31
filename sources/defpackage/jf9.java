package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class jf9 extends Drawable {
    public final al3 e;
    public final al3 f;
    public float h;
    public float i;
    public final Rect a = new Rect();
    public final t43 b = dv3.b;
    public final int c = pm.M(24.0f);
    public final int d = pm.M(24.0f);
    public long g = -1;

    public jf9() {
        al3 al3Var = new al3();
        this.e = al3Var;
        al3Var.b.setColor(-2130706433);
        al3 al3Var2 = new al3();
        this.f = al3Var2;
        al3Var2.b.setColor(-2130706433);
    }

    public final void a(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        Rect rect = this.a;
        rect.left = (int) (pm.M(2.0f) * this.h);
        int M = bounds.bottom - ((int) (pm.M(6.0f) * this.i));
        rect.bottom = M;
        rect.right = bounds.right - rect.left;
        rect.top = M - ((int) (pm.M(4.0f) * this.i));
        al3 al3Var = this.f;
        al3Var.setBounds(rect);
        al3Var.draw(canvas);
        int M2 = pm.M(12.0f);
        rect.right = M2;
        rect.left = M2;
        int M3 = pm.M(8.0f);
        rect.bottom = M3;
        rect.top = M3;
        rect.inset(-pm.M(pm.Y1(interpolation, 10, 11)), -pm.M(pm.Y1(interpolation, 2, 3)));
        al3 al3Var2 = this.e;
        al3Var2.setBounds(rect);
        al3Var2.setAlpha(pm.Y1(interpolation, 128, 255));
        al3Var2.draw(canvas);
    }

    public final void b(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        Rect rect = this.a;
        rect.left = (int) (pm.M(2.0f) * this.h);
        int M = bounds.bottom - ((int) (pm.M(6.0f) * this.i));
        rect.bottom = M;
        rect.right = bounds.right - rect.left;
        rect.top = M - ((int) (pm.M(4.0f) * this.i));
        rect.offset(0, pm.M(pm.Y1(interpolation, 0, -8)));
        al3 al3Var = this.f;
        al3Var.setBounds(rect);
        al3Var.draw(canvas);
        rect.left = (int) (pm.O(pm.Y1(interpolation, 1, 2)) * this.h);
        int O = (int) (pm.O(pm.Y1(interpolation, 5, 6)) * this.i);
        rect.top = O;
        rect.right = bounds.right - rect.left;
        rect.bottom = O + ((int) (pm.O(pm.Y1(interpolation, 6, 4)) * this.i));
        rect.offset(0, pm.M(pm.Y1(interpolation, 0, 8)));
        al3 al3Var2 = this.e;
        al3Var2.setBounds(rect);
        al3Var2.setAlpha(255);
        al3Var2.draw(canvas);
    }

    public final void c(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        Rect rect = this.a;
        rect.left = (int) (pm.M(2.0f) * this.h);
        int M = bounds.bottom - ((int) (pm.M(6.0f) * this.i));
        rect.bottom = M;
        rect.right = bounds.right - rect.left;
        rect.top = M - ((int) (pm.M(4.0f) * this.i));
        rect.offset(0, pm.M(-8.0f));
        al3 al3Var = this.f;
        al3Var.setBounds(rect);
        al3Var.draw(canvas);
        rect.left = (int) (pm.O(2.0f) * this.h);
        int O = (int) (pm.O(6.0f) * this.i);
        rect.top = O;
        rect.right = bounds.right - rect.left;
        rect.bottom = O + ((int) (pm.O(4.0f) * this.i));
        rect.offset(0, pm.M(8.0f));
        al3 al3Var2 = this.e;
        al3Var2.setBounds(rect);
        al3Var2.setAlpha(pm.Y1(interpolation, 255, 128));
        al3Var2.draw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.g > 0) {
            int currentTimeMillis = (int) (System.currentTimeMillis() - this.g);
            int i = currentTimeMillis - 300;
            if (i >= 0) {
                if (i < 150) {
                    a(canvas, i / 150.0f);
                } else {
                    int i2 = currentTimeMillis - 750;
                    if (i2 >= 0) {
                        if (i2 < 200) {
                            b(canvas, i2 / 200.0f);
                        } else {
                            int i3 = currentTimeMillis - 1250;
                            if (i3 >= 0) {
                                if (i3 < 150) {
                                    c(canvas, i3 / 150.0f);
                                } else {
                                    c(canvas, 1.0f);
                                    if (currentTimeMillis - 1400 >= 100) {
                                        this.g = System.currentTimeMillis();
                                    }
                                }
                            } else {
                                b(canvas, 1.0f);
                            }
                        }
                    } else {
                        a(canvas, 1.0f);
                    }
                }
            } else {
                a(canvas, 0.0f);
            }
            invalidateSelf();
            return;
        }
        a(canvas, 0.0f);
    }

    @Override
    public final int getIntrinsicHeight() {
        return this.d;
    }

    @Override
    public final int getIntrinsicWidth() {
        return this.c;
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        this.h = rect.width() / this.c;
        this.i = rect.height() / this.d;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.e.setColorFilter(colorFilter);
        this.f.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override
    public final void setAlpha(int i) {
    }
}

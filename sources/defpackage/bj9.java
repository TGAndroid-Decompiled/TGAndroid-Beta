package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class bj9 extends Drawable {
    public final pm3 e;
    public final pm3 f;
    public float h;
    public float i;
    public final Rect a = new Rect();
    public final h63 b = sw3.b;
    public final int c = nm.M(24.0f);
    public final int d = nm.M(24.0f);
    public long g = -1;

    public bj9() {
        pm3 pm3Var = new pm3((byte) 2);
        this.e = pm3Var;
        pm3Var.b.setColor(-2130706433);
        pm3 pm3Var2 = new pm3((byte) 2);
        this.f = pm3Var2;
        pm3Var2.b.setColor(-2130706433);
    }

    public final void a(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        Rect rect = this.a;
        rect.left = (int) (nm.M(2.0f) * this.h);
        int M = bounds.bottom - ((int) (nm.M(6.0f) * this.i));
        rect.bottom = M;
        rect.right = bounds.right - rect.left;
        rect.top = M - ((int) (nm.M(4.0f) * this.i));
        pm3 pm3Var = this.f;
        pm3Var.setBounds(rect);
        pm3Var.draw(canvas);
        int M2 = nm.M(12.0f);
        rect.right = M2;
        rect.left = M2;
        int M3 = nm.M(8.0f);
        rect.bottom = M3;
        rect.top = M3;
        rect.inset(-nm.M(nm.Y1(interpolation, 10, 11)), -nm.M(nm.Y1(interpolation, 2, 3)));
        pm3 pm3Var2 = this.e;
        pm3Var2.setBounds(rect);
        pm3Var2.setAlpha(nm.Y1(interpolation, 128, 255));
        pm3Var2.draw(canvas);
    }

    public final void b(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        Rect rect = this.a;
        rect.left = (int) (nm.M(2.0f) * this.h);
        int M = bounds.bottom - ((int) (nm.M(6.0f) * this.i));
        rect.bottom = M;
        rect.right = bounds.right - rect.left;
        rect.top = M - ((int) (nm.M(4.0f) * this.i));
        rect.offset(0, nm.M(nm.Y1(interpolation, 0, -8)));
        pm3 pm3Var = this.f;
        pm3Var.setBounds(rect);
        pm3Var.draw(canvas);
        rect.left = (int) (nm.O(nm.Y1(interpolation, 1, 2)) * this.h);
        int O = (int) (nm.O(nm.Y1(interpolation, 5, 6)) * this.i);
        rect.top = O;
        rect.right = bounds.right - rect.left;
        rect.bottom = O + ((int) (nm.O(nm.Y1(interpolation, 6, 4)) * this.i));
        rect.offset(0, nm.M(nm.Y1(interpolation, 0, 8)));
        pm3 pm3Var2 = this.e;
        pm3Var2.setBounds(rect);
        pm3Var2.setAlpha(255);
        pm3Var2.draw(canvas);
    }

    public final void c(Canvas canvas, float f) {
        Rect bounds = getBounds();
        float interpolation = this.b.getInterpolation(f);
        Rect rect = this.a;
        rect.left = (int) (nm.M(2.0f) * this.h);
        int M = bounds.bottom - ((int) (nm.M(6.0f) * this.i));
        rect.bottom = M;
        rect.right = bounds.right - rect.left;
        rect.top = M - ((int) (nm.M(4.0f) * this.i));
        rect.offset(0, nm.M(-8.0f));
        pm3 pm3Var = this.f;
        pm3Var.setBounds(rect);
        pm3Var.draw(canvas);
        rect.left = (int) (nm.O(2.0f) * this.h);
        int O = (int) (nm.O(6.0f) * this.i);
        rect.top = O;
        rect.right = bounds.right - rect.left;
        rect.bottom = O + ((int) (nm.O(4.0f) * this.i));
        rect.offset(0, nm.M(8.0f));
        pm3 pm3Var2 = this.e;
        pm3Var2.setBounds(rect);
        pm3Var2.setAlpha(nm.Y1(interpolation, 255, 128));
        pm3Var2.draw(canvas);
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

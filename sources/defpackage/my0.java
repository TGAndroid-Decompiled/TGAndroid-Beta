package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class my0 extends uwa implements vz0 {
    public final Paint a0;
    public boolean b0;
    public final RectF c0;
    private final Path d0;
    public final ny0 e0;

    public my0(ny0 ny0Var, Context context) {
        super(context, null);
        this.e0 = ny0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.a0 = new Paint(1);
        this.c0 = new RectF();
        this.d0 = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.U6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.o8));
        hashSet.add(Integer.valueOf(yle.A8));
        hashSet.add(Integer.valueOf(yle.y8));
        hashSet.add(Integer.valueOf(yle.z8));
        hashSet.add(Integer.valueOf(yle.C5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        ny0 ny0Var = this.e0;
        r98 r98Var = ny0Var.x0;
        Rect rect = ny0Var.n;
        Rect rect2 = ny0Var.h;
        if (!this.b0) {
            int visibility = r98Var.getVisibility();
            Paint paint2 = this.a0;
            if (visibility != 0) {
                float f2 = ny0Var.k0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(yle.q1(ny0Var.V0, ny0Var.W));
                    int i = rect2.left;
                    if (i > 0) {
                        canvas.drawRect(0.0f, 0.0f, i, getHeight(), paint2);
                    }
                    if (rect2.top > 0) {
                        canvas.drawRect(0.0f, 0.0f, getWidth(), rect2.top, paint2);
                    }
                    if (rect2.bottom > 0) {
                        canvas.drawRect(0.0f, getHeight() - rect2.bottom, getWidth(), getHeight(), paint2);
                    }
                    if (rect2.right > 0) {
                        canvas.drawRect(getWidth() - rect2.right, 0.0f, getWidth(), getHeight(), paint2);
                    }
                }
            }
            if (ny0Var.w != null && !nm.S1()) {
                canvas.save();
                canvas.translate((1.0f - ny0Var.k0) * rect.left, 0.0f);
                kz0 kz0Var = ny0Var.w;
                int Y1 = nm.Y1(ny0Var.k0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                kz0Var.a(canvas, true, false, Y1, 1.0f - ny0Var.k0);
                canvas.translate((1.0f - ny0Var.k0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (r98Var.getVisibility() != 0) {
                paint2.setColor(yle.q1(ny0Var.V0, ny0Var.W));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - ny0Var.k0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - ny0Var.k0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    jy0 jy0Var = ny0Var.q0;
                    if (jy0Var != null && jy0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - ny0Var.k0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(y69.d(1.0f, ny0Var.k0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        oz0 oz0Var;
        ny0 ny0Var = this.e0;
        Rect rect = ny0Var.n;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            oz0Var = launchActivity.P();
        } else {
            oz0Var = null;
        }
        if (oz0Var != null && rect != null) {
            int i = (int) ((1.0f - ny0Var.k0) * ((int) oz0Var.K));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !nm.S1()) {
                return oz0Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float V1;
        ny0 ny0Var = this.e0;
        Rect rect = ny0Var.n;
        Paint paint = ny0Var.S;
        ky0 ky0Var = ny0Var.b0;
        Drawable drawable = ny0Var.d0;
        if (this.b0) {
            return;
        }
        super.draw(canvas);
        if (nm.S1()) {
            f = 0.0f;
        } else {
            f = ny0Var.c;
        }
        paint.setColor(ny0Var.a);
        paint.setAlpha((int) ((1.0f - ny0Var.k0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean S1 = nm.S1();
        ey0 ey0Var = ny0Var.x;
        if (S1) {
            V1 = nm.V1(ey0Var.getTranslationY() + nm.M(12.0f), nm.m / 2.0f, ny0Var.c);
        } else {
            V1 = nm.V1(ey0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + nm.m, f) + nm.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, V1);
        canvas.drawLine((getWidth() / 2.0f) - nm.M(16.0f), V1, (getWidth() / 2.0f) + nm.M(16.0f), V1, paint);
        canvas.restore();
        drawable.setAlpha((int) (ky0Var.getAlpha() * 255.0f));
        float translationY = ky0Var.getTranslationY() + ky0Var.getY() + ky0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        ny0 ny0Var = this.e0;
        if (view == ny0Var.x && ny0Var.m0 && ny0Var.o0 > 0 && ny0Var.n0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + nm.Y1(ny0Var.l0, ny0Var.n0, view.getWidth()), view.getY() + nm.Y1(ny0Var.l0, ny0Var.o0, view.getHeight()));
            z = true;
        } else {
            z = false;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public RectF getRect() {
        ey0 ey0Var = this.e0.x;
        RectF rectF = this.c0;
        rectF.set(ey0Var.getLeft(), ey0Var.getTranslationY() + nm.M(24.0f), ey0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new o00((byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        boolean z;
        ny0 ny0Var = this.e0;
        Paint paint = ny0Var.Y;
        Paint paint2 = ny0Var.U;
        ey0 ey0Var = ny0Var.x;
        if (!this.b0) {
            super.onDraw(canvas);
            if (ny0Var.x0.getVisibility() != 0) {
                canvas.save();
                kz0 kz0Var = ny0Var.w;
                float f = 1.0f;
                if (kz0Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    kz0Var.a(canvas2, false, false, width, 1.0f - ny0Var.k0);
                } else {
                    canvas2 = canvas;
                }
                if (!ny0Var.a0) {
                    int u0 = yle.u0(yle.X5, ny0Var.J);
                    paint2.setColor(u0);
                    ny0Var.H.setFlickerViewColor(u0);
                    lx lxVar = ny0Var.c1;
                    if (lxVar != null) {
                        if (nm.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lxVar.b(z, false);
                        ny0Var.c1.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, ny0Var.T);
                oz0 oz0Var = ny0Var.s;
                if (oz0Var != null) {
                    i = (int) oz0Var.K;
                } else {
                    i = 0;
                }
                paint.setColor(ny0Var.V);
                float M = nm.M(16.0f);
                if (!nm.S1()) {
                    f = 1.0f - ny0Var.c;
                }
                float f2 = M * f;
                rectF.set(nm.Y1(ny0Var.k0, ey0Var.getLeft(), 0), nm.V1(ey0Var.getTranslationY(), 0.0f, ny0Var.c), ey0Var.getRight(), ey0Var.getTranslationY() + nm.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = ey0Var.getLeft();
                rectF.set(nm.Y1(ny0Var.k0, left, 0), ey0Var.getTranslationY() + nm.M(24.0f), nm.Y1(ny0Var.k0, ey0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ny0 ny0Var = this.e0;
        ey0 ey0Var = ny0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= nm.V1(ey0Var.getTranslationY() + nm.M(24.0f), 0.0f, ny0Var.c) || motionEvent.getX() > ey0Var.getRight() || motionEvent.getX() < ey0Var.getLeft())) {
            ny0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
            ny0 ny0Var = this.e0;
            ny0Var.L();
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null && ny0Var.i0) {
                launchActivity.E0(ny0Var.W);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        ny0 ny0Var = this.e0;
        Paint paint = ny0Var.U;
        my0 my0Var = ny0Var.f;
        ky0 ky0Var = ny0Var.b0;
        ule uleVar = ny0Var.J;
        if (ky0Var != null && my0Var != null) {
            try {
                if (ny0Var.H != null && paint != null) {
                    if (!ny0Var.Z) {
                        int i = ny0Var.z0;
                        if (i < 0) {
                            i = yle.X5;
                        }
                        int u02 = yle.u0(i, uleVar);
                        int i2 = ny0Var.V;
                        if (u02 != i2) {
                            ny0Var.V = u02;
                            if ((ky0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) ky0Var.getBackground()).getColor() == i2) {
                                ky0Var.setBackgroundColor(ny0Var.V);
                            }
                        }
                    }
                    if (ny0Var.M0 && ny0Var.q0 != null && (u0 = yle.u0(yle.U6, uleVar)) != ny0Var.W) {
                        ny0Var.D(u0, false);
                        ny0Var.M0 = true;
                    }
                    if (ny0Var.a == ny0Var.b) {
                        int v0 = yle.v0(null, yle.rj, false);
                        ny0Var.b = v0;
                        ny0Var.a = v0;
                    }
                    int color = paint.getColor();
                    if (!ny0Var.Z) {
                        color = (((((((((((color * 31) + yle.u0(yle.A6, uleVar)) * 31) + yle.u0(yle.o8, uleVar)) * 31) + yle.u0(yle.A8, uleVar)) * 31) + yle.u0(yle.y8, uleVar)) * 31) + yle.u0(yle.z8, uleVar)) * 31) + yle.u0(yle.C5, uleVar);
                    }
                    if (!ny0Var.N0 || color != ny0Var.O0) {
                        ny0Var.N0 = true;
                        ny0Var.O0 = color;
                        ny0Var.F();
                    }
                    ny0Var.J();
                    my0Var.invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        ny0 ny0Var = this.e0;
        ey0 ey0Var = ny0Var.x;
        RectF rectF3 = this.c0;
        rectF3.set(ey0Var.getLeft(), ey0Var.getTranslationY() + nm.M(24.0f), ey0Var.getRight(), getHeight());
        nm.e2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.d0.rewind();
        float M = nm.M(16.0f);
        float f3 = 1.0f;
        if (!nm.S1()) {
            f3 = 1.0f - ny0Var.c;
        }
        float V1 = nm.V1(M * f3, nm.M(18.0f), f);
        this.d0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.drawPaint(ny0Var.U);
        if (ey0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * nm.M(51.0f)) + Math.max(ey0Var.getY(), rectF2.top));
            ey0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return V1;
    }
}

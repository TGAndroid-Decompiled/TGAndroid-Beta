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
public final class by0 extends cqa implements kz0 {
    public final Paint a0;
    public boolean b0;
    public final RectF c0;
    private final Path d0;
    public final cy0 e0;

    public by0(cy0 cy0Var, Context context) {
        super(context, null);
        this.e0 = cy0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.a0 = new Paint(1);
        this.c0 = new RectF();
        this.d0 = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.o8));
        hashSet.add(Integer.valueOf(ave.A8));
        hashSet.add(Integer.valueOf(ave.y8));
        hashSet.add(Integer.valueOf(ave.z8));
        hashSet.add(Integer.valueOf(ave.C5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        cy0 cy0Var = this.e0;
        g58 g58Var = cy0Var.x0;
        Rect rect = cy0Var.n;
        Rect rect2 = cy0Var.h;
        if (!this.b0) {
            int visibility = g58Var.getVisibility();
            Paint paint2 = this.a0;
            if (visibility != 0) {
                float f2 = cy0Var.k0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(ave.q1(cy0Var.V0, cy0Var.W));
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
            if (cy0Var.w != null && !pm.S1()) {
                canvas.save();
                canvas.translate((1.0f - cy0Var.k0) * rect.left, 0.0f);
                zy0 zy0Var = cy0Var.w;
                int Y1 = pm.Y1(cy0Var.k0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                zy0Var.a(canvas, true, false, Y1, 1.0f - cy0Var.k0);
                canvas.translate((1.0f - cy0Var.k0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (g58Var.getVisibility() != 0) {
                paint2.setColor(ave.q1(cy0Var.V0, cy0Var.W));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - cy0Var.k0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - cy0Var.k0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    yx0 yx0Var = cy0Var.q0;
                    if (yx0Var != null && yx0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - cy0Var.k0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(dd8.u(1.0f, cy0Var.k0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dz0 dz0Var;
        cy0 cy0Var = this.e0;
        Rect rect = cy0Var.n;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            dz0Var = launchActivity.P();
        } else {
            dz0Var = null;
        }
        if (dz0Var != null && rect != null) {
            int i = (int) ((1.0f - cy0Var.k0) * ((int) dz0Var.K));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !pm.S1()) {
                return dz0Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float V1;
        cy0 cy0Var = this.e0;
        Rect rect = cy0Var.n;
        Paint paint = cy0Var.S;
        zx0 zx0Var = cy0Var.b0;
        Drawable drawable = cy0Var.d0;
        if (this.b0) {
            return;
        }
        super.draw(canvas);
        if (pm.S1()) {
            f = 0.0f;
        } else {
            f = cy0Var.c;
        }
        paint.setColor(cy0Var.a);
        paint.setAlpha((int) ((1.0f - cy0Var.k0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean S1 = pm.S1();
        tx0 tx0Var = cy0Var.x;
        if (S1) {
            V1 = pm.V1(tx0Var.getTranslationY() + pm.M(12.0f), pm.m / 2.0f, cy0Var.c);
        } else {
            V1 = pm.V1(tx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + pm.m, f) + pm.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, V1);
        canvas.drawLine((getWidth() / 2.0f) - pm.M(16.0f), V1, (getWidth() / 2.0f) + pm.M(16.0f), V1, paint);
        canvas.restore();
        drawable.setAlpha((int) (zx0Var.getAlpha() * 255.0f));
        float translationY = zx0Var.getTranslationY() + zx0Var.getY() + zx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        cy0 cy0Var = this.e0;
        if (view == cy0Var.x && cy0Var.m0 && cy0Var.o0 > 0 && cy0Var.n0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + pm.Y1(cy0Var.l0, cy0Var.n0, view.getWidth()), view.getY() + pm.Y1(cy0Var.l0, cy0Var.o0, view.getHeight()));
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
        tx0 tx0Var = this.e0.x;
        RectF rectF = this.c0;
        rectF.set(tx0Var.getLeft(), tx0Var.getTranslationY() + pm.M(24.0f), tx0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new k00((byte) 2));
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
        cy0 cy0Var = this.e0;
        Paint paint = cy0Var.Y;
        Paint paint2 = cy0Var.U;
        tx0 tx0Var = cy0Var.x;
        if (!this.b0) {
            super.onDraw(canvas);
            if (cy0Var.x0.getVisibility() != 0) {
                canvas.save();
                zy0 zy0Var = cy0Var.w;
                float f = 1.0f;
                if (zy0Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    zy0Var.a(canvas2, false, false, width, 1.0f - cy0Var.k0);
                } else {
                    canvas2 = canvas;
                }
                if (!cy0Var.a0) {
                    int u0 = ave.u0(ave.X5, cy0Var.J);
                    paint2.setColor(u0);
                    cy0Var.H.setFlickerViewColor(u0);
                    hx hxVar = cy0Var.c1;
                    if (hxVar != null) {
                        if (pm.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hxVar.b(z, false);
                        cy0Var.c1.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, cy0Var.T);
                dz0 dz0Var = cy0Var.s;
                if (dz0Var != null) {
                    i = (int) dz0Var.K;
                } else {
                    i = 0;
                }
                paint.setColor(cy0Var.V);
                float M = pm.M(16.0f);
                if (!pm.S1()) {
                    f = 1.0f - cy0Var.c;
                }
                float f2 = M * f;
                rectF.set(pm.Y1(cy0Var.k0, tx0Var.getLeft(), 0), pm.V1(tx0Var.getTranslationY(), 0.0f, cy0Var.c), tx0Var.getRight(), tx0Var.getTranslationY() + pm.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = tx0Var.getLeft();
                rectF.set(pm.Y1(cy0Var.k0, left, 0), tx0Var.getTranslationY() + pm.M(24.0f), pm.Y1(cy0Var.k0, tx0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cy0 cy0Var = this.e0;
        tx0 tx0Var = cy0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= pm.V1(tx0Var.getTranslationY() + pm.M(24.0f), 0.0f, cy0Var.c) || motionEvent.getX() > tx0Var.getRight() || motionEvent.getX() < tx0Var.getLeft())) {
            cy0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
            cy0 cy0Var = this.e0;
            cy0Var.L();
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null && cy0Var.i0) {
                launchActivity.E0(cy0Var.W);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        cy0 cy0Var = this.e0;
        Paint paint = cy0Var.U;
        by0 by0Var = cy0Var.f;
        zx0 zx0Var = cy0Var.b0;
        wue wueVar = cy0Var.J;
        if (zx0Var != null && by0Var != null) {
            try {
                if (cy0Var.H != null && paint != null) {
                    if (!cy0Var.Z) {
                        int i = cy0Var.z0;
                        if (i < 0) {
                            i = ave.X5;
                        }
                        int u02 = ave.u0(i, wueVar);
                        int i2 = cy0Var.V;
                        if (u02 != i2) {
                            cy0Var.V = u02;
                            if ((zx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) zx0Var.getBackground()).getColor() == i2) {
                                zx0Var.setBackgroundColor(cy0Var.V);
                            }
                        }
                    }
                    if (cy0Var.M0 && cy0Var.q0 != null && (u0 = ave.u0(ave.U6, wueVar)) != cy0Var.W) {
                        cy0Var.D(u0, false);
                        cy0Var.M0 = true;
                    }
                    if (cy0Var.a == cy0Var.b) {
                        int v0 = ave.v0(null, ave.rj, false);
                        cy0Var.b = v0;
                        cy0Var.a = v0;
                    }
                    int color = paint.getColor();
                    if (!cy0Var.Z) {
                        color = (((((((((((color * 31) + ave.u0(ave.A6, wueVar)) * 31) + ave.u0(ave.o8, wueVar)) * 31) + ave.u0(ave.A8, wueVar)) * 31) + ave.u0(ave.y8, wueVar)) * 31) + ave.u0(ave.z8, wueVar)) * 31) + ave.u0(ave.C5, wueVar);
                    }
                    if (!cy0Var.N0 || color != cy0Var.O0) {
                        cy0Var.N0 = true;
                        cy0Var.O0 = color;
                        cy0Var.F();
                    }
                    cy0Var.J();
                    by0Var.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        cy0 cy0Var = this.e0;
        tx0 tx0Var = cy0Var.x;
        RectF rectF3 = this.c0;
        rectF3.set(tx0Var.getLeft(), tx0Var.getTranslationY() + pm.M(24.0f), tx0Var.getRight(), getHeight());
        pm.e2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.d0.rewind();
        float M = pm.M(16.0f);
        float f3 = 1.0f;
        if (!pm.S1()) {
            f3 = 1.0f - cy0Var.c;
        }
        float V1 = pm.V1(M * f3, pm.M(18.0f), f);
        this.d0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.drawPaint(cy0Var.U);
        if (tx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * pm.M(51.0f)) + Math.max(tx0Var.getY(), rectF2.top));
            tx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return V1;
    }
}

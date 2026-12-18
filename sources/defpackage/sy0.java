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
public final class sy0 extends l4b implements b01 {
    public final Paint a0;
    public boolean b0;
    public final RectF c0;
    private final Path d0;
    public final ty0 e0;

    public sy0(ty0 ty0Var, Context context) {
        super(context, null);
        this.e0 = ty0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.a0 = new Paint(1);
        this.c0 = new RectF();
        this.d0 = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.U6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.o8));
        hashSet.add(Integer.valueOf(j6c.A8));
        hashSet.add(Integer.valueOf(j6c.y8));
        hashSet.add(Integer.valueOf(j6c.z8));
        hashSet.add(Integer.valueOf(j6c.C5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        ty0 ty0Var = this.e0;
        me8 me8Var = ty0Var.x0;
        Rect rect = ty0Var.n;
        Rect rect2 = ty0Var.h;
        if (!this.b0) {
            int visibility = me8Var.getVisibility();
            Paint paint2 = this.a0;
            if (visibility != 0) {
                float f2 = ty0Var.k0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(j6c.p1(ty0Var.V0, ty0Var.W));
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
            if (ty0Var.w != null && !cm.R1()) {
                canvas.save();
                canvas.translate((1.0f - ty0Var.k0) * rect.left, 0.0f);
                rz0 rz0Var = ty0Var.w;
                int X1 = cm.X1(ty0Var.k0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                rz0Var.a(canvas, true, false, X1, 1.0f - ty0Var.k0);
                canvas.translate((1.0f - ty0Var.k0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (me8Var.getVisibility() != 0) {
                paint2.setColor(j6c.p1(ty0Var.V0, ty0Var.W));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - ty0Var.k0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - ty0Var.k0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    py0 py0Var = ty0Var.q0;
                    if (py0Var != null && py0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - ty0Var.k0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(le9.e(1.0f, ty0Var.k0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vz0 vz0Var;
        ty0 ty0Var = this.e0;
        Rect rect = ty0Var.n;
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            vz0Var = launchActivity.O();
        } else {
            vz0Var = null;
        }
        if (vz0Var != null && rect != null) {
            int i = (int) ((1.0f - ty0Var.k0) * ((int) vz0Var.K));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !cm.R1()) {
                return vz0Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float U1;
        ty0 ty0Var = this.e0;
        Rect rect = ty0Var.n;
        Paint paint = ty0Var.S;
        qy0 qy0Var = ty0Var.b0;
        Drawable drawable = ty0Var.d0;
        if (this.b0) {
            return;
        }
        super.draw(canvas);
        if (cm.R1()) {
            f = 0.0f;
        } else {
            f = ty0Var.c;
        }
        paint.setColor(ty0Var.a);
        paint.setAlpha((int) ((1.0f - ty0Var.k0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean R1 = cm.R1();
        ky0 ky0Var = ty0Var.x;
        if (R1) {
            U1 = cm.U1(ky0Var.getTranslationY() + cm.M(12.0f), cm.m / 2.0f, ty0Var.c);
        } else {
            U1 = cm.U1(ky0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + cm.m, f) + cm.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, U1);
        canvas.drawLine((getWidth() / 2.0f) - cm.M(16.0f), U1, (getWidth() / 2.0f) + cm.M(16.0f), U1, paint);
        canvas.restore();
        drawable.setAlpha((int) (qy0Var.getAlpha() * 255.0f));
        float translationY = qy0Var.getTranslationY() + qy0Var.getY() + qy0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        ty0 ty0Var = this.e0;
        if (view == ty0Var.x && ty0Var.m0 && ty0Var.o0 > 0 && ty0Var.n0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + cm.X1(ty0Var.l0, ty0Var.n0, view.getWidth()), view.getY() + cm.X1(ty0Var.l0, ty0Var.o0, view.getHeight()));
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
        ky0 ky0Var = this.e0.x;
        RectF rectF = this.c0;
        rectF.set(ky0Var.getLeft(), ky0Var.getTranslationY() + cm.M(24.0f), ky0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new f00((byte) 2));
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
        ty0 ty0Var = this.e0;
        Paint paint = ty0Var.Y;
        Paint paint2 = ty0Var.U;
        ky0 ky0Var = ty0Var.x;
        if (!this.b0) {
            super.onDraw(canvas);
            if (ty0Var.x0.getVisibility() != 0) {
                canvas.save();
                rz0 rz0Var = ty0Var.w;
                float f = 1.0f;
                if (rz0Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    rz0Var.a(canvas2, false, false, width, 1.0f - ty0Var.k0);
                } else {
                    canvas2 = canvas;
                }
                if (!ty0Var.a0) {
                    int u0 = j6c.u0(j6c.X5, ty0Var.J);
                    paint2.setColor(u0);
                    ty0Var.H.setFlickerViewColor(u0);
                    bx bxVar = ty0Var.c1;
                    if (bxVar != null) {
                        if (cm.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        bxVar.b(z, false);
                        ty0Var.c1.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, ty0Var.T);
                vz0 vz0Var = ty0Var.s;
                if (vz0Var != null) {
                    i = (int) vz0Var.K;
                } else {
                    i = 0;
                }
                paint.setColor(ty0Var.V);
                float M = cm.M(16.0f);
                if (!cm.R1()) {
                    f = 1.0f - ty0Var.c;
                }
                float f2 = M * f;
                rectF.set(cm.X1(ty0Var.k0, ky0Var.getLeft(), 0), cm.U1(ky0Var.getTranslationY(), 0.0f, ty0Var.c), ky0Var.getRight(), ky0Var.getTranslationY() + cm.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = ky0Var.getLeft();
                rectF.set(cm.X1(ty0Var.k0, left, 0), ky0Var.getTranslationY() + cm.M(24.0f), cm.X1(ty0Var.k0, ky0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ty0 ty0Var = this.e0;
        ky0 ky0Var = ty0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= cm.U1(ky0Var.getTranslationY() + cm.M(24.0f), 0.0f, ty0Var.c) || motionEvent.getX() > ky0Var.getRight() || motionEvent.getX() < ky0Var.getLeft())) {
            ty0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
            ty0 ty0Var = this.e0;
            ty0Var.L();
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null && ty0Var.i0) {
                launchActivity.D0(ty0Var.W);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        ty0 ty0Var = this.e0;
        Paint paint = ty0Var.U;
        sy0 sy0Var = ty0Var.f;
        qy0 qy0Var = ty0Var.b0;
        f6c f6cVar = ty0Var.J;
        if (qy0Var != null && sy0Var != null) {
            try {
                if (ty0Var.H != null && paint != null) {
                    if (!ty0Var.Z) {
                        int i = ty0Var.z0;
                        if (i < 0) {
                            i = j6c.X5;
                        }
                        int u02 = j6c.u0(i, f6cVar);
                        int i2 = ty0Var.V;
                        if (u02 != i2) {
                            ty0Var.V = u02;
                            if ((qy0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) qy0Var.getBackground()).getColor() == i2) {
                                qy0Var.setBackgroundColor(ty0Var.V);
                            }
                        }
                    }
                    if (ty0Var.M0 && ty0Var.q0 != null && (u0 = j6c.u0(j6c.U6, f6cVar)) != ty0Var.W) {
                        ty0Var.D(u0, false);
                        ty0Var.M0 = true;
                    }
                    if (ty0Var.a == ty0Var.b) {
                        int v0 = j6c.v0(null, j6c.rj, false);
                        ty0Var.b = v0;
                        ty0Var.a = v0;
                    }
                    int color = paint.getColor();
                    if (!ty0Var.Z) {
                        color = (((((((((((color * 31) + j6c.u0(j6c.A6, f6cVar)) * 31) + j6c.u0(j6c.o8, f6cVar)) * 31) + j6c.u0(j6c.A8, f6cVar)) * 31) + j6c.u0(j6c.y8, f6cVar)) * 31) + j6c.u0(j6c.z8, f6cVar)) * 31) + j6c.u0(j6c.C5, f6cVar);
                    }
                    if (!ty0Var.N0 || color != ty0Var.O0) {
                        ty0Var.N0 = true;
                        ty0Var.O0 = color;
                        ty0Var.F();
                    }
                    ty0Var.J();
                    sy0Var.invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        ty0 ty0Var = this.e0;
        ky0 ky0Var = ty0Var.x;
        RectF rectF3 = this.c0;
        rectF3.set(ky0Var.getLeft(), ky0Var.getTranslationY() + cm.M(24.0f), ky0Var.getRight(), getHeight());
        cm.d2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.d0.rewind();
        float M = cm.M(16.0f);
        float f3 = 1.0f;
        if (!cm.R1()) {
            f3 = 1.0f - ty0Var.c;
        }
        float U1 = cm.U1(M * f3, cm.M(18.0f), f);
        this.d0.addRoundRect(rectF2, U1, U1, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.drawPaint(ty0Var.U);
        if (ky0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * cm.M(51.0f)) + Math.max(ky0Var.getY(), rectF2.top));
            ky0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return U1;
    }
}

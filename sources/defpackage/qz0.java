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
public final class qz0 extends j5b implements a11 {
    public final Paint a0;
    public boolean b0;
    public final RectF c0;
    private final Path d0;
    public final rz0 e0;

    public qz0(rz0 rz0Var, Context context) {
        super(context, null);
        this.e0 = rz0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.a0 = new Paint(1);
        this.c0 = new RectF();
        this.d0 = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.U6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.o8));
        hashSet.add(Integer.valueOf(d7c.A8));
        hashSet.add(Integer.valueOf(d7c.y8));
        hashSet.add(Integer.valueOf(d7c.z8));
        hashSet.add(Integer.valueOf(d7c.C5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        rz0 rz0Var = this.e0;
        af8 af8Var = rz0Var.x0;
        Rect rect = rz0Var.n;
        Rect rect2 = rz0Var.h;
        if (!this.b0) {
            int visibility = af8Var.getVisibility();
            Paint paint2 = this.a0;
            if (visibility != 0) {
                float f2 = rz0Var.k0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(d7c.q1(rz0Var.V0, rz0Var.W));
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
            if (rz0Var.w != null && !cn.S1()) {
                canvas.save();
                canvas.translate((1.0f - rz0Var.k0) * rect.left, 0.0f);
                q01 q01Var = rz0Var.w;
                int Y1 = cn.Y1(rz0Var.k0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                q01Var.a(canvas, true, false, Y1, 1.0f - rz0Var.k0);
                canvas.translate((1.0f - rz0Var.k0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (af8Var.getVisibility() != 0) {
                paint2.setColor(d7c.q1(rz0Var.V0, rz0Var.W));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - rz0Var.k0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - rz0Var.k0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    nz0 nz0Var = rz0Var.q0;
                    if (nz0Var != null && nz0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - rz0Var.k0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(hd9.d(1.0f, rz0Var.k0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        u01 u01Var;
        rz0 rz0Var = this.e0;
        Rect rect = rz0Var.n;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            u01Var = launchActivity.P();
        } else {
            u01Var = null;
        }
        if (u01Var != null && rect != null) {
            int i = (int) ((1.0f - rz0Var.k0) * ((int) u01Var.K));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !cn.S1()) {
                return u01Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float V1;
        rz0 rz0Var = this.e0;
        Rect rect = rz0Var.n;
        Paint paint = rz0Var.S;
        oz0 oz0Var = rz0Var.b0;
        Drawable drawable = rz0Var.d0;
        if (this.b0) {
            return;
        }
        super.draw(canvas);
        if (cn.S1()) {
            f = 0.0f;
        } else {
            f = rz0Var.c;
        }
        paint.setColor(rz0Var.a);
        paint.setAlpha((int) ((1.0f - rz0Var.k0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean S1 = cn.S1();
        iz0 iz0Var = rz0Var.x;
        if (S1) {
            V1 = cn.V1(iz0Var.getTranslationY() + cn.M(12.0f), cn.m / 2.0f, rz0Var.c);
        } else {
            V1 = cn.V1(iz0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + cn.m, f) + cn.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, V1);
        canvas.drawLine((getWidth() / 2.0f) - cn.M(16.0f), V1, (getWidth() / 2.0f) + cn.M(16.0f), V1, paint);
        canvas.restore();
        drawable.setAlpha((int) (oz0Var.getAlpha() * 255.0f));
        float translationY = oz0Var.getTranslationY() + oz0Var.getY() + oz0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        rz0 rz0Var = this.e0;
        if (view == rz0Var.x && rz0Var.m0 && rz0Var.o0 > 0 && rz0Var.n0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + cn.Y1(rz0Var.l0, rz0Var.n0, view.getWidth()), view.getY() + cn.Y1(rz0Var.l0, rz0Var.o0, view.getHeight()));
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
        iz0 iz0Var = this.e0.x;
        RectF rectF = this.c0;
        rectF.set(iz0Var.getLeft(), iz0Var.getTranslationY() + cn.M(24.0f), iz0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new f10((byte) 2));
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
        rz0 rz0Var = this.e0;
        Paint paint = rz0Var.Y;
        Paint paint2 = rz0Var.U;
        iz0 iz0Var = rz0Var.x;
        if (!this.b0) {
            super.onDraw(canvas);
            if (rz0Var.x0.getVisibility() != 0) {
                canvas.save();
                q01 q01Var = rz0Var.w;
                float f = 1.0f;
                if (q01Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    q01Var.a(canvas2, false, false, width, 1.0f - rz0Var.k0);
                } else {
                    canvas2 = canvas;
                }
                if (!rz0Var.a0) {
                    int u0 = d7c.u0(d7c.X5, rz0Var.J);
                    paint2.setColor(u0);
                    rz0Var.H.setFlickerViewColor(u0);
                    cy cyVar = rz0Var.c1;
                    if (cyVar != null) {
                        if (cn.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cyVar.b(z, false);
                        rz0Var.c1.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, rz0Var.T);
                u01 u01Var = rz0Var.s;
                if (u01Var != null) {
                    i = (int) u01Var.K;
                } else {
                    i = 0;
                }
                paint.setColor(rz0Var.V);
                float M = cn.M(16.0f);
                if (!cn.S1()) {
                    f = 1.0f - rz0Var.c;
                }
                float f2 = M * f;
                rectF.set(cn.Y1(rz0Var.k0, iz0Var.getLeft(), 0), cn.V1(iz0Var.getTranslationY(), 0.0f, rz0Var.c), iz0Var.getRight(), iz0Var.getTranslationY() + cn.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = iz0Var.getLeft();
                rectF.set(cn.Y1(rz0Var.k0, left, 0), iz0Var.getTranslationY() + cn.M(24.0f), cn.Y1(rz0Var.k0, iz0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rz0 rz0Var = this.e0;
        iz0 iz0Var = rz0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= cn.V1(iz0Var.getTranslationY() + cn.M(24.0f), 0.0f, rz0Var.c) || motionEvent.getX() > iz0Var.getRight() || motionEvent.getX() < iz0Var.getLeft())) {
            rz0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
            rz0 rz0Var = this.e0;
            rz0Var.L();
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null && rz0Var.i0) {
                launchActivity.E0(rz0Var.W);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        rz0 rz0Var = this.e0;
        Paint paint = rz0Var.U;
        qz0 qz0Var = rz0Var.f;
        oz0 oz0Var = rz0Var.b0;
        z6c z6cVar = rz0Var.J;
        if (oz0Var != null && qz0Var != null) {
            try {
                if (rz0Var.H != null && paint != null) {
                    if (!rz0Var.Z) {
                        int i = rz0Var.z0;
                        if (i < 0) {
                            i = d7c.X5;
                        }
                        int u02 = d7c.u0(i, z6cVar);
                        int i2 = rz0Var.V;
                        if (u02 != i2) {
                            rz0Var.V = u02;
                            if ((oz0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) oz0Var.getBackground()).getColor() == i2) {
                                oz0Var.setBackgroundColor(rz0Var.V);
                            }
                        }
                    }
                    if (rz0Var.M0 && rz0Var.q0 != null && (u0 = d7c.u0(d7c.U6, z6cVar)) != rz0Var.W) {
                        rz0Var.D(u0, false);
                        rz0Var.M0 = true;
                    }
                    if (rz0Var.a == rz0Var.b) {
                        int v0 = d7c.v0(null, d7c.rj, false);
                        rz0Var.b = v0;
                        rz0Var.a = v0;
                    }
                    int color = paint.getColor();
                    if (!rz0Var.Z) {
                        color = (((((((((((color * 31) + d7c.u0(d7c.A6, z6cVar)) * 31) + d7c.u0(d7c.o8, z6cVar)) * 31) + d7c.u0(d7c.A8, z6cVar)) * 31) + d7c.u0(d7c.y8, z6cVar)) * 31) + d7c.u0(d7c.z8, z6cVar)) * 31) + d7c.u0(d7c.C5, z6cVar);
                    }
                    if (!rz0Var.N0 || color != rz0Var.O0) {
                        rz0Var.N0 = true;
                        rz0Var.O0 = color;
                        rz0Var.F();
                    }
                    rz0Var.J();
                    qz0Var.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rz0 rz0Var = this.e0;
        iz0 iz0Var = rz0Var.x;
        RectF rectF3 = this.c0;
        rectF3.set(iz0Var.getLeft(), iz0Var.getTranslationY() + cn.M(24.0f), iz0Var.getRight(), getHeight());
        cn.e2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.d0.rewind();
        float M = cn.M(16.0f);
        float f3 = 1.0f;
        if (!cn.S1()) {
            f3 = 1.0f - rz0Var.c;
        }
        float V1 = cn.V1(M * f3, cn.M(18.0f), f);
        this.d0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.drawPaint(rz0Var.U);
        if (iz0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * cn.M(51.0f)) + Math.max(iz0Var.getY(), rectF2.top));
            iz0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return V1;
    }
}

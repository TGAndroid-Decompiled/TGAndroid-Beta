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
public final class ay0 extends oya implements jz0 {
    public final Paint U;
    public boolean V;
    public final RectF W;
    private final Path a0;
    public final by0 b0;

    public ay0(by0 by0Var, Context context) {
        super(context, null);
        this.b0 = by0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.U = new Paint(1);
        this.W = new RectF();
        this.a0 = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.o8));
        hashSet.add(Integer.valueOf(p0c.A8));
        hashSet.add(Integer.valueOf(p0c.y8));
        hashSet.add(Integer.valueOf(p0c.z8));
        hashSet.add(Integer.valueOf(p0c.C5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        by0 by0Var = this.b0;
        n98 n98Var = by0Var.u0;
        Rect rect = by0Var.n;
        Rect rect2 = by0Var.h;
        if (!this.V) {
            int visibility = n98Var.getVisibility();
            Paint paint2 = this.U;
            if (visibility != 0) {
                float f2 = by0Var.h0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(p0c.p1(by0Var.S0, by0Var.T));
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
            if (by0Var.w != null && !bm.S1()) {
                canvas.save();
                canvas.translate((1.0f - by0Var.h0) * rect.left, 0.0f);
                zy0 zy0Var = by0Var.w;
                int Y1 = bm.Y1(by0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                zy0Var.a(canvas, true, false, Y1, 1.0f - by0Var.h0);
                canvas.translate((1.0f - by0Var.h0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (n98Var.getVisibility() != 0) {
                paint2.setColor(p0c.p1(by0Var.S0, by0Var.T));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - by0Var.h0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - by0Var.h0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    xx0 xx0Var = by0Var.n0;
                    if (xx0Var != null && xx0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - by0Var.h0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(j47.z(1.0f, by0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dz0 dz0Var;
        by0 by0Var = this.b0;
        Rect rect = by0Var.n;
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            dz0Var = launchActivity.P();
        } else {
            dz0Var = null;
        }
        if (dz0Var != null && rect != null) {
            int i = (int) ((1.0f - by0Var.h0) * ((int) dz0Var.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !bm.S1()) {
                return dz0Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float V1;
        by0 by0Var = this.b0;
        Rect rect = by0Var.n;
        Paint paint = by0Var.P;
        yx0 yx0Var = by0Var.Y;
        Drawable drawable = by0Var.a0;
        if (this.V) {
            return;
        }
        super.draw(canvas);
        if (bm.S1()) {
            f = 0.0f;
        } else {
            f = by0Var.c;
        }
        paint.setColor(by0Var.a);
        paint.setAlpha((int) ((1.0f - by0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean S1 = bm.S1();
        sx0 sx0Var = by0Var.x;
        if (S1) {
            V1 = bm.V1(sx0Var.getTranslationY() + bm.M(12.0f), bm.m / 2.0f, by0Var.c);
        } else {
            V1 = bm.V1(sx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + bm.m, f) + bm.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, V1);
        canvas.drawLine((getWidth() / 2.0f) - bm.M(16.0f), V1, (getWidth() / 2.0f) + bm.M(16.0f), V1, paint);
        canvas.restore();
        drawable.setAlpha((int) (yx0Var.getAlpha() * 255.0f));
        float translationY = yx0Var.getTranslationY() + yx0Var.getY() + yx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        by0 by0Var = this.b0;
        if (view == by0Var.x && by0Var.j0 && by0Var.l0 > 0 && by0Var.k0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + bm.Y1(by0Var.i0, by0Var.k0, view.getWidth()), view.getY() + bm.Y1(by0Var.i0, by0Var.l0, view.getHeight()));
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
        sx0 sx0Var = this.b0.x;
        RectF rectF = this.W;
        rectF.set(sx0Var.getLeft(), sx0Var.getTranslationY() + bm.M(24.0f), sx0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new a00((byte) 2));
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
        by0 by0Var = this.b0;
        Paint paint = by0Var.V;
        Paint paint2 = by0Var.R;
        sx0 sx0Var = by0Var.x;
        if (!this.V) {
            super.onDraw(canvas);
            if (by0Var.u0.getVisibility() != 0) {
                canvas.save();
                zy0 zy0Var = by0Var.w;
                float f = 1.0f;
                if (zy0Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    zy0Var.a(canvas2, false, false, width, 1.0f - by0Var.h0);
                } else {
                    canvas2 = canvas;
                }
                if (!by0Var.X) {
                    int u0 = p0c.u0(p0c.X5, by0Var.G);
                    paint2.setColor(u0);
                    by0Var.E.setFlickerViewColor(u0);
                    zw zwVar = by0Var.Z0;
                    if (zwVar != null) {
                        if (bm.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zwVar.b(z, false);
                        by0Var.Z0.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, by0Var.Q);
                dz0 dz0Var = by0Var.s;
                if (dz0Var != null) {
                    i = (int) dz0Var.H;
                } else {
                    i = 0;
                }
                paint.setColor(by0Var.S);
                float M = bm.M(16.0f);
                if (!bm.S1()) {
                    f = 1.0f - by0Var.c;
                }
                float f2 = M * f;
                rectF.set(bm.Y1(by0Var.h0, sx0Var.getLeft(), 0), bm.V1(sx0Var.getTranslationY(), 0.0f, by0Var.c), sx0Var.getRight(), sx0Var.getTranslationY() + bm.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = sx0Var.getLeft();
                rectF.set(bm.Y1(by0Var.h0, left, 0), sx0Var.getTranslationY() + bm.M(24.0f), bm.Y1(by0Var.h0, sx0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        by0 by0Var = this.b0;
        sx0 sx0Var = by0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= bm.V1(sx0Var.getTranslationY() + bm.M(24.0f), 0.0f, by0Var.c) || motionEvent.getX() > sx0Var.getRight() || motionEvent.getX() < sx0Var.getLeft())) {
            by0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.V != z) {
            this.V = z;
            invalidate();
            by0 by0Var = this.b0;
            by0Var.L();
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null && by0Var.f0) {
                launchActivity.E0(by0Var.T);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        by0 by0Var = this.b0;
        Paint paint = by0Var.R;
        ay0 ay0Var = by0Var.f;
        yx0 yx0Var = by0Var.Y;
        k0c k0cVar = by0Var.G;
        if (yx0Var != null && ay0Var != null) {
            try {
                if (by0Var.E != null && paint != null) {
                    if (!by0Var.W) {
                        int i = by0Var.w0;
                        if (i < 0) {
                            i = p0c.X5;
                        }
                        int u02 = p0c.u0(i, k0cVar);
                        int i2 = by0Var.S;
                        if (u02 != i2) {
                            by0Var.S = u02;
                            if ((yx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) yx0Var.getBackground()).getColor() == i2) {
                                yx0Var.setBackgroundColor(by0Var.S);
                            }
                        }
                    }
                    if (by0Var.J0 && by0Var.n0 != null && (u0 = p0c.u0(p0c.U6, k0cVar)) != by0Var.T) {
                        by0Var.D(u0, false);
                        by0Var.J0 = true;
                    }
                    if (by0Var.a == by0Var.b) {
                        int v0 = p0c.v0(null, p0c.rj, false);
                        by0Var.b = v0;
                        by0Var.a = v0;
                    }
                    int color = paint.getColor();
                    if (!by0Var.W) {
                        color = (((((((((((color * 31) + p0c.u0(p0c.A6, k0cVar)) * 31) + p0c.u0(p0c.o8, k0cVar)) * 31) + p0c.u0(p0c.A8, k0cVar)) * 31) + p0c.u0(p0c.y8, k0cVar)) * 31) + p0c.u0(p0c.z8, k0cVar)) * 31) + p0c.u0(p0c.C5, k0cVar);
                    }
                    if (!by0Var.K0 || color != by0Var.L0) {
                        by0Var.K0 = true;
                        by0Var.L0 = color;
                        by0Var.F();
                    }
                    by0Var.J();
                    ay0Var.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        by0 by0Var = this.b0;
        sx0 sx0Var = by0Var.x;
        RectF rectF3 = this.W;
        rectF3.set(sx0Var.getLeft(), sx0Var.getTranslationY() + bm.M(24.0f), sx0Var.getRight(), getHeight());
        bm.e2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.a0.rewind();
        float M = bm.M(16.0f);
        float f3 = 1.0f;
        if (!bm.S1()) {
            f3 = 1.0f - by0Var.c;
        }
        float V1 = bm.V1(M * f3, bm.M(18.0f), f);
        this.a0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.a0);
        canvas.drawPaint(by0Var.R);
        if (sx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * bm.M(51.0f)) + Math.max(sx0Var.getY(), rectF2.top));
            sx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return V1;
    }
}

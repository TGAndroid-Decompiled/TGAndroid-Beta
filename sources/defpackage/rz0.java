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
public final class rz0 extends i6b implements b11 {
    public final Paint a0;
    public boolean b0;
    public final RectF c0;
    private final Path d0;
    public final sz0 e0;

    public rz0(sz0 sz0Var, Context context) {
        super(context, null);
        this.e0 = sz0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.a0 = new Paint(1);
        this.c0 = new RectF();
        this.d0 = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.U6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.o8));
        hashSet.add(Integer.valueOf(l8c.A8));
        hashSet.add(Integer.valueOf(l8c.y8));
        hashSet.add(Integer.valueOf(l8c.z8));
        hashSet.add(Integer.valueOf(l8c.C5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        sz0 sz0Var = this.e0;
        ag8 ag8Var = sz0Var.x0;
        Rect rect = sz0Var.n;
        Rect rect2 = sz0Var.h;
        if (!this.b0) {
            int visibility = ag8Var.getVisibility();
            Paint paint2 = this.a0;
            if (visibility != 0) {
                float f2 = sz0Var.k0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(l8c.q1(sz0Var.V0, sz0Var.W));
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
            if (sz0Var.w != null && !cn.S1()) {
                canvas.save();
                canvas.translate((1.0f - sz0Var.k0) * rect.left, 0.0f);
                r01 r01Var = sz0Var.w;
                int Y1 = cn.Y1(sz0Var.k0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                r01Var.a(canvas, true, false, Y1, 1.0f - sz0Var.k0);
                canvas.translate((1.0f - sz0Var.k0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (ag8Var.getVisibility() != 0) {
                paint2.setColor(l8c.q1(sz0Var.V0, sz0Var.W));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - sz0Var.k0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - sz0Var.k0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    oz0 oz0Var = sz0Var.q0;
                    if (oz0Var != null && oz0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - sz0Var.k0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(dg9.d(1.0f, sz0Var.k0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        v01 v01Var;
        sz0 sz0Var = this.e0;
        Rect rect = sz0Var.n;
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            v01Var = launchActivity.P();
        } else {
            v01Var = null;
        }
        if (v01Var != null && rect != null) {
            int i = (int) ((1.0f - sz0Var.k0) * ((int) v01Var.K));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !cn.S1()) {
                return v01Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float V1;
        sz0 sz0Var = this.e0;
        Rect rect = sz0Var.n;
        Paint paint = sz0Var.S;
        pz0 pz0Var = sz0Var.b0;
        Drawable drawable = sz0Var.d0;
        if (this.b0) {
            return;
        }
        super.draw(canvas);
        if (cn.S1()) {
            f = 0.0f;
        } else {
            f = sz0Var.c;
        }
        paint.setColor(sz0Var.a);
        paint.setAlpha((int) ((1.0f - sz0Var.k0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean S1 = cn.S1();
        jz0 jz0Var = sz0Var.x;
        if (S1) {
            V1 = cn.V1(jz0Var.getTranslationY() + cn.M(12.0f), cn.m / 2.0f, sz0Var.c);
        } else {
            V1 = cn.V1(jz0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + cn.m, f) + cn.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, V1);
        canvas.drawLine((getWidth() / 2.0f) - cn.M(16.0f), V1, (getWidth() / 2.0f) + cn.M(16.0f), V1, paint);
        canvas.restore();
        drawable.setAlpha((int) (pz0Var.getAlpha() * 255.0f));
        float translationY = pz0Var.getTranslationY() + pz0Var.getY() + pz0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        sz0 sz0Var = this.e0;
        if (view == sz0Var.x && sz0Var.m0 && sz0Var.o0 > 0 && sz0Var.n0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + cn.Y1(sz0Var.l0, sz0Var.n0, view.getWidth()), view.getY() + cn.Y1(sz0Var.l0, sz0Var.o0, view.getHeight()));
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
        jz0 jz0Var = this.e0.x;
        RectF rectF = this.c0;
        rectF.set(jz0Var.getLeft(), jz0Var.getTranslationY() + cn.M(24.0f), jz0Var.getRight(), getHeight());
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
        sz0 sz0Var = this.e0;
        Paint paint = sz0Var.Y;
        Paint paint2 = sz0Var.U;
        jz0 jz0Var = sz0Var.x;
        if (!this.b0) {
            super.onDraw(canvas);
            if (sz0Var.x0.getVisibility() != 0) {
                canvas.save();
                r01 r01Var = sz0Var.w;
                float f = 1.0f;
                if (r01Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    r01Var.a(canvas2, false, false, width, 1.0f - sz0Var.k0);
                } else {
                    canvas2 = canvas;
                }
                if (!sz0Var.a0) {
                    int u0 = l8c.u0(l8c.X5, sz0Var.J);
                    paint2.setColor(u0);
                    sz0Var.H.setFlickerViewColor(u0);
                    cy cyVar = sz0Var.c1;
                    if (cyVar != null) {
                        if (cn.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cyVar.b(z, false);
                        sz0Var.c1.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, sz0Var.T);
                v01 v01Var = sz0Var.s;
                if (v01Var != null) {
                    i = (int) v01Var.K;
                } else {
                    i = 0;
                }
                paint.setColor(sz0Var.V);
                float M = cn.M(16.0f);
                if (!cn.S1()) {
                    f = 1.0f - sz0Var.c;
                }
                float f2 = M * f;
                rectF.set(cn.Y1(sz0Var.k0, jz0Var.getLeft(), 0), cn.V1(jz0Var.getTranslationY(), 0.0f, sz0Var.c), jz0Var.getRight(), jz0Var.getTranslationY() + cn.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = jz0Var.getLeft();
                rectF.set(cn.Y1(sz0Var.k0, left, 0), jz0Var.getTranslationY() + cn.M(24.0f), cn.Y1(sz0Var.k0, jz0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sz0 sz0Var = this.e0;
        jz0 jz0Var = sz0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= cn.V1(jz0Var.getTranslationY() + cn.M(24.0f), 0.0f, sz0Var.c) || motionEvent.getX() > jz0Var.getRight() || motionEvent.getX() < jz0Var.getLeft())) {
            sz0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
            sz0 sz0Var = this.e0;
            sz0Var.L();
            LaunchActivity launchActivity = LaunchActivity.O1;
            if (launchActivity != null && sz0Var.i0) {
                launchActivity.E0(sz0Var.W);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        sz0 sz0Var = this.e0;
        Paint paint = sz0Var.U;
        rz0 rz0Var = sz0Var.f;
        pz0 pz0Var = sz0Var.b0;
        h8c h8cVar = sz0Var.J;
        if (pz0Var != null && rz0Var != null) {
            try {
                if (sz0Var.H != null && paint != null) {
                    if (!sz0Var.Z) {
                        int i = sz0Var.z0;
                        if (i < 0) {
                            i = l8c.X5;
                        }
                        int u02 = l8c.u0(i, h8cVar);
                        int i2 = sz0Var.V;
                        if (u02 != i2) {
                            sz0Var.V = u02;
                            if ((pz0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) pz0Var.getBackground()).getColor() == i2) {
                                pz0Var.setBackgroundColor(sz0Var.V);
                            }
                        }
                    }
                    if (sz0Var.M0 && sz0Var.q0 != null && (u0 = l8c.u0(l8c.U6, h8cVar)) != sz0Var.W) {
                        sz0Var.D(u0, false);
                        sz0Var.M0 = true;
                    }
                    if (sz0Var.a == sz0Var.b) {
                        int v0 = l8c.v0(null, l8c.rj, false);
                        sz0Var.b = v0;
                        sz0Var.a = v0;
                    }
                    int color = paint.getColor();
                    if (!sz0Var.Z) {
                        color = (((((((((((color * 31) + l8c.u0(l8c.A6, h8cVar)) * 31) + l8c.u0(l8c.o8, h8cVar)) * 31) + l8c.u0(l8c.A8, h8cVar)) * 31) + l8c.u0(l8c.y8, h8cVar)) * 31) + l8c.u0(l8c.z8, h8cVar)) * 31) + l8c.u0(l8c.C5, h8cVar);
                    }
                    if (!sz0Var.N0 || color != sz0Var.O0) {
                        sz0Var.N0 = true;
                        sz0Var.O0 = color;
                        sz0Var.F();
                    }
                    sz0Var.J();
                    rz0Var.invalidate();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        sz0 sz0Var = this.e0;
        jz0 jz0Var = sz0Var.x;
        RectF rectF3 = this.c0;
        rectF3.set(jz0Var.getLeft(), jz0Var.getTranslationY() + cn.M(24.0f), jz0Var.getRight(), getHeight());
        cn.e2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.d0.rewind();
        float M = cn.M(16.0f);
        float f3 = 1.0f;
        if (!cn.S1()) {
            f3 = 1.0f - sz0Var.c;
        }
        float V1 = cn.V1(M * f3, cn.M(18.0f), f);
        this.d0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.drawPaint(sz0Var.U);
        if (jz0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * cn.M(51.0f)) + Math.max(jz0Var.getY(), rectF2.top));
            jz0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return V1;
    }
}

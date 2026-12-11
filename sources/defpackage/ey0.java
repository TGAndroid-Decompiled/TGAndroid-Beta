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
public final class ey0 extends bva implements nz0 {
    public final Paint T;
    public boolean U;
    public final RectF V;
    private final Path W;
    public final fy0 a0;

    public ey0(fy0 fy0Var, Context context) {
        super(context, null);
        this.a0 = fy0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.T = new Paint(1);
        this.V = new RectF();
        this.W = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.a7));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.u8));
        hashSet.add(Integer.valueOf(jwb.G8));
        hashSet.add(Integer.valueOf(jwb.E8));
        hashSet.add(Integer.valueOf(jwb.F8));
        hashSet.add(Integer.valueOf(jwb.I5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        fy0 fy0Var = this.a0;
        q68 q68Var = fy0Var.u0;
        Rect rect = fy0Var.n;
        Rect rect2 = fy0Var.h;
        if (!this.U) {
            int visibility = q68Var.getVisibility();
            Paint paint2 = this.T;
            if (visibility != 0) {
                float f2 = fy0Var.h0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(jwb.r1(fy0Var.S0, fy0Var.T));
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
            if (fy0Var.w != null && !am.R1()) {
                canvas.save();
                canvas.translate((1.0f - fy0Var.h0) * rect.left, 0.0f);
                dz0 dz0Var = fy0Var.w;
                int X1 = am.X1(fy0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                dz0Var.a(canvas, true, false, X1, 1.0f - fy0Var.h0);
                canvas.translate((1.0f - fy0Var.h0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (q68Var.getVisibility() != 0) {
                paint2.setColor(jwb.r1(fy0Var.S0, fy0Var.T));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - fy0Var.h0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - fy0Var.h0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    by0 by0Var = fy0Var.n0;
                    if (by0Var != null && by0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - fy0Var.h0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(xz6.B(1.0f, fy0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        hz0 hz0Var;
        fy0 fy0Var = this.a0;
        Rect rect = fy0Var.n;
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            hz0Var = launchActivity.O();
        } else {
            hz0Var = null;
        }
        if (hz0Var != null && rect != null) {
            int i = (int) ((1.0f - fy0Var.h0) * ((int) hz0Var.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !am.R1()) {
                return hz0Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float U1;
        fy0 fy0Var = this.a0;
        Rect rect = fy0Var.n;
        Paint paint = fy0Var.P;
        cy0 cy0Var = fy0Var.Y;
        Drawable drawable = fy0Var.a0;
        if (this.U) {
            return;
        }
        super.draw(canvas);
        if (am.R1()) {
            f = 0.0f;
        } else {
            f = fy0Var.c;
        }
        paint.setColor(fy0Var.a);
        paint.setAlpha((int) ((1.0f - fy0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean R1 = am.R1();
        wx0 wx0Var = fy0Var.x;
        if (R1) {
            U1 = am.U1(wx0Var.getTranslationY() + am.M(12.0f), am.m / 2.0f, fy0Var.c);
        } else {
            U1 = am.U1(wx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + am.m, f) + am.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, U1);
        canvas.drawLine((getWidth() / 2.0f) - am.M(16.0f), U1, (getWidth() / 2.0f) + am.M(16.0f), U1, paint);
        canvas.restore();
        drawable.setAlpha((int) (cy0Var.getAlpha() * 255.0f));
        float translationY = cy0Var.getTranslationY() + cy0Var.getY() + cy0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        fy0 fy0Var = this.a0;
        if (view == fy0Var.x && fy0Var.j0 && fy0Var.l0 > 0 && fy0Var.k0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + am.X1(fy0Var.i0, fy0Var.k0, view.getWidth()), view.getY() + am.X1(fy0Var.i0, fy0Var.l0, view.getHeight()));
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
        wx0 wx0Var = this.a0.x;
        RectF rectF = this.V;
        rectF.set(wx0Var.getLeft(), wx0Var.getTranslationY() + am.M(24.0f), wx0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new yz((byte) 2));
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
        fy0 fy0Var = this.a0;
        Paint paint = fy0Var.V;
        Paint paint2 = fy0Var.R;
        wx0 wx0Var = fy0Var.x;
        if (!this.U) {
            super.onDraw(canvas);
            if (fy0Var.u0.getVisibility() != 0) {
                canvas.save();
                dz0 dz0Var = fy0Var.w;
                float f = 1.0f;
                if (dz0Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    dz0Var.a(canvas2, false, false, width, 1.0f - fy0Var.h0);
                } else {
                    canvas2 = canvas;
                }
                if (!fy0Var.X) {
                    int w0 = jwb.w0(jwb.d6, fy0Var.G);
                    paint2.setColor(w0);
                    fy0Var.E.setFlickerViewColor(w0);
                    yw ywVar = fy0Var.Z0;
                    if (ywVar != null) {
                        if (am.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ywVar.b(z, false);
                        fy0Var.Z0.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = am.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, fy0Var.Q);
                hz0 hz0Var = fy0Var.s;
                if (hz0Var != null) {
                    i = (int) hz0Var.H;
                } else {
                    i = 0;
                }
                paint.setColor(fy0Var.S);
                float M = am.M(16.0f);
                if (!am.R1()) {
                    f = 1.0f - fy0Var.c;
                }
                float f2 = M * f;
                rectF.set(am.X1(fy0Var.h0, wx0Var.getLeft(), 0), am.U1(wx0Var.getTranslationY(), 0.0f, fy0Var.c), wx0Var.getRight(), wx0Var.getTranslationY() + am.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = wx0Var.getLeft();
                rectF.set(am.X1(fy0Var.h0, left, 0), wx0Var.getTranslationY() + am.M(24.0f), am.X1(fy0Var.h0, wx0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fy0 fy0Var = this.a0;
        wx0 wx0Var = fy0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= am.U1(wx0Var.getTranslationY() + am.M(24.0f), 0.0f, fy0Var.c) || motionEvent.getX() > wx0Var.getRight() || motionEvent.getX() < wx0Var.getLeft())) {
            fy0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.U != z) {
            this.U = z;
            invalidate();
            fy0 fy0Var = this.a0;
            fy0Var.L();
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity != null && fy0Var.f0) {
                launchActivity.D0(fy0Var.T);
            }
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        fy0 fy0Var = this.a0;
        Paint paint = fy0Var.R;
        ey0 ey0Var = fy0Var.f;
        cy0 cy0Var = fy0Var.Y;
        ewb ewbVar = fy0Var.G;
        if (cy0Var != null && ey0Var != null) {
            try {
                if (fy0Var.E != null && paint != null) {
                    if (!fy0Var.W) {
                        int i = fy0Var.w0;
                        if (i < 0) {
                            i = jwb.d6;
                        }
                        int w02 = jwb.w0(i, ewbVar);
                        int i2 = fy0Var.S;
                        if (w02 != i2) {
                            fy0Var.S = w02;
                            if ((cy0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) cy0Var.getBackground()).getColor() == i2) {
                                cy0Var.setBackgroundColor(fy0Var.S);
                            }
                        }
                    }
                    if (fy0Var.J0 && fy0Var.n0 != null && (w0 = jwb.w0(jwb.a7, ewbVar)) != fy0Var.T) {
                        fy0Var.D(w0, false);
                        fy0Var.J0 = true;
                    }
                    if (fy0Var.a == fy0Var.b) {
                        int x0 = jwb.x0(null, jwb.xj, false);
                        fy0Var.b = x0;
                        fy0Var.a = x0;
                    }
                    int color = paint.getColor();
                    if (!fy0Var.W) {
                        color = (((((((((((color * 31) + jwb.w0(jwb.G6, ewbVar)) * 31) + jwb.w0(jwb.u8, ewbVar)) * 31) + jwb.w0(jwb.G8, ewbVar)) * 31) + jwb.w0(jwb.E8, ewbVar)) * 31) + jwb.w0(jwb.F8, ewbVar)) * 31) + jwb.w0(jwb.I5, ewbVar);
                    }
                    if (!fy0Var.K0 || color != fy0Var.L0) {
                        fy0Var.K0 = true;
                        fy0Var.L0 = color;
                        fy0Var.F();
                    }
                    fy0Var.J();
                    ey0Var.invalidate();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        fy0 fy0Var = this.a0;
        wx0 wx0Var = fy0Var.x;
        RectF rectF3 = this.V;
        rectF3.set(wx0Var.getLeft(), wx0Var.getTranslationY() + am.M(24.0f), wx0Var.getRight(), getHeight());
        am.d2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.W.rewind();
        float M = am.M(16.0f);
        float f3 = 1.0f;
        if (!am.R1()) {
            f3 = 1.0f - fy0Var.c;
        }
        float U1 = am.U1(M * f3, am.M(18.0f), f);
        this.W.addRoundRect(rectF2, U1, U1, Path.Direction.CW);
        canvas.clipPath(this.W);
        canvas.drawPaint(fy0Var.R);
        if (wx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * am.M(51.0f)) + Math.max(wx0Var.getY(), rectF2.top));
            wx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return U1;
    }
}

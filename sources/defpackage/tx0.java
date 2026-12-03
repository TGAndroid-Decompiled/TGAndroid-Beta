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
public final class tx0 extends osa implements cz0 {
    public final Paint q0;
    public boolean r0;
    public final RectF s0;
    private final Path t0;
    public final ux0 u0;

    public tx0(ux0 ux0Var, Context context) {
        super(context, null);
        this.u0 = ux0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.q0 = new Paint(1);
        this.s0 = new RectF();
        this.t0 = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.a7));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.u8));
        hashSet.add(Integer.valueOf(wtb.G8));
        hashSet.add(Integer.valueOf(wtb.E8));
        hashSet.add(Integer.valueOf(wtb.F8));
        hashSet.add(Integer.valueOf(wtb.I5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        ux0 ux0Var = this.u0;
        d48 d48Var = ux0Var.u0;
        Rect rect = ux0Var.n;
        Rect rect2 = ux0Var.h;
        if (!this.r0) {
            int visibility = d48Var.getVisibility();
            Paint paint2 = this.q0;
            if (visibility != 0) {
                float f2 = ux0Var.h0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(wtb.p1(ux0Var.S0, ux0Var.T));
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
            if (ux0Var.w != null && !ol.P1()) {
                canvas.save();
                canvas.translate((1.0f - ux0Var.h0) * rect.left, 0.0f);
                sy0 sy0Var = ux0Var.w;
                int V1 = ol.V1(ux0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                sy0Var.a(canvas, true, false, V1, 1.0f - ux0Var.h0);
                canvas.translate((1.0f - ux0Var.h0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (d48Var.getVisibility() != 0) {
                paint2.setColor(wtb.p1(ux0Var.S0, ux0Var.T));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - ux0Var.h0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - ux0Var.h0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    qx0 qx0Var = ux0Var.n0;
                    if (qx0Var != null && qx0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - ux0Var.h0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(my6.B(1.0f, ux0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wy0 wy0Var;
        ux0 ux0Var = this.u0;
        Rect rect = ux0Var.n;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            wy0Var = launchActivity.O();
        } else {
            wy0Var = null;
        }
        if (wy0Var != null && rect != null) {
            int i = (int) ((1.0f - ux0Var.h0) * ((int) wy0Var.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !ol.P1()) {
                return wy0Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float S1;
        ux0 ux0Var = this.u0;
        Rect rect = ux0Var.n;
        Paint paint = ux0Var.P;
        rx0 rx0Var = ux0Var.Y;
        Drawable drawable = ux0Var.a0;
        if (this.r0) {
            return;
        }
        super.draw(canvas);
        if (ol.P1()) {
            f = 0.0f;
        } else {
            f = ux0Var.c;
        }
        paint.setColor(ux0Var.a);
        paint.setAlpha((int) ((1.0f - ux0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean P1 = ol.P1();
        lx0 lx0Var = ux0Var.x;
        if (P1) {
            S1 = ol.S1(lx0Var.getTranslationY() + ol.M(12.0f), ol.m / 2.0f, ux0Var.c);
        } else {
            S1 = ol.S1(lx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + ol.m, f) + ol.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, S1);
        canvas.drawLine((getWidth() / 2.0f) - ol.M(16.0f), S1, (getWidth() / 2.0f) + ol.M(16.0f), S1, paint);
        canvas.restore();
        drawable.setAlpha((int) (rx0Var.getAlpha() * 255.0f));
        float translationY = rx0Var.getTranslationY() + rx0Var.getY() + rx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        ux0 ux0Var = this.u0;
        if (view == ux0Var.x && ux0Var.j0 && ux0Var.l0 > 0 && ux0Var.k0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + ol.V1(ux0Var.i0, ux0Var.k0, view.getWidth()), view.getY() + ol.V1(ux0Var.i0, ux0Var.l0, view.getHeight()));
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
        lx0 lx0Var = this.u0.x;
        RectF rectF = this.s0;
        rectF.set(lx0Var.getLeft(), lx0Var.getTranslationY() + ol.M(24.0f), lx0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new nz((byte) 2));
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
        ux0 ux0Var = this.u0;
        Paint paint = ux0Var.V;
        Paint paint2 = ux0Var.R;
        lx0 lx0Var = ux0Var.x;
        if (!this.r0) {
            super.onDraw(canvas);
            if (ux0Var.u0.getVisibility() != 0) {
                canvas.save();
                sy0 sy0Var = ux0Var.w;
                float f = 1.0f;
                if (sy0Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    sy0Var.a(canvas2, false, false, width, 1.0f - ux0Var.h0);
                } else {
                    canvas2 = canvas;
                }
                if (!ux0Var.X) {
                    int v0 = wtb.v0(wtb.d6, ux0Var.G);
                    paint2.setColor(v0);
                    ux0Var.E.setFlickerViewColor(v0);
                    ow owVar = ux0Var.Z0;
                    if (owVar != null) {
                        if (ol.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        owVar.b(z, false);
                        ux0Var.Z0.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, ux0Var.Q);
                wy0 wy0Var = ux0Var.s;
                if (wy0Var != null) {
                    i = (int) wy0Var.H;
                } else {
                    i = 0;
                }
                paint.setColor(ux0Var.S);
                float M = ol.M(16.0f);
                if (!ol.P1()) {
                    f = 1.0f - ux0Var.c;
                }
                float f2 = M * f;
                rectF.set(ol.V1(ux0Var.h0, lx0Var.getLeft(), 0), ol.S1(lx0Var.getTranslationY(), 0.0f, ux0Var.c), lx0Var.getRight(), lx0Var.getTranslationY() + ol.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = lx0Var.getLeft();
                rectF.set(ol.V1(ux0Var.h0, left, 0), lx0Var.getTranslationY() + ol.M(24.0f), ol.V1(ux0Var.h0, lx0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ux0 ux0Var = this.u0;
        lx0 lx0Var = ux0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= ol.S1(lx0Var.getTranslationY() + ol.M(24.0f), 0.0f, ux0Var.c) || motionEvent.getX() > lx0Var.getRight() || motionEvent.getX() < lx0Var.getLeft())) {
            ux0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            invalidate();
            ux0 ux0Var = this.u0;
            ux0Var.L();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && ux0Var.f0) {
                launchActivity.D0(ux0Var.T);
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        ux0 ux0Var = this.u0;
        Paint paint = ux0Var.R;
        tx0 tx0Var = ux0Var.f;
        rx0 rx0Var = ux0Var.Y;
        rtb rtbVar = ux0Var.G;
        if (rx0Var != null && tx0Var != null) {
            try {
                if (ux0Var.E != null && paint != null) {
                    if (!ux0Var.W) {
                        int i = ux0Var.w0;
                        if (i < 0) {
                            i = wtb.d6;
                        }
                        int v02 = wtb.v0(i, rtbVar);
                        int i2 = ux0Var.S;
                        if (v02 != i2) {
                            ux0Var.S = v02;
                            if ((rx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) rx0Var.getBackground()).getColor() == i2) {
                                rx0Var.setBackgroundColor(ux0Var.S);
                            }
                        }
                    }
                    if (ux0Var.J0 && ux0Var.n0 != null && (v0 = wtb.v0(wtb.a7, rtbVar)) != ux0Var.T) {
                        ux0Var.D(v0, false);
                        ux0Var.J0 = true;
                    }
                    if (ux0Var.a == ux0Var.b) {
                        int w0 = wtb.w0(null, wtb.zj, false);
                        ux0Var.b = w0;
                        ux0Var.a = w0;
                    }
                    int color = paint.getColor();
                    if (!ux0Var.W) {
                        color = (((((((((((color * 31) + wtb.v0(wtb.G6, rtbVar)) * 31) + wtb.v0(wtb.u8, rtbVar)) * 31) + wtb.v0(wtb.G8, rtbVar)) * 31) + wtb.v0(wtb.E8, rtbVar)) * 31) + wtb.v0(wtb.F8, rtbVar)) * 31) + wtb.v0(wtb.I5, rtbVar);
                    }
                    if (!ux0Var.K0 || color != ux0Var.L0) {
                        ux0Var.K0 = true;
                        ux0Var.L0 = color;
                        ux0Var.F();
                    }
                    ux0Var.J();
                    tx0Var.invalidate();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        ux0 ux0Var = this.u0;
        lx0 lx0Var = ux0Var.x;
        RectF rectF3 = this.s0;
        rectF3.set(lx0Var.getLeft(), lx0Var.getTranslationY() + ol.M(24.0f), lx0Var.getRight(), getHeight());
        ol.b2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.t0.rewind();
        float M = ol.M(16.0f);
        float f3 = 1.0f;
        if (!ol.P1()) {
            f3 = 1.0f - ux0Var.c;
        }
        float S1 = ol.S1(M * f3, ol.M(18.0f), f);
        this.t0.addRoundRect(rectF2, S1, S1, Path.Direction.CW);
        canvas.clipPath(this.t0);
        canvas.drawPaint(ux0Var.R);
        if (lx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * ol.M(51.0f)) + Math.max(lx0Var.getY(), rectF2.top));
            lx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return S1;
    }
}

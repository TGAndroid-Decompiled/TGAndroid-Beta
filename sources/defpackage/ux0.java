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
public final class ux0 extends psa implements dz0 {
    public final Paint q0;
    public boolean r0;
    public final RectF s0;
    private final Path t0;
    public final vx0 u0;

    public ux0(vx0 vx0Var, Context context) {
        super(context, null);
        this.u0 = vx0Var;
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
        vx0 vx0Var = this.u0;
        e48 e48Var = vx0Var.u0;
        Rect rect = vx0Var.n;
        Rect rect2 = vx0Var.h;
        if (!this.r0) {
            int visibility = e48Var.getVisibility();
            Paint paint2 = this.q0;
            if (visibility != 0) {
                float f2 = vx0Var.h0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(wtb.p1(vx0Var.S0, vx0Var.T));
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
            if (vx0Var.w != null && !pl.Q1()) {
                canvas.save();
                canvas.translate((1.0f - vx0Var.h0) * rect.left, 0.0f);
                ty0 ty0Var = vx0Var.w;
                int W1 = pl.W1(vx0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                ty0Var.a(canvas, true, false, W1, 1.0f - vx0Var.h0);
                canvas.translate((1.0f - vx0Var.h0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (e48Var.getVisibility() != 0) {
                paint2.setColor(wtb.p1(vx0Var.S0, vx0Var.T));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - vx0Var.h0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - vx0Var.h0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    rx0 rx0Var = vx0Var.n0;
                    if (rx0Var != null && rx0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - vx0Var.h0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(x07.z(1.0f, vx0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xy0 xy0Var;
        vx0 vx0Var = this.u0;
        Rect rect = vx0Var.n;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            xy0Var = launchActivity.O();
        } else {
            xy0Var = null;
        }
        if (xy0Var != null && rect != null) {
            int i = (int) ((1.0f - vx0Var.h0) * ((int) xy0Var.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !pl.Q1()) {
                return xy0Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float T1;
        vx0 vx0Var = this.u0;
        Rect rect = vx0Var.n;
        Paint paint = vx0Var.P;
        sx0 sx0Var = vx0Var.Y;
        Drawable drawable = vx0Var.a0;
        if (this.r0) {
            return;
        }
        super.draw(canvas);
        if (pl.Q1()) {
            f = 0.0f;
        } else {
            f = vx0Var.c;
        }
        paint.setColor(vx0Var.a);
        paint.setAlpha((int) ((1.0f - vx0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean Q1 = pl.Q1();
        mx0 mx0Var = vx0Var.x;
        if (Q1) {
            T1 = pl.T1(mx0Var.getTranslationY() + pl.M(12.0f), pl.m / 2.0f, vx0Var.c);
        } else {
            T1 = pl.T1(mx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + pl.m, f) + pl.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, T1);
        canvas.drawLine((getWidth() / 2.0f) - pl.M(16.0f), T1, (getWidth() / 2.0f) + pl.M(16.0f), T1, paint);
        canvas.restore();
        drawable.setAlpha((int) (sx0Var.getAlpha() * 255.0f));
        float translationY = sx0Var.getTranslationY() + sx0Var.getY() + sx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        vx0 vx0Var = this.u0;
        if (view == vx0Var.x && vx0Var.j0 && vx0Var.l0 > 0 && vx0Var.k0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + pl.W1(vx0Var.i0, vx0Var.k0, view.getWidth()), view.getY() + pl.W1(vx0Var.i0, vx0Var.l0, view.getHeight()));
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
        mx0 mx0Var = this.u0.x;
        RectF rectF = this.s0;
        rectF.set(mx0Var.getLeft(), mx0Var.getTranslationY() + pl.M(24.0f), mx0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new oz((byte) 2));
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
        vx0 vx0Var = this.u0;
        Paint paint = vx0Var.V;
        Paint paint2 = vx0Var.R;
        mx0 mx0Var = vx0Var.x;
        if (!this.r0) {
            super.onDraw(canvas);
            if (vx0Var.u0.getVisibility() != 0) {
                canvas.save();
                ty0 ty0Var = vx0Var.w;
                float f = 1.0f;
                if (ty0Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    ty0Var.a(canvas2, false, false, width, 1.0f - vx0Var.h0);
                } else {
                    canvas2 = canvas;
                }
                if (!vx0Var.X) {
                    int v0 = wtb.v0(wtb.d6, vx0Var.G);
                    paint2.setColor(v0);
                    vx0Var.E.setFlickerViewColor(v0);
                    pw pwVar = vx0Var.Z0;
                    if (pwVar != null) {
                        if (pl.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        pwVar.b(z, false);
                        vx0Var.Z0.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, vx0Var.Q);
                xy0 xy0Var = vx0Var.s;
                if (xy0Var != null) {
                    i = (int) xy0Var.H;
                } else {
                    i = 0;
                }
                paint.setColor(vx0Var.S);
                float M = pl.M(16.0f);
                if (!pl.Q1()) {
                    f = 1.0f - vx0Var.c;
                }
                float f2 = M * f;
                rectF.set(pl.W1(vx0Var.h0, mx0Var.getLeft(), 0), pl.T1(mx0Var.getTranslationY(), 0.0f, vx0Var.c), mx0Var.getRight(), mx0Var.getTranslationY() + pl.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = mx0Var.getLeft();
                rectF.set(pl.W1(vx0Var.h0, left, 0), mx0Var.getTranslationY() + pl.M(24.0f), pl.W1(vx0Var.h0, mx0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vx0 vx0Var = this.u0;
        mx0 mx0Var = vx0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= pl.T1(mx0Var.getTranslationY() + pl.M(24.0f), 0.0f, vx0Var.c) || motionEvent.getX() > mx0Var.getRight() || motionEvent.getX() < mx0Var.getLeft())) {
            vx0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            invalidate();
            vx0 vx0Var = this.u0;
            vx0Var.L();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && vx0Var.f0) {
                launchActivity.D0(vx0Var.T);
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        vx0 vx0Var = this.u0;
        Paint paint = vx0Var.R;
        ux0 ux0Var = vx0Var.f;
        sx0 sx0Var = vx0Var.Y;
        stb stbVar = vx0Var.G;
        if (sx0Var != null && ux0Var != null) {
            try {
                if (vx0Var.E != null && paint != null) {
                    if (!vx0Var.W) {
                        int i = vx0Var.w0;
                        if (i < 0) {
                            i = wtb.d6;
                        }
                        int v02 = wtb.v0(i, stbVar);
                        int i2 = vx0Var.S;
                        if (v02 != i2) {
                            vx0Var.S = v02;
                            if ((sx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) sx0Var.getBackground()).getColor() == i2) {
                                sx0Var.setBackgroundColor(vx0Var.S);
                            }
                        }
                    }
                    if (vx0Var.J0 && vx0Var.n0 != null && (v0 = wtb.v0(wtb.a7, stbVar)) != vx0Var.T) {
                        vx0Var.D(v0, false);
                        vx0Var.J0 = true;
                    }
                    if (vx0Var.a == vx0Var.b) {
                        int w0 = wtb.w0(null, wtb.zj, false);
                        vx0Var.b = w0;
                        vx0Var.a = w0;
                    }
                    int color = paint.getColor();
                    if (!vx0Var.W) {
                        color = (((((((((((color * 31) + wtb.v0(wtb.G6, stbVar)) * 31) + wtb.v0(wtb.u8, stbVar)) * 31) + wtb.v0(wtb.G8, stbVar)) * 31) + wtb.v0(wtb.E8, stbVar)) * 31) + wtb.v0(wtb.F8, stbVar)) * 31) + wtb.v0(wtb.I5, stbVar);
                    }
                    if (!vx0Var.K0 || color != vx0Var.L0) {
                        vx0Var.K0 = true;
                        vx0Var.L0 = color;
                        vx0Var.F();
                    }
                    vx0Var.J();
                    ux0Var.invalidate();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        vx0 vx0Var = this.u0;
        mx0 mx0Var = vx0Var.x;
        RectF rectF3 = this.s0;
        rectF3.set(mx0Var.getLeft(), mx0Var.getTranslationY() + pl.M(24.0f), mx0Var.getRight(), getHeight());
        pl.c2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.t0.rewind();
        float M = pl.M(16.0f);
        float f3 = 1.0f;
        if (!pl.Q1()) {
            f3 = 1.0f - vx0Var.c;
        }
        float T1 = pl.T1(M * f3, pl.M(18.0f), f);
        this.t0.addRoundRect(rectF2, T1, T1, Path.Direction.CW);
        canvas.clipPath(this.t0);
        canvas.drawPaint(vx0Var.R);
        if (mx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * pl.M(51.0f)) + Math.max(mx0Var.getY(), rectF2.top));
            mx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return T1;
    }
}

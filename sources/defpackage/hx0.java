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
public final class hx0 extends vra implements qy0 {
    public final Paint m0;
    public boolean n0;
    public final RectF o0;
    private final Path p0;
    public final ix0 q0;

    public hx0(ix0 ix0Var, Context context) {
        super(context, null);
        this.q0 = ix0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.m0 = new Paint(1);
        this.o0 = new RectF();
        this.p0 = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.d6));
        hashSet.add(Integer.valueOf(ctb.a7));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.u8));
        hashSet.add(Integer.valueOf(ctb.G8));
        hashSet.add(Integer.valueOf(ctb.E8));
        hashSet.add(Integer.valueOf(ctb.F8));
        hashSet.add(Integer.valueOf(ctb.I5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        ix0 ix0Var = this.q0;
        o38 o38Var = ix0Var.u0;
        Rect rect = ix0Var.n;
        Rect rect2 = ix0Var.h;
        if (!this.n0) {
            int visibility = o38Var.getVisibility();
            Paint paint2 = this.m0;
            if (visibility != 0) {
                float f2 = ix0Var.h0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(ctb.p1(ix0Var.S0, ix0Var.T));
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
            if (ix0Var.w != null && !gl.P1()) {
                canvas.save();
                canvas.translate((1.0f - ix0Var.h0) * rect.left, 0.0f);
                gy0 gy0Var = ix0Var.w;
                int V1 = gl.V1(ix0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                gy0Var.a(canvas, true, false, V1, 1.0f - ix0Var.h0);
                canvas.translate((1.0f - ix0Var.h0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (o38Var.getVisibility() != 0) {
                paint2.setColor(ctb.p1(ix0Var.S0, ix0Var.T));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - ix0Var.h0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - ix0Var.h0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    ex0 ex0Var = ix0Var.n0;
                    if (ex0Var != null && ex0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - ix0Var.h0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(sw6.B(1.0f, ix0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ky0 ky0Var;
        ix0 ix0Var = this.q0;
        Rect rect = ix0Var.n;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            ky0Var = launchActivity.O();
        } else {
            ky0Var = null;
        }
        if (ky0Var != null && rect != null) {
            int i = (int) ((1.0f - ix0Var.h0) * ((int) ky0Var.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !gl.P1()) {
                return ky0Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float S1;
        ix0 ix0Var = this.q0;
        Rect rect = ix0Var.n;
        Paint paint = ix0Var.P;
        fx0 fx0Var = ix0Var.Y;
        Drawable drawable = ix0Var.a0;
        if (this.n0) {
            return;
        }
        super.draw(canvas);
        if (gl.P1()) {
            f = 0.0f;
        } else {
            f = ix0Var.c;
        }
        paint.setColor(ix0Var.a);
        paint.setAlpha((int) ((1.0f - ix0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean P1 = gl.P1();
        zw0 zw0Var = ix0Var.x;
        if (P1) {
            S1 = gl.S1(zw0Var.getTranslationY() + gl.M(12.0f), gl.m / 2.0f, ix0Var.c);
        } else {
            S1 = gl.S1(zw0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + gl.m, f) + gl.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, S1);
        canvas.drawLine((getWidth() / 2.0f) - gl.M(16.0f), S1, (getWidth() / 2.0f) + gl.M(16.0f), S1, paint);
        canvas.restore();
        drawable.setAlpha((int) (fx0Var.getAlpha() * 255.0f));
        float translationY = fx0Var.getTranslationY() + fx0Var.getY() + fx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        ix0 ix0Var = this.q0;
        if (view == ix0Var.x && ix0Var.j0 && ix0Var.l0 > 0 && ix0Var.k0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + gl.V1(ix0Var.i0, ix0Var.k0, view.getWidth()), view.getY() + gl.V1(ix0Var.i0, ix0Var.l0, view.getHeight()));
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
        zw0 zw0Var = this.q0.x;
        RectF rectF = this.o0;
        rectF.set(zw0Var.getLeft(), zw0Var.getTranslationY() + gl.M(24.0f), zw0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new az((byte) 2));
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
        ix0 ix0Var = this.q0;
        Paint paint = ix0Var.V;
        Paint paint2 = ix0Var.R;
        zw0 zw0Var = ix0Var.x;
        if (!this.n0) {
            super.onDraw(canvas);
            if (ix0Var.u0.getVisibility() != 0) {
                canvas.save();
                gy0 gy0Var = ix0Var.w;
                float f = 1.0f;
                if (gy0Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    gy0Var.a(canvas2, false, false, width, 1.0f - ix0Var.h0);
                } else {
                    canvas2 = canvas;
                }
                if (!ix0Var.X) {
                    int v0 = ctb.v0(ctb.d6, ix0Var.G);
                    paint2.setColor(v0);
                    ix0Var.E.setFlickerViewColor(v0);
                    bw bwVar = ix0Var.Z0;
                    if (bwVar != null) {
                        if (gl.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        bwVar.b(z, false);
                        ix0Var.Z0.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, ix0Var.Q);
                ky0 ky0Var = ix0Var.s;
                if (ky0Var != null) {
                    i = (int) ky0Var.H;
                } else {
                    i = 0;
                }
                paint.setColor(ix0Var.S);
                float M = gl.M(16.0f);
                if (!gl.P1()) {
                    f = 1.0f - ix0Var.c;
                }
                float f2 = M * f;
                rectF.set(gl.V1(ix0Var.h0, zw0Var.getLeft(), 0), gl.S1(zw0Var.getTranslationY(), 0.0f, ix0Var.c), zw0Var.getRight(), zw0Var.getTranslationY() + gl.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = zw0Var.getLeft();
                rectF.set(gl.V1(ix0Var.h0, left, 0), zw0Var.getTranslationY() + gl.M(24.0f), gl.V1(ix0Var.h0, zw0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ix0 ix0Var = this.q0;
        zw0 zw0Var = ix0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= gl.S1(zw0Var.getTranslationY() + gl.M(24.0f), 0.0f, ix0Var.c) || motionEvent.getX() > zw0Var.getRight() || motionEvent.getX() < zw0Var.getLeft())) {
            ix0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            invalidate();
            ix0 ix0Var = this.q0;
            ix0Var.L();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && ix0Var.f0) {
                launchActivity.D0(ix0Var.T);
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        ix0 ix0Var = this.q0;
        Paint paint = ix0Var.R;
        hx0 hx0Var = ix0Var.f;
        fx0 fx0Var = ix0Var.Y;
        ysb ysbVar = ix0Var.G;
        if (fx0Var != null && hx0Var != null) {
            try {
                if (ix0Var.E != null && paint != null) {
                    if (!ix0Var.W) {
                        int i = ix0Var.w0;
                        if (i < 0) {
                            i = ctb.d6;
                        }
                        int v02 = ctb.v0(i, ysbVar);
                        int i2 = ix0Var.S;
                        if (v02 != i2) {
                            ix0Var.S = v02;
                            if ((fx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) fx0Var.getBackground()).getColor() == i2) {
                                fx0Var.setBackgroundColor(ix0Var.S);
                            }
                        }
                    }
                    if (ix0Var.J0 && ix0Var.n0 != null && (v0 = ctb.v0(ctb.a7, ysbVar)) != ix0Var.T) {
                        ix0Var.D(v0, false);
                        ix0Var.J0 = true;
                    }
                    if (ix0Var.a == ix0Var.b) {
                        int w0 = ctb.w0(null, ctb.zj, false);
                        ix0Var.b = w0;
                        ix0Var.a = w0;
                    }
                    int color = paint.getColor();
                    if (!ix0Var.W) {
                        color = (((((((((((color * 31) + ctb.v0(ctb.G6, ysbVar)) * 31) + ctb.v0(ctb.u8, ysbVar)) * 31) + ctb.v0(ctb.G8, ysbVar)) * 31) + ctb.v0(ctb.E8, ysbVar)) * 31) + ctb.v0(ctb.F8, ysbVar)) * 31) + ctb.v0(ctb.I5, ysbVar);
                    }
                    if (!ix0Var.K0 || color != ix0Var.L0) {
                        ix0Var.K0 = true;
                        ix0Var.L0 = color;
                        ix0Var.F();
                    }
                    ix0Var.J();
                    hx0Var.invalidate();
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        ix0 ix0Var = this.q0;
        zw0 zw0Var = ix0Var.x;
        RectF rectF3 = this.o0;
        rectF3.set(zw0Var.getLeft(), zw0Var.getTranslationY() + gl.M(24.0f), zw0Var.getRight(), getHeight());
        gl.b2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.p0.rewind();
        float M = gl.M(16.0f);
        float f3 = 1.0f;
        if (!gl.P1()) {
            f3 = 1.0f - ix0Var.c;
        }
        float S1 = gl.S1(M * f3, gl.M(18.0f), f);
        this.p0.addRoundRect(rectF2, S1, S1, Path.Direction.CW);
        canvas.clipPath(this.p0);
        canvas.drawPaint(ix0Var.R);
        if (zw0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * gl.M(51.0f)) + Math.max(zw0Var.getY(), rectF2.top));
            zw0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return S1;
    }
}

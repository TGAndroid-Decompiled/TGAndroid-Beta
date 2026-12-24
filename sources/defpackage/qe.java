package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class qe extends LinearLayout implements e8c {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final gc s;
    public final ef w;

    public qe(ef efVar, Context context) {
        super(context);
        this.w = efVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new gc(this, (byte) 1);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.d;
        ((View) getParent()).getLocationOnScreen(iArr);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float z = rl4.z(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + iArr[0]);
        float z2 = rl4.z(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + iArr[1]);
        if (z == this.f && z2 == this.h && scaleX == this.n && scaleY == this.r) {
            return false;
        }
        this.f = z;
        this.h = z2;
        this.n = scaleX;
        this.r = scaleY;
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        float M;
        RectF rectF;
        float f;
        ef efVar = this.w;
        if (efVar.U0) {
            if (efVar.j0 == 3 && efVar.r != null) {
                M = cn.M(18.0f);
                float scaleX = efVar.r.getScaleX() * efVar.r.getWidth();
                float scaleY = efVar.r.getScaleY() * efVar.r.getHeight();
                rectF = cn.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = cn.M(20.0f);
                rectF = cn.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            io0 io0Var = efVar.H0;
            if (io0Var != null) {
                io0Var.s(M);
                Matrix matrix = efVar.G0;
                Matrix matrix2 = this.e;
                matrix2.set(matrix);
                matrix2.postTranslate(-this.f, -this.h);
                float f2 = this.n;
                float f3 = 1.0f;
                if (f2 != 0.0f) {
                    f = 1.0f / f2;
                } else {
                    f = 1.0f;
                }
                float f4 = this.r;
                if (f4 != 0.0f) {
                    f3 = 1.0f / f4;
                }
                matrix2.postScale(f, f3);
                matrix2.postTranslate(this.f, this.h);
                efVar.F0.c(matrix2);
                efVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                efVar.H0.setBounds(rect);
                efVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(efVar.V0);
                canvas.drawRoundRect(rectF, M, M, this.b);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.w.U0) {
            getViewTreeObserver().addOnPreDrawListener(this.s);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this.s);
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ef efVar = this.w;
        if (efVar.L) {
            efVar.q();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ef efVar = this.w;
        if (efVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - efVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - efVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = efVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, efVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            le leVar = efVar.w;
            if (leVar != null) {
                if (efVar.y == null) {
                    efVar.y = new pe(this, (byte) 0);
                    leVar.getViewTreeObserver().addOnScrollChangedListener(efVar.y);
                }
                efVar.y.onScrollChanged();
            }
        }
        a();
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ef efVar = this.w;
        if (efVar.L) {
            efVar.q();
            return false;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        int i;
        int f;
        int f2;
        ef efVar = this.w;
        try {
            efVar.s();
            int i2 = efVar.c1;
            if (i2 >= 0 && (f2 = efVar.f(i2)) != efVar.V0) {
                efVar.V0 = f2;
                Drawable drawable = efVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(efVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = efVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    l8c.B1(efVar.V0, efVar.r.getBackground());
                }
                io0 io0Var = efVar.H0;
                if (io0Var != null) {
                    io0Var.updateColors();
                }
                qe qeVar = efVar.b1;
                if (qeVar != null) {
                    qeVar.invalidate();
                }
            }
            th6 th6Var = efVar.y0;
            if (th6Var != null) {
                th6Var.setProgressColor(efVar.f(l8c.z5));
                efVar.y0.setBackColor(efVar.f(l8c.A5));
                efVar.y0.invalidate();
            }
            if (efVar.w != null && (f = efVar.f(l8c.u5)) != efVar.e1) {
                efVar.e1 = f;
                cn.y3(efVar.w, f);
            }
            if (!efVar.h1) {
                e9b e9bVar = efVar.f;
                if (e9bVar != null && e9bVar.getCurrentTextColor() == efVar.f1) {
                    e9b e9bVar2 = efVar.f;
                    int f3 = efVar.f(l8c.d5);
                    efVar.f1 = f3;
                    e9bVar2.setTextColor(f3);
                }
                y14 y14Var = efVar.n;
                if (y14Var != null && y14Var.getCurrentTextColor() == efVar.g1) {
                    y14 y14Var2 = efVar.n;
                    if (efVar.a0) {
                        i = l8c.s6;
                    } else {
                        i = l8c.d5;
                    }
                    int f4 = efVar.f(i);
                    efVar.g1 = f4;
                    y14Var2.setTextColor(f4);
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

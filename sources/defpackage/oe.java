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
public final class oe extends LinearLayout implements tue {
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
    public final bf w;

    public oe(bf bfVar, Context context) {
        super(context);
        this.w = bfVar;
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
        float A = of4.A(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + iArr[0]);
        float A2 = of4.A(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + iArr[1]);
        if (A == this.f && A2 == this.h && scaleX == this.n && scaleY == this.r) {
            return false;
        }
        this.f = A;
        this.h = A2;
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
        bf bfVar = this.w;
        if (bfVar.U0) {
            if (bfVar.j0 == 3 && bfVar.r != null) {
                M = pm.M(18.0f);
                float scaleX = bfVar.r.getScaleX() * bfVar.r.getWidth();
                float scaleY = bfVar.r.getScaleY() * bfVar.r.getHeight();
                rectF = pm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = pm.M(20.0f);
                rectF = pm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            cn0 cn0Var = bfVar.H0;
            if (cn0Var != null) {
                cn0Var.s(M);
                Matrix matrix = bfVar.G0;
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
                bfVar.F0.c(matrix2);
                bfVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                bfVar.H0.setBounds(rect);
                bfVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(bfVar.V0);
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
        bf bfVar = this.w;
        if (bfVar.L) {
            bfVar.q();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bf bfVar = this.w;
        if (bfVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - bfVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - bfVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = bfVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, bfVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            je jeVar = bfVar.w;
            if (jeVar != null) {
                if (bfVar.y == null) {
                    bfVar.y = new ne(this, (byte) 0);
                    jeVar.getViewTreeObserver().addOnScrollChangedListener(bfVar.y);
                }
                bfVar.y.onScrollChanged();
            }
        }
        a();
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bf bfVar = this.w;
        if (bfVar.L) {
            bfVar.q();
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
        bf bfVar = this.w;
        try {
            bfVar.s();
            int i2 = bfVar.c1;
            if (i2 >= 0 && (f2 = bfVar.f(i2)) != bfVar.V0) {
                bfVar.V0 = f2;
                Drawable drawable = bfVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(bfVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = bfVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    ave.B1(bfVar.V0, bfVar.r.getBackground());
                }
                cn0 cn0Var = bfVar.H0;
                if (cn0Var != null) {
                    cn0Var.updateColors();
                }
                oe oeVar = bfVar.b1;
                if (oeVar != null) {
                    oeVar.invalidate();
                }
            }
            b86 b86Var = bfVar.y0;
            if (b86Var != null) {
                b86Var.setProgressColor(bfVar.f(ave.z5));
                bfVar.y0.setBackColor(bfVar.f(ave.A5));
                bfVar.y0.invalidate();
            }
            if (bfVar.w != null && (f = bfVar.f(ave.u5)) != bfVar.e1) {
                bfVar.e1 = f;
                pm.z3(bfVar.w, f);
            }
            if (!bfVar.h1) {
                ysa ysaVar = bfVar.f;
                if (ysaVar != null && ysaVar.getCurrentTextColor() == bfVar.f1) {
                    ysa ysaVar2 = bfVar.f;
                    int f3 = bfVar.f(ave.d5);
                    bfVar.f1 = f3;
                    ysaVar2.setTextColor(f3);
                }
                bx3 bx3Var = bfVar.n;
                if (bx3Var != null && bx3Var.getCurrentTextColor() == bfVar.g1) {
                    bx3 bx3Var2 = bfVar.n;
                    if (bfVar.a0) {
                        i = ave.s6;
                    } else {
                        i = ave.d5;
                    }
                    int f4 = bfVar.f(i);
                    bfVar.g1 = f4;
                    bx3Var2.setTextColor(f4);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

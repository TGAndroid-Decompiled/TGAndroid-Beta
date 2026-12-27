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
public final class qe extends LinearLayout implements hrd {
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
    public final df w;

    public qe(df dfVar, Context context) {
        super(context);
        this.w = dfVar;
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
        float z = kl4.z(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + iArr[0]);
        float z2 = kl4.z(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + iArr[1]);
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
        df dfVar = this.w;
        if (dfVar.U0) {
            if (dfVar.j0 == 3 && dfVar.r != null) {
                M = an.M(18.0f);
                float scaleX = dfVar.r.getScaleX() * dfVar.r.getWidth();
                float scaleY = dfVar.r.getScaleY() * dfVar.r.getHeight();
                rectF = an.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = an.M(20.0f);
                rectF = an.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            eo0 eo0Var = dfVar.H0;
            if (eo0Var != null) {
                eo0Var.s(M);
                Matrix matrix = dfVar.G0;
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
                dfVar.F0.c(matrix2);
                dfVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                dfVar.H0.setBounds(rect);
                dfVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(dfVar.V0);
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
        df dfVar = this.w;
        if (dfVar.L) {
            dfVar.q();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        df dfVar = this.w;
        if (dfVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - dfVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - dfVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = dfVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, dfVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            le leVar = dfVar.w;
            if (leVar != null) {
                if (dfVar.y == null) {
                    dfVar.y = new pe(this, (byte) 0);
                    leVar.getViewTreeObserver().addOnScrollChangedListener(dfVar.y);
                }
                dfVar.y.onScrollChanged();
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
        df dfVar = this.w;
        if (dfVar.L) {
            dfVar.q();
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
        df dfVar = this.w;
        try {
            dfVar.s();
            int i2 = dfVar.c1;
            if (i2 >= 0 && (f2 = dfVar.f(i2)) != dfVar.V0) {
                dfVar.V0 = f2;
                Drawable drawable = dfVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(dfVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = dfVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    ord.B1(dfVar.V0, dfVar.r.getBackground());
                }
                eo0 eo0Var = dfVar.H0;
                if (eo0Var != null) {
                    eo0Var.updateColors();
                }
                qe qeVar = dfVar.b1;
                if (qeVar != null) {
                    qeVar.invalidate();
                }
            }
            mh6 mh6Var = dfVar.y0;
            if (mh6Var != null) {
                mh6Var.setProgressColor(dfVar.f(ord.z5));
                dfVar.y0.setBackColor(dfVar.f(ord.A5));
                dfVar.y0.invalidate();
            }
            if (dfVar.w != null && (f = dfVar.f(ord.u5)) != dfVar.e1) {
                dfVar.e1 = f;
                an.z3(dfVar.w, f);
            }
            if (!dfVar.h1) {
                x8b x8bVar = dfVar.f;
                if (x8bVar != null && x8bVar.getCurrentTextColor() == dfVar.f1) {
                    x8b x8bVar2 = dfVar.f;
                    int f3 = dfVar.f(ord.d5);
                    dfVar.f1 = f3;
                    x8bVar2.setTextColor(f3);
                }
                t14 t14Var = dfVar.n;
                if (t14Var != null && t14Var.getCurrentTextColor() == dfVar.g1) {
                    t14 t14Var2 = dfVar.n;
                    if (dfVar.a0) {
                        i = ord.s6;
                    } else {
                        i = ord.d5;
                    }
                    int f4 = dfVar.f(i);
                    dfVar.g1 = f4;
                    t14Var2.setTextColor(f4);
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

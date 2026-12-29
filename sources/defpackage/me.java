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
public final class me extends LinearLayout implements rle {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final ec s;
    public final ze w;

    public me(ze zeVar, Context context) {
        super(context);
        this.w = zeVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new ec(this, (byte) 1);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.d;
        ((View) getParent()).getLocationOnScreen(iArr);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float z = sh4.z(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + iArr[0]);
        float z2 = sh4.z(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + iArr[1]);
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
        ze zeVar = this.w;
        if (zeVar.U0) {
            if (zeVar.j0 == 3 && zeVar.r != null) {
                M = nm.M(18.0f);
                float scaleX = zeVar.r.getScaleX() * zeVar.r.getWidth();
                float scaleY = zeVar.r.getScaleY() * zeVar.r.getHeight();
                rectF = nm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = nm.M(20.0f);
                rectF = nm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            in0 in0Var = zeVar.H0;
            if (in0Var != null) {
                in0Var.s(M);
                Matrix matrix = zeVar.G0;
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
                zeVar.F0.c(matrix2);
                zeVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                zeVar.H0.setBounds(rect);
                zeVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(zeVar.V0);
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
        ze zeVar = this.w;
        if (zeVar.L) {
            zeVar.q();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ze zeVar = this.w;
        if (zeVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - zeVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - zeVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = zeVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, zeVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            he heVar = zeVar.w;
            if (heVar != null) {
                if (zeVar.y == null) {
                    zeVar.y = new le(this, (byte) 0);
                    heVar.getViewTreeObserver().addOnScrollChangedListener(zeVar.y);
                }
                zeVar.y.onScrollChanged();
            }
        }
        a();
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ze zeVar = this.w;
        if (zeVar.L) {
            zeVar.q();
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
        ze zeVar = this.w;
        try {
            zeVar.s();
            int i2 = zeVar.c1;
            if (i2 >= 0 && (f2 = zeVar.f(i2)) != zeVar.V0) {
                zeVar.V0 = f2;
                Drawable drawable = zeVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(zeVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = zeVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    yle.B1(zeVar.V0, zeVar.r.getBackground());
                }
                in0 in0Var = zeVar.H0;
                if (in0Var != null) {
                    in0Var.updateColors();
                }
                me meVar = zeVar.b1;
                if (meVar != null) {
                    meVar.invalidate();
                }
            }
            mb6 mb6Var = zeVar.y0;
            if (mb6Var != null) {
                mb6Var.setProgressColor(zeVar.f(yle.z5));
                zeVar.y0.setBackColor(zeVar.f(yle.A5));
                zeVar.y0.invalidate();
            }
            if (zeVar.w != null && (f = zeVar.f(yle.u5)) != zeVar.e1) {
                zeVar.e1 = f;
                nm.z3(zeVar.w, f);
            }
            if (!zeVar.h1) {
                qza qzaVar = zeVar.f;
                if (qzaVar != null && qzaVar.getCurrentTextColor() == zeVar.f1) {
                    qza qzaVar2 = zeVar.f;
                    int f3 = zeVar.f(yle.d5);
                    zeVar.f1 = f3;
                    qzaVar2.setTextColor(f3);
                }
                sy3 sy3Var = zeVar.n;
                if (sy3Var != null && sy3Var.getCurrentTextColor() == zeVar.g1) {
                    sy3 sy3Var2 = zeVar.n;
                    if (zeVar.a0) {
                        i = yle.s6;
                    } else {
                        i = yle.d5;
                    }
                    int f4 = zeVar.f(i);
                    zeVar.g1 = f4;
                    sy3Var2.setTextColor(f4);
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

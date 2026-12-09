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
public final class pd extends LinearLayout implements fwb {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final nd s;
    public final de w;

    public pd(de deVar, Context context) {
        super(context);
        this.w = deVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new nd(this, (byte) 0);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.d;
        ((View) getParent()).getLocationOnScreen(iArr);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float A = bh4.A(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + iArr[0]);
        float A2 = bh4.A(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + iArr[1]);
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
        de deVar = this.w;
        if (deVar.R0) {
            if (deVar.g0 == 3 && deVar.r != null) {
                M = bm.M(18.0f);
                float scaleX = deVar.r.getScaleX() * deVar.r.getWidth();
                float scaleY = deVar.r.getScaleY() * deVar.r.getHeight();
                rectF = bm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = bm.M(20.0f);
                rectF = bm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            qm0 qm0Var = deVar.E0;
            if (qm0Var != null) {
                qm0Var.s(M);
                Matrix matrix = deVar.D0;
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
                deVar.C0.b.set(matrix2);
                deVar.E0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                deVar.E0.setBounds(rect);
                deVar.E0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(deVar.S0);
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
        if (this.w.R0) {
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
        de deVar = this.w;
        if (deVar.I) {
            deVar.q();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        de deVar = this.w;
        if (deVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - deVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - deVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = deVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, deVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            jd jdVar = deVar.w;
            if (jdVar != null) {
                if (deVar.y == null) {
                    deVar.y = new od(this, (byte) 0);
                    jdVar.getViewTreeObserver().addOnScrollChangedListener(deVar.y);
                }
                deVar.y.onScrollChanged();
            }
        }
        a();
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        de deVar = this.w;
        if (deVar.I) {
            deVar.q();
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
        de deVar = this.w;
        try {
            deVar.s();
            int i2 = deVar.Z0;
            if (i2 >= 0 && (f2 = deVar.f(i2)) != deVar.S0) {
                deVar.S0 = f2;
                Drawable drawable = deVar.z0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(deVar.S0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = deVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    nwb.C1(deVar.S0, deVar.r.getBackground());
                }
                qm0 qm0Var = deVar.E0;
                if (qm0Var != null) {
                    qm0Var.updateColors();
                }
                pd pdVar = deVar.Y0;
                if (pdVar != null) {
                    pdVar.invalidate();
                }
            }
            ha6 ha6Var = deVar.v0;
            if (ha6Var != null) {
                ha6Var.setProgressColor(deVar.f(nwb.F5));
                deVar.v0.setBackColor(deVar.f(nwb.G5));
                deVar.v0.invalidate();
            }
            if (deVar.w != null && (f = deVar.f(nwb.A5)) != deVar.b1) {
                deVar.b1 = f;
                bm.x3(deVar.w, f);
            }
            if (!deVar.e1) {
                dya dyaVar = deVar.f;
                if (dyaVar != null && dyaVar.getCurrentTextColor() == deVar.c1) {
                    dya dyaVar2 = deVar.f;
                    int f3 = deVar.f(nwb.j5);
                    deVar.c1 = f3;
                    dyaVar2.setTextColor(f3);
                }
                hx3 hx3Var = deVar.n;
                if (hx3Var != null && hx3Var.getCurrentTextColor() == deVar.d1) {
                    hx3 hx3Var2 = deVar.n;
                    if (deVar.X) {
                        i = nwb.y6;
                    } else {
                        i = nwb.j5;
                    }
                    int f4 = deVar.f(i);
                    deVar.d1 = f4;
                    hx3Var2.setTextColor(f4);
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

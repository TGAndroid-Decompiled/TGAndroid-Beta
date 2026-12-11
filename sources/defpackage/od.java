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
public final class od extends LinearLayout implements bwb {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final md s;
    public final ce w;

    public od(ce ceVar, Context context) {
        super(context);
        this.w = ceVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new md(this, (byte) 0);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.d;
        ((View) getParent()).getLocationOnScreen(iArr);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float A = ah4.A(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + iArr[0]);
        float A2 = ah4.A(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + iArr[1]);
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
        ce ceVar = this.w;
        if (ceVar.R0) {
            if (ceVar.g0 == 3 && ceVar.r != null) {
                M = am.M(18.0f);
                float scaleX = ceVar.r.getScaleX() * ceVar.r.getWidth();
                float scaleY = ceVar.r.getScaleY() * ceVar.r.getHeight();
                rectF = am.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = am.M(20.0f);
                rectF = am.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            rm0 rm0Var = ceVar.E0;
            if (rm0Var != null) {
                rm0Var.s(M);
                Matrix matrix = ceVar.D0;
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
                ceVar.C0.b.set(matrix2);
                ceVar.E0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                ceVar.E0.setBounds(rect);
                ceVar.E0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(ceVar.S0);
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
        ce ceVar = this.w;
        if (ceVar.I) {
            ceVar.q();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ce ceVar = this.w;
        if (ceVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - ceVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - ceVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = ceVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, ceVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            id idVar = ceVar.w;
            if (idVar != null) {
                if (ceVar.y == null) {
                    ceVar.y = new nd(this, (byte) 0);
                    idVar.getViewTreeObserver().addOnScrollChangedListener(ceVar.y);
                }
                ceVar.y.onScrollChanged();
            }
        }
        a();
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ce ceVar = this.w;
        if (ceVar.I) {
            ceVar.q();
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
        ce ceVar = this.w;
        try {
            ceVar.s();
            int i2 = ceVar.Z0;
            if (i2 >= 0 && (f2 = ceVar.f(i2)) != ceVar.S0) {
                ceVar.S0 = f2;
                Drawable drawable = ceVar.z0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(ceVar.S0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = ceVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    jwb.C1(ceVar.S0, ceVar.r.getBackground());
                }
                rm0 rm0Var = ceVar.E0;
                if (rm0Var != null) {
                    rm0Var.updateColors();
                }
                od odVar = ceVar.Y0;
                if (odVar != null) {
                    odVar.invalidate();
                }
            }
            fa6 fa6Var = ceVar.v0;
            if (fa6Var != null) {
                fa6Var.setProgressColor(ceVar.f(jwb.F5));
                ceVar.v0.setBackColor(ceVar.f(jwb.G5));
                ceVar.v0.invalidate();
            }
            if (ceVar.w != null && (f = ceVar.f(jwb.A5)) != ceVar.b1) {
                ceVar.b1 = f;
                am.x3(ceVar.w, f);
            }
            if (!ceVar.e1) {
                xxa xxaVar = ceVar.f;
                if (xxaVar != null && xxaVar.getCurrentTextColor() == ceVar.c1) {
                    xxa xxaVar2 = ceVar.f;
                    int f3 = ceVar.f(jwb.j5);
                    ceVar.c1 = f3;
                    xxaVar2.setTextColor(f3);
                }
                fx3 fx3Var = ceVar.n;
                if (fx3Var != null && fx3Var.getCurrentTextColor() == ceVar.d1) {
                    fx3 fx3Var2 = ceVar.n;
                    if (ceVar.X) {
                        i = jwb.y6;
                    } else {
                        i = jwb.j5;
                    }
                    int f4 = ceVar.f(i);
                    ceVar.d1 = f4;
                    fx3Var2.setTextColor(f4);
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

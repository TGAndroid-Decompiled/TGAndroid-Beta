package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class kd extends LinearLayout implements otb {
    public boolean a;
    public final tm b;
    public final Paint c;
    public final pd d;

    public kd(pd pdVar, Context context) {
        super(context);
        this.d = pdVar;
        ?? obj = new Object();
        obj.f = (short) 0;
        obj.g = 200L;
        obj.h = j63.f;
        obj.a = this;
        obj.d = 0.0f;
        obj.c = 0.0f;
        obj.e = false;
        this.b = obj;
        this.c = new Paint(1);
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
        pd pdVar = this.d;
        if (pdVar.U0) {
            if (pdVar.g0 == 3 && pdVar.r != null) {
                M = ol.M(18.0f);
                float scaleX = pdVar.r.getScaleX() * pdVar.r.getWidth();
                float scaleY = pdVar.r.getScaleY() * pdVar.r.getHeight();
                rectF = ol.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = ol.M(20.0f);
                rectF = ol.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            if (pdVar.G0 != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            float e = this.b.e(false, f);
            Paint paint = pdVar.G0;
            if (paint != null) {
                paint.setAlpha((int) (e * 255.0f));
                canvas.drawRoundRect(rectF, M, M, pdVar.G0);
            }
            if (pdVar.H0 == null) {
                Paint paint2 = new Paint(1);
                pdVar.H0 = paint2;
                paint2.setColor(lo2.o(-16777216, (int) (pdVar.R0 * 255.0f)));
            }
            canvas.drawRoundRect(rectF, M, M, pdVar.H0);
            int i = pdVar.V0;
            Paint paint3 = this.c;
            paint3.setColor(i);
            paint3.setAlpha((int) ((((pdVar.C0 - 1.0f) * e) + 1.0f) * paint3.getAlpha()));
            canvas.drawRoundRect(rectF, M, M, paint3);
        }
        super.draw(canvas);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pd pdVar = this.d;
        if (pdVar.I) {
            pdVar.p();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        pd pdVar = this.d;
        int[] iArr = pdVar.y0;
        if (pdVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - pdVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - pdVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = pdVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, pdVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            fd fdVar = pdVar.w;
            if (fdVar != null) {
                if (pdVar.y == null) {
                    pdVar.y = new jd(this, (byte) 0);
                    fdVar.getViewTreeObserver().addOnScrollChangedListener(pdVar.y);
                }
                pdVar.y.onScrollChanged();
            }
        }
        getLocationOnScreen(iArr);
        Matrix matrix = pdVar.E0;
        if (matrix != null && pdVar.F0 != null) {
            matrix.reset();
            pdVar.E0.postScale(8.0f, 8.0f);
            pdVar.E0.postTranslate(-iArr[0], -iArr[1]);
            pdVar.F0.setLocalMatrix(pdVar.E0);
        }
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pd pdVar = this.d;
        if (pdVar.I) {
            pdVar.p();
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
        int e;
        int e2;
        pd pdVar = this.d;
        try {
            pdVar.r();
            int i2 = pdVar.c1;
            if (i2 >= 0 && (e2 = pdVar.e(i2)) != pdVar.V0) {
                pdVar.V0 = e2;
                Drawable drawable = pdVar.A0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(pdVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = pdVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    wtb.A1(pdVar.V0, pdVar.r.getBackground());
                }
                kd kdVar = pdVar.b1;
                if (kdVar != null) {
                    kdVar.invalidate();
                }
            }
            k86 k86Var = pdVar.v0;
            if (k86Var != null) {
                k86Var.setProgressColor(pdVar.e(wtb.F5));
                pdVar.v0.setBackColor(pdVar.e(wtb.G5));
                pdVar.v0.invalidate();
            }
            if (pdVar.w != null && (e = pdVar.e(wtb.A5)) != pdVar.e1) {
                pdVar.e1 = e;
                ol.v3(pdVar.w, e);
            }
            if (!pdVar.h1) {
                kva kvaVar = pdVar.f;
                if (kvaVar != null && kvaVar.getCurrentTextColor() == pdVar.f1) {
                    kva kvaVar2 = pdVar.f;
                    int e3 = pdVar.e(wtb.j5);
                    pdVar.f1 = e3;
                    kvaVar2.setTextColor(e3);
                }
                xw3 xw3Var = pdVar.n;
                if (xw3Var != null && xw3Var.getCurrentTextColor() == pdVar.g1) {
                    xw3 xw3Var2 = pdVar.n;
                    if (pdVar.X) {
                        i = wtb.y6;
                    } else {
                        i = wtb.j5;
                    }
                    int e4 = pdVar.e(i);
                    pdVar.g1 = e4;
                    xw3Var2.setTextColor(e4);
                }
            }
        } catch (Exception e5) {
            ue4.g(e5, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

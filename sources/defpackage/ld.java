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
public final class ld extends LinearLayout implements ptb {
    public boolean a;
    public final um b;
    public final Paint c;
    public final qd d;

    public ld(qd qdVar, Context context) {
        super(context);
        this.d = qdVar;
        ?? obj = new Object();
        obj.f = (short) 0;
        obj.g = 200L;
        obj.h = k63.f;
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
        qd qdVar = this.d;
        if (qdVar.U0) {
            if (qdVar.g0 == 3 && qdVar.r != null) {
                M = pl.M(18.0f);
                float scaleX = qdVar.r.getScaleX() * qdVar.r.getWidth();
                float scaleY = qdVar.r.getScaleY() * qdVar.r.getHeight();
                rectF = pl.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = pl.M(20.0f);
                rectF = pl.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            if (qdVar.G0 != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            float e = this.b.e(false, f);
            Paint paint = qdVar.G0;
            if (paint != null) {
                paint.setAlpha((int) (e * 255.0f));
                canvas.drawRoundRect(rectF, M, M, qdVar.G0);
            }
            if (qdVar.H0 == null) {
                Paint paint2 = new Paint(1);
                qdVar.H0 = paint2;
                paint2.setColor(mo2.o(-16777216, (int) (qdVar.R0 * 255.0f)));
            }
            canvas.drawRoundRect(rectF, M, M, qdVar.H0);
            int i = qdVar.V0;
            Paint paint3 = this.c;
            paint3.setColor(i);
            paint3.setAlpha((int) ((((qdVar.C0 - 1.0f) * e) + 1.0f) * paint3.getAlpha()));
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
        qd qdVar = this.d;
        if (qdVar.I) {
            qdVar.p();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qd qdVar = this.d;
        int[] iArr = qdVar.y0;
        if (qdVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - qdVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - qdVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = qdVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, qdVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            gd gdVar = qdVar.w;
            if (gdVar != null) {
                if (qdVar.y == null) {
                    qdVar.y = new kd(this, (byte) 0);
                    gdVar.getViewTreeObserver().addOnScrollChangedListener(qdVar.y);
                }
                qdVar.y.onScrollChanged();
            }
        }
        getLocationOnScreen(iArr);
        Matrix matrix = qdVar.E0;
        if (matrix != null && qdVar.F0 != null) {
            matrix.reset();
            qdVar.E0.postScale(8.0f, 8.0f);
            qdVar.E0.postTranslate(-iArr[0], -iArr[1]);
            qdVar.F0.setLocalMatrix(qdVar.E0);
        }
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qd qdVar = this.d;
        if (qdVar.I) {
            qdVar.p();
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
        qd qdVar = this.d;
        try {
            qdVar.r();
            int i2 = qdVar.c1;
            if (i2 >= 0 && (e2 = qdVar.e(i2)) != qdVar.V0) {
                qdVar.V0 = e2;
                Drawable drawable = qdVar.A0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(qdVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = qdVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    wtb.A1(qdVar.V0, qdVar.r.getBackground());
                }
                ld ldVar = qdVar.b1;
                if (ldVar != null) {
                    ldVar.invalidate();
                }
            }
            m86 m86Var = qdVar.v0;
            if (m86Var != null) {
                m86Var.setProgressColor(qdVar.e(wtb.F5));
                qdVar.v0.setBackColor(qdVar.e(wtb.G5));
                qdVar.v0.invalidate();
            }
            if (qdVar.w != null && (e = qdVar.e(wtb.A5)) != qdVar.e1) {
                qdVar.e1 = e;
                pl.w3(qdVar.w, e);
            }
            if (!qdVar.h1) {
                lva lvaVar = qdVar.f;
                if (lvaVar != null && lvaVar.getCurrentTextColor() == qdVar.f1) {
                    lva lvaVar2 = qdVar.f;
                    int e3 = qdVar.e(wtb.j5);
                    qdVar.f1 = e3;
                    lvaVar2.setTextColor(e3);
                }
                yw3 yw3Var = qdVar.n;
                if (yw3Var != null && yw3Var.getCurrentTextColor() == qdVar.g1) {
                    yw3 yw3Var2 = qdVar.n;
                    if (qdVar.X) {
                        i = wtb.y6;
                    } else {
                        i = wtb.j5;
                    }
                    int e4 = qdVar.e(i);
                    qdVar.g1 = e4;
                    yw3Var2.setTextColor(e4);
                }
            }
        } catch (Exception e5) {
            ve4.g(e5, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class qd extends LinearLayout implements kvb {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final od e;
    public final wd f;

    public qd(wd wdVar, Context context) {
        super(context);
        this.f = wdVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new od(this, (byte) 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        float M;
        RectF rectF;
        wd wdVar = this.f;
        if (wdVar.R0) {
            if (wdVar.g0 == 3 && wdVar.r != null) {
                M = ul.M(18.0f);
                float scaleX = wdVar.r.getScaleX() * wdVar.r.getWidth();
                float scaleY = wdVar.r.getScaleY() * wdVar.r.getHeight();
                rectF = ul.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = ul.M(20.0f);
                rectF = ul.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            lm0 lm0Var = wdVar.E0;
            if (lm0Var != null) {
                lm0Var.s(M);
                lm0 lm0Var2 = wdVar.E0;
                int[] iArr = wdVar.y0;
                lm0Var2.i(iArr[0], iArr[1]);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                wdVar.E0.setBounds(rect);
                wdVar.E0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(wdVar.S0);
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
        if (this.f.R0) {
            getViewTreeObserver().addOnPreDrawListener(this.e);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this.e);
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        wd wdVar = this.f;
        if (wdVar.I) {
            wdVar.s();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wd wdVar = this.f;
        if (wdVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - wdVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - wdVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = wdVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, wdVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            kd kdVar = wdVar.w;
            if (kdVar != null) {
                if (wdVar.y == null) {
                    wdVar.y = new pd(this, (byte) 0);
                    kdVar.getViewTreeObserver().addOnScrollChangedListener(wdVar.y);
                }
                wdVar.y.onScrollChanged();
            }
        }
        getLocationOnScreen(wdVar.y0);
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wd wdVar = this.f;
        if (wdVar.I) {
            wdVar.s();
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
        int h;
        int h2;
        wd wdVar = this.f;
        try {
            wdVar.u();
            int i2 = wdVar.Z0;
            if (i2 >= 0 && (h2 = wdVar.h(i2)) != wdVar.S0) {
                wdVar.S0 = h2;
                Drawable drawable = wdVar.A0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(wdVar.S0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = wdVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    svb.C1(wdVar.S0, wdVar.r.getBackground());
                }
                lm0 lm0Var = wdVar.E0;
                if (lm0Var != null) {
                    lm0Var.updateColors();
                }
                qd qdVar = wdVar.Y0;
                if (qdVar != null) {
                    qdVar.invalidate();
                }
            }
            b96 b96Var = wdVar.v0;
            if (b96Var != null) {
                b96Var.setProgressColor(wdVar.h(svb.F5));
                wdVar.v0.setBackColor(wdVar.h(svb.G5));
                wdVar.v0.invalidate();
            }
            if (wdVar.w != null && (h = wdVar.h(svb.A5)) != wdVar.b1) {
                wdVar.b1 = h;
                ul.w3(wdVar.w, h);
            }
            if (!wdVar.e1) {
                hxa hxaVar = wdVar.f;
                if (hxaVar != null && hxaVar.getCurrentTextColor() == wdVar.c1) {
                    hxa hxaVar2 = wdVar.f;
                    int h3 = wdVar.h(svb.j5);
                    wdVar.c1 = h3;
                    hxaVar2.setTextColor(h3);
                }
                dx3 dx3Var = wdVar.n;
                if (dx3Var != null && dx3Var.getCurrentTextColor() == wdVar.d1) {
                    dx3 dx3Var2 = wdVar.n;
                    if (wdVar.X) {
                        i = svb.y6;
                    } else {
                        i = svb.j5;
                    }
                    int h4 = wdVar.h(i);
                    wdVar.d1 = h4;
                    dx3Var2.setTextColor(h4);
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

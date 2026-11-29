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
public final class de extends LinearLayout implements tqb {
    public boolean a;
    public final mn b;
    public final Paint c;
    public final ie d;

    public de(ie ieVar, Context context) {
        super(context);
        this.d = ieVar;
        ?? obj = new Object();
        obj.f = (short) 0;
        obj.g = 200L;
        obj.h = r53.f;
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
        float L;
        RectF rectF;
        float f;
        ie ieVar = this.d;
        if (ieVar.U0) {
            if (ieVar.g0 == 3 && ieVar.r != null) {
                L = hm.L(18.0f);
                float scaleX = ieVar.r.getScaleX() * ieVar.r.getWidth();
                float scaleY = ieVar.r.getScaleY() * ieVar.r.getHeight();
                rectF = hm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                L = hm.L(20.0f);
                rectF = hm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            if (ieVar.G0 != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            float e = this.b.e(false, f);
            Paint paint = ieVar.G0;
            if (paint != null) {
                paint.setAlpha((int) (e * 255.0f));
                canvas.drawRoundRect(rectF, L, L, ieVar.G0);
            }
            if (ieVar.H0 == null) {
                Paint paint2 = new Paint(1);
                ieVar.H0 = paint2;
                paint2.setColor(co2.p(-16777216, (int) (ieVar.R0 * 255.0f)));
            }
            canvas.drawRoundRect(rectF, L, L, ieVar.H0);
            int i = ieVar.V0;
            Paint paint3 = this.c;
            paint3.setColor(i);
            paint3.setAlpha((int) ((((ieVar.C0 - 1.0f) * e) + 1.0f) * paint3.getAlpha()));
            canvas.drawRoundRect(rectF, L, L, paint3);
        }
        super.draw(canvas);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ie ieVar = this.d;
        if (ieVar.I) {
            ieVar.p();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ie ieVar = this.d;
        int[] iArr = ieVar.y0;
        if (ieVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - ieVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - ieVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = ieVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, ieVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            yd ydVar = ieVar.w;
            if (ydVar != null) {
                if (ieVar.y == null) {
                    ieVar.y = new ce(this, (byte) 0);
                    ydVar.getViewTreeObserver().addOnScrollChangedListener(ieVar.y);
                }
                ieVar.y.onScrollChanged();
            }
        }
        getLocationOnScreen(iArr);
        Matrix matrix = ieVar.E0;
        if (matrix != null && ieVar.F0 != null) {
            matrix.reset();
            ieVar.E0.postScale(8.0f, 8.0f);
            ieVar.E0.postTranslate(-iArr[0], -iArr[1]);
            ieVar.F0.setLocalMatrix(ieVar.E0);
        }
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ie ieVar = this.d;
        if (ieVar.I) {
            ieVar.p();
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
        ie ieVar = this.d;
        try {
            ieVar.r();
            int i2 = ieVar.c1;
            if (i2 >= 0 && (e2 = ieVar.e(i2)) != ieVar.V0) {
                ieVar.V0 = e2;
                Drawable drawable = ieVar.A0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(ieVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = ieVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    brb.A1(ieVar.V0, ieVar.r.getBackground());
                }
                de deVar = ieVar.b1;
                if (deVar != null) {
                    deVar.invalidate();
                }
            }
            l66 l66Var = ieVar.v0;
            if (l66Var != null) {
                l66Var.setProgressColor(ieVar.e(brb.F5));
                ieVar.v0.setBackColor(ieVar.e(brb.G5));
                ieVar.v0.invalidate();
            }
            if (ieVar.w != null && (e = ieVar.e(brb.A5)) != ieVar.e1) {
                ieVar.e1 = e;
                hm.u3(ieVar.w, e);
            }
            if (!ieVar.h1) {
                osa osaVar = ieVar.f;
                if (osaVar != null && osaVar.getCurrentTextColor() == ieVar.f1) {
                    osa osaVar2 = ieVar.f;
                    int e3 = ieVar.e(brb.j5);
                    ieVar.f1 = e3;
                    osaVar2.setTextColor(e3);
                }
                zv3 zv3Var = ieVar.n;
                if (zv3Var != null && zv3Var.getCurrentTextColor() == ieVar.g1) {
                    zv3 zv3Var2 = ieVar.n;
                    if (ieVar.X) {
                        i = brb.y6;
                    } else {
                        i = brb.j5;
                    }
                    int e4 = ieVar.e(i);
                    ieVar.g1 = e4;
                    zv3Var2.setTextColor(e4);
                }
            }
        } catch (Exception e5) {
            fd4.g(e5, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

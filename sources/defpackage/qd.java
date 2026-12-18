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
public final class qd extends LinearLayout implements c6c {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final od s;
    public final ee w;

    public qd(ee eeVar, Context context) {
        super(context);
        this.w = eeVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new od(this, (byte) 0);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.d;
        ((View) getParent()).getLocationOnScreen(iArr);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float z = nk4.z(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + iArr[0]);
        float z2 = nk4.z(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + iArr[1]);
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
        ee eeVar = this.w;
        if (eeVar.U0) {
            if (eeVar.j0 == 3 && eeVar.r != null) {
                M = cm.M(18.0f);
                float scaleX = eeVar.r.getScaleX() * eeVar.r.getWidth();
                float scaleY = eeVar.r.getScaleY() * eeVar.r.getHeight();
                rectF = cm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            } else {
                M = cm.M(20.0f);
                rectF = cm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            }
            hn0 hn0Var = eeVar.H0;
            if (hn0Var != null) {
                hn0Var.s(M);
                Matrix matrix = eeVar.G0;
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
                eeVar.F0.d(matrix2);
                eeVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                eeVar.H0.setBounds(rect);
                eeVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(eeVar.V0);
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
        ee eeVar = this.w;
        if (eeVar.L) {
            eeVar.q();
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ee eeVar = this.w;
        if (eeVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - eeVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - eeVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = eeVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, eeVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            kd kdVar = eeVar.w;
            if (kdVar != null) {
                if (eeVar.y == null) {
                    eeVar.y = new pd(this, (byte) 0);
                    kdVar.getViewTreeObserver().addOnScrollChangedListener(eeVar.y);
                }
                eeVar.y.onScrollChanged();
            }
        }
        a();
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ee eeVar = this.w;
        if (eeVar.L) {
            eeVar.q();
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
        ee eeVar = this.w;
        try {
            eeVar.s();
            int i2 = eeVar.c1;
            if (i2 >= 0 && (f2 = eeVar.f(i2)) != eeVar.V0) {
                eeVar.V0 = f2;
                Drawable drawable = eeVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(eeVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = eeVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    j6c.A1(eeVar.V0, eeVar.r.getBackground());
                }
                hn0 hn0Var = eeVar.H0;
                if (hn0Var != null) {
                    hn0Var.updateColors();
                }
                qd qdVar = eeVar.b1;
                if (qdVar != null) {
                    qdVar.invalidate();
                }
            }
            kg6 kg6Var = eeVar.y0;
            if (kg6Var != null) {
                kg6Var.setProgressColor(eeVar.f(j6c.z5));
                eeVar.y0.setBackColor(eeVar.f(j6c.A5));
                eeVar.y0.invalidate();
            }
            if (eeVar.w != null && (f = eeVar.f(j6c.u5)) != eeVar.e1) {
                eeVar.e1 = f;
                cm.x3(eeVar.w, f);
            }
            if (!eeVar.h1) {
                h7b h7bVar = eeVar.f;
                if (h7bVar != null && h7bVar.getCurrentTextColor() == eeVar.f1) {
                    h7b h7bVar2 = eeVar.f;
                    int f3 = eeVar.f(j6c.d5);
                    eeVar.f1 = f3;
                    h7bVar2.setTextColor(f3);
                }
                r04 r04Var = eeVar.n;
                if (r04Var != null && r04Var.getCurrentTextColor() == eeVar.g1) {
                    r04 r04Var2 = eeVar.n;
                    if (eeVar.a0) {
                        i = j6c.s6;
                    } else {
                        i = j6c.d5;
                    }
                    int f4 = eeVar.f(i);
                    eeVar.g1 = f4;
                    r04Var2.setTextColor(f4);
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

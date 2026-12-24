package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class nc0 extends oya {
    public final mb9 U;
    public final xc0 V;
    public boolean W;
    public boolean a0;
    public float b0;
    public float c0;
    public final xc0 d0;

    public nc0(xc0 xc0Var, Context context) {
        super(context, null);
        this.d0 = xc0Var;
        this.V = xc0Var;
        this.U = new mb9((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        dxa dxaVar;
        dxa dxaVar2;
        x45 x45Var;
        dxa dxaVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        xc0 xc0Var = this.d0;
        if (!xc0Var.T) {
            float f2 = xc0Var.N;
            Paint paint = xc0Var.O;
            if (f2 > 0.0f) {
                paint.setColor(xc0Var.getThemedColor(p0c.U6));
                paint.setAlpha((int) (xc0Var.N * 255.0f));
                float measuredWidth = getMeasuredWidth();
                dxaVar3 = ((e) xc0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, dxaVar3.getMeasuredHeight(), paint);
            }
            if (!xc0Var.h) {
                canvas.save();
                float x = xc0Var.a.getX() + xc0Var.r.getX();
                float y = xc0Var.a.getY() + xc0Var.r.getY();
                int i = xc0Var.d - xc0Var.c;
                float V1 = bm.V1(y, bm.m + ((a.getCurrentActionBarHeight() - xc0Var.c) >> 1), xc0Var.N);
                canvas.translate(x, V1);
                xc0Var.a.draw(canvas);
                oc0 oc0Var = xc0Var.a;
                xc0 xc0Var2 = oc0Var.P;
                oc0Var.G = x;
                oc0Var.H = V1;
                float f3 = oc0Var.s.c;
                if (oc0Var.I != x || oc0Var.J != V1 || oc0Var.K != oc0Var.E || oc0Var.L != oc0Var.y || oc0Var.M != f3 || oc0Var.N != oc0Var.f || oc0Var.O != oc0Var.h) {
                    oc0Var.I = x;
                    oc0Var.J = V1;
                    oc0Var.K = oc0Var.E;
                    oc0Var.L = oc0Var.y;
                    oc0Var.M = f3;
                    oc0Var.N = oc0Var.f;
                    oc0Var.O = oc0Var.h;
                    x45Var = ((e) xc0Var2).glassEngine;
                    x45Var.g();
                }
                xc0Var2.v0();
                RectF rectF = bm.P;
                float f4 = i / 2.0f;
                rectF.set(x, V1 - (xc0Var.F * f4), xc0Var.a.getMeasuredWidth() + x, (f4 * xc0Var.F) + xc0Var.a.getMeasuredHeight() + V1);
                oc0 oc0Var2 = xc0Var.a;
                float f5 = x + oc0Var2.E;
                float f6 = V1 + oc0Var2.F;
                kc1 kc1Var = xc0Var.K;
                float f7 = oc0Var2.y;
                kc1Var.getClass();
                rectF.set((int) (f5 - f7), (int) (f6 - f7), (int) (f5 + f7), (int) (f6 + f7));
                kc1Var.i = false;
                kc1Var.c = 0;
                kc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            if (xc0Var.e.getVisibility() == 0) {
                f = xc0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f8 = 1.0f - f;
            if (f8 > 0.0f && !xc0Var.h) {
                int i2 = (f8 > 1.0f ? 1 : (f8 == 1.0f ? 0 : -1));
                if (i2 < 0) {
                    float measuredWidth2 = getMeasuredWidth();
                    dxaVar2 = ((e) xc0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, dxaVar2.getBottom(), (int) (f8 * 255.0f));
                }
                dxaVar = ((e) xc0Var).simpleActionBar;
                super.drawChild(canvas, dxaVar, getDrawingTime());
                if (i2 < 0) {
                    canvas.restore();
                }
            }
        }
        if (xc0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dxa dxaVar;
        xc0 xc0Var = this.d0;
        dxaVar = ((e) xc0Var).simpleActionBar;
        if (view == dxaVar && !xc0Var.T) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.U.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.d0.N == 0.0f) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        float f;
        dxa dxaVar;
        J();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        xc0 xc0Var = this.d0;
        float f2 = 0.0f;
        if (z != xc0Var.T) {
            xc0Var.T = z;
            bm.F2(xc0Var.a);
            bm.Y2(xc0Var.getParentActivity(), xc0Var.getClassGuid());
            if (xc0Var.T) {
                xc0Var.q0(false, 0.0f);
                xc0Var.a.setExpanded(false);
                addView(xc0Var.a, 0, o6f.c(-1.0f, -1));
            } else {
                xc0Var.r.addView(xc0Var.a, 0, o6f.c(-2.0f, -1));
            }
            bm.Z2(xc0Var.getParentActivity(), xc0Var.getClassGuid());
        }
        if (xc0Var.T) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) xc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) xc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) xc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) xc0Var.y.getLayoutParams()).rightMargin = bm.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) xc0Var.V.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) xc0Var.U.getLayoutParams()).topMargin = bm.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) xc0Var.r.getLayoutParams()).bottomMargin = bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) xc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) xc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) xc0Var.y.getLayoutParams()).rightMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) xc0Var.V.getLayoutParams()).topMargin = bm.M(10.0f);
            ((ViewGroup.MarginLayoutParams) xc0Var.U.getLayoutParams()).topMargin = bm.M(18.0f);
        }
        boolean z3 = xc0Var.L;
        if (this.f >= bm.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        xc0Var.L = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (xc0Var.L) {
                dxaVar = ((e) xc0Var).simpleActionBar;
                i3 = bm.M(8.0f) + dxaVar.getMeasuredHeight() + (-xc0Var.b.getTop());
            } else {
                i3 = 0;
            }
            d1c d1cVar = xc0Var.r;
            d1cVar.setTranslationY((d1cVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) xc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) xc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = xc0Var.L;
            if (!xc0Var.T) {
                float f3 = xc0Var.N;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xc0Var.M = ValueAnimator.ofFloat(f3, f);
                float f4 = ((xc0Var.d - xc0Var.c) - bm.m) * xc0Var.F;
                if (z4) {
                    xc0Var.a.setExpanded(false);
                    f4 = xc0Var.r.getTranslationY();
                } else {
                    f2 = xc0Var.r.getTranslationY();
                }
                if (xc0Var.G && !z4) {
                    xc0Var.a.setExpanded(true);
                } else {
                    xc0Var.G = false;
                }
                xc0Var.M.addUpdateListener(new rc0(xc0Var, f4, f2, z4));
                xc0Var.M.addListener(new lc0(xc0Var, (byte) 1));
                xc0Var.M.setDuration(250L);
                xc0Var.M.setInterpolator(kb.w);
                xc0Var.M.start();
            }
        }
        super.onMeasure(i, i2);
        xc0Var.c = xc0Var.a.getMeasuredHeight();
        xc0Var.d = xc0Var.a.getMeasuredWidth();
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        xc0 xc0Var = this.V;
        if (xc0Var.N <= 0.0f && !xc0Var.T && i2 > 0 && xc0Var.F > 0.0f) {
            xc0Var.k0();
            xc0Var.q0(true, Utilities.i(xc0Var.F - (i2 / xc0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        xc0 xc0Var = this.V;
        if (xc0Var.N <= 0.0f && !xc0Var.T && i4 != 0) {
            xc0Var.k0();
            xc0Var.q0(true, Utilities.i(xc0Var.F - (i4 / xc0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.U.b = i;
        this.V.k0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        xc0 xc0Var = this.V;
        if (xc0Var.N <= 0.0f && !xc0Var.T) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.U.b = 0;
        xc0 xc0Var = this.V;
        if (xc0Var.F > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        xc0Var.n0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        xc0 xc0Var = this.d0;
        if (!xc0Var.K.b(motionEvent)) {
            if (!xc0Var.T) {
                if (motionEvent.getAction() == 0) {
                    qc0 qc0Var = xc0Var.b;
                    Rect rect = bm.Q;
                    qc0Var.getHitRect(rect);
                    rect.offset(0, (int) xc0Var.r.getY());
                    if (xc0Var.N == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.W = true;
                        motionEvent.getX();
                        this.c0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.W) || this.a0)) {
                    float f = this.c0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > bm.e) {
                            this.W = false;
                            this.a0 = true;
                            this.b0 = xc0Var.F;
                            motionEvent.getX();
                            this.c0 = motionEvent.getY();
                        }
                    } else {
                        xc0Var.q0(true, Utilities.i(((-(f - motionEvent.getY())) / xc0Var.d) + this.b0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.a0) {
                        if (xc0Var.F > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        xc0Var.n0(z, false, false);
                    }
                    this.W = false;
                    this.a0 = false;
                }
            }
            if (!this.a0 && !super.onTouchEvent(motionEvent) && !this.W) {
                return false;
            }
        }
        return true;
    }
}

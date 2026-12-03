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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bc0 extends osa {
    public final v59 q0;
    public final lc0 r0;
    public boolean s0;
    public boolean t0;
    public float u0;
    public float v0;
    public final lc0 w0;

    public bc0(lc0 lc0Var, Context context) {
        super(context, null);
        this.w0 = lc0Var;
        this.r0 = lc0Var;
        this.q0 = new v59((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        lc0 lc0Var = this.w0;
        if (!lc0Var.V) {
            if (!lc0Var.h) {
                canvas.save();
                float x = lc0Var.a.getX() + lc0Var.r.getX();
                float y = lc0Var.a.getY() + lc0Var.r.getY();
                int i = lc0Var.d - lc0Var.c;
                float S1 = ol.S1(y, ol.m + ((a.getCurrentActionBarHeight() - lc0Var.c) >> 1), lc0Var.O);
                canvas.translate(x, S1);
                lc0Var.a.draw(canvas);
                RectF rectF = ol.P;
                float f2 = i / 2.0f;
                rectF.set(x, S1 - (lc0Var.F * f2), lc0Var.a.getMeasuredWidth() + x, (f2 * lc0Var.F) + lc0Var.a.getMeasuredHeight() + S1);
                cc0 cc0Var = lc0Var.a;
                float f3 = x + cc0Var.E;
                float f4 = S1 + cc0Var.F;
                zb1 zb1Var = lc0Var.L;
                float f5 = cc0Var.y;
                zb1Var.getClass();
                rectF.set((int) (f3 - f5), (int) (f4 - f5), (int) (f3 + f5), (int) (f4 + f5));
                zb1Var.i = false;
                zb1Var.c = 0;
                zb1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float f6 = lc0Var.a.s.c;
            if (lc0Var.e.getVisibility() == 0) {
                f = lc0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f7 = (1.0f - f) * f6;
            int i2 = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
            a aVar = lc0Var.I;
            if (i2 != 0) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(lc0Var.I.getX(), lc0Var.I.getY());
                if (f7 != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, lc0Var.I.getMeasuredWidth(), lc0Var.I.getMeasuredHeight(), (int) (f7 * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                lc0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (lc0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        lc0 lc0Var = this.w0;
        Paint paint = lc0Var.P;
        if (view != lc0Var.I) {
            aVar = ((e) lc0Var).actionBar;
            if (view == aVar && lc0Var.O > 0.0f) {
                paint.setColor(wtb.w0(null, wtb.d6, false));
                paint.setAlpha((int) (lc0Var.O * 255.0f));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
                ((ActionBarLayout) lc0Var.getParentLayout()).n(canvas2, (int) (lc0Var.O * 255.0f), view.getMeasuredHeight());
            } else {
                canvas2 = canvas;
            }
            return super.drawChild(canvas2, view, j);
        }
        return true;
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.q0.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.w0.O == 0.0f) {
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
        a aVar;
        R();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        lc0 lc0Var = this.w0;
        float f2 = 0.0f;
        if (z != lc0Var.V) {
            lc0Var.V = z;
            ol.C2(lc0Var.a);
            ol.V2(lc0Var.getParentActivity(), lc0Var.getClassGuid());
            if (lc0Var.V) {
                lc0Var.n0(false, 0.0f);
                lc0Var.a.setExpanded(false);
                addView(lc0Var.a, 0, sye.c(-1.0f, -1));
            } else {
                lc0Var.r.addView(lc0Var.a, 0, sye.c(-2.0f, -1));
            }
            ol.W2(lc0Var.getParentActivity(), lc0Var.getClassGuid());
        }
        if (lc0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) lc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) lc0Var.y.getLayoutParams()).rightMargin = ol.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) lc0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) lc0Var.W.getLayoutParams()).topMargin = ol.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).bottomMargin = ol.M(64.0f);
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) lc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) lc0Var.y.getLayoutParams()).rightMargin = ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) lc0Var.X.getLayoutParams()).topMargin = ol.M(10.0f);
            ((ViewGroup.MarginLayoutParams) lc0Var.W.getLayoutParams()).topMargin = ol.M(18.0f);
        }
        boolean z3 = lc0Var.M;
        if (this.f >= ol.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        lc0Var.M = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (lc0Var.M) {
                aVar = ((e) lc0Var).actionBar;
                i3 = ol.M(8.0f) + aVar.getMeasuredHeight() + (-lc0Var.b.getTop());
            } else {
                i3 = 0;
            }
            kub kubVar = lc0Var.r;
            kubVar.setTranslationY((kubVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = lc0Var.M;
            if (!lc0Var.V) {
                float f3 = lc0Var.O;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                lc0Var.N = ValueAnimator.ofFloat(f3, f);
                float f4 = ((lc0Var.d - lc0Var.c) - ol.m) * lc0Var.F;
                if (z4) {
                    lc0Var.a.setExpanded(false);
                    f4 = lc0Var.r.getTranslationY();
                } else {
                    f2 = lc0Var.r.getTranslationY();
                }
                if (lc0Var.G && !z4) {
                    lc0Var.a.setExpanded(true);
                } else {
                    lc0Var.G = false;
                }
                lc0Var.N.addUpdateListener(new fc0(lc0Var, f4, f2, z4));
                lc0Var.N.addListener(new yb0(lc0Var, (byte) 1));
                lc0Var.N.setDuration(250L);
                lc0Var.N.setInterpolator(hb.w);
                lc0Var.N.start();
            }
        }
        super.onMeasure(i, i2);
        lc0Var.c = lc0Var.a.getMeasuredHeight();
        lc0Var.d = lc0Var.a.getMeasuredWidth();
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
        lc0 lc0Var = this.r0;
        if (lc0Var.O <= 0.0f && !lc0Var.V && i2 > 0 && lc0Var.F > 0.0f) {
            lc0Var.h0();
            lc0Var.n0(true, Utilities.i(lc0Var.F - (i2 / lc0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        lc0 lc0Var = this.r0;
        if (lc0Var.O <= 0.0f && !lc0Var.V && i4 != 0) {
            lc0Var.h0();
            lc0Var.n0(true, Utilities.i(lc0Var.F - (i4 / lc0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.q0.b = i;
        this.r0.h0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        lc0 lc0Var = this.r0;
        if (lc0Var.O <= 0.0f && !lc0Var.V) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.q0.b = 0;
        lc0 lc0Var = this.r0;
        if (lc0Var.F > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        lc0Var.l0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        lc0 lc0Var = this.w0;
        if (!lc0Var.L.b(motionEvent)) {
            if (!lc0Var.V) {
                if (motionEvent.getAction() == 0) {
                    ec0 ec0Var = lc0Var.b;
                    Rect rect = ol.Q;
                    ec0Var.getHitRect(rect);
                    rect.offset(0, (int) lc0Var.r.getY());
                    if (lc0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.s0 = true;
                        motionEvent.getX();
                        this.v0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.s0) || this.t0)) {
                    float f = this.v0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > ol.e) {
                            this.s0 = false;
                            this.t0 = true;
                            this.u0 = lc0Var.F;
                            motionEvent.getX();
                            this.v0 = motionEvent.getY();
                        }
                    } else {
                        lc0Var.n0(true, Utilities.i(((-(f - motionEvent.getY())) / lc0Var.d) + this.u0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.t0) {
                        if (lc0Var.F > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lc0Var.l0(z, false, false);
                    }
                    this.s0 = false;
                    this.t0 = false;
                }
            }
            if (!this.t0 && !super.onTouchEvent(motionEvent) && !this.s0) {
                return false;
            }
        }
        return true;
    }
}

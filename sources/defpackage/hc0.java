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
public final class hc0 extends kua {
    public final n79 T;
    public final rc0 U;
    public boolean V;
    public boolean W;
    public float a0;
    public float b0;
    public final rc0 c0;

    public hc0(rc0 rc0Var, Context context) {
        super(context, null);
        this.c0 = rc0Var;
        this.U = rc0Var;
        this.T = new n79((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        rc0 rc0Var = this.c0;
        if (!rc0Var.V) {
            if (!rc0Var.h) {
                canvas.save();
                float x = rc0Var.a.getX() + rc0Var.r.getX();
                float y = rc0Var.a.getY() + rc0Var.r.getY();
                int i = rc0Var.d - rc0Var.c;
                float T1 = ul.T1(y, ul.m + ((a.getCurrentActionBarHeight() - rc0Var.c) >> 1), rc0Var.O);
                canvas.translate(x, T1);
                rc0Var.a.draw(canvas);
                RectF rectF = ul.P;
                float f2 = i / 2.0f;
                rectF.set(x, T1 - (rc0Var.F * f2), rc0Var.a.getMeasuredWidth() + x, (f2 * rc0Var.F) + rc0Var.a.getMeasuredHeight() + T1);
                ic0 ic0Var = rc0Var.a;
                float f3 = x + ic0Var.E;
                float f4 = T1 + ic0Var.F;
                fc1 fc1Var = rc0Var.L;
                float f5 = ic0Var.y;
                fc1Var.getClass();
                rectF.set((int) (f3 - f5), (int) (f4 - f5), (int) (f3 + f5), (int) (f4 + f5));
                fc1Var.i = false;
                fc1Var.c = 0;
                fc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float f6 = rc0Var.a.s.c;
            if (rc0Var.e.getVisibility() == 0) {
                f = rc0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f7 = (1.0f - f) * f6;
            int i2 = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
            a aVar = rc0Var.I;
            if (i2 != 0) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(rc0Var.I.getX(), rc0Var.I.getY());
                if (f7 != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rc0Var.I.getMeasuredWidth(), rc0Var.I.getMeasuredHeight(), (int) (f7 * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                rc0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (rc0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        rc0 rc0Var = this.c0;
        Paint paint = rc0Var.P;
        if (view != rc0Var.I) {
            aVar = ((e) rc0Var).actionBar;
            if (view == aVar && rc0Var.O > 0.0f) {
                paint.setColor(svb.x0(null, svb.d6, false));
                paint.setAlpha((int) (rc0Var.O * 255.0f));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
                ((ActionBarLayout) rc0Var.getParentLayout()).n(canvas2, (int) (rc0Var.O * 255.0f), view.getMeasuredHeight());
            } else {
                canvas2 = canvas;
            }
            return super.drawChild(canvas2, view, j);
        }
        return true;
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.T.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.c0.O == 0.0f) {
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
        J();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        rc0 rc0Var = this.c0;
        float f2 = 0.0f;
        if (z != rc0Var.V) {
            rc0Var.V = z;
            ul.D2(rc0Var.a);
            ul.W2(rc0Var.getParentActivity(), rc0Var.getClassGuid());
            if (rc0Var.V) {
                rc0Var.n0(false, 0.0f);
                rc0Var.a.setExpanded(false);
                addView(rc0Var.a, 0, n0f.c(-1.0f, -1));
            } else {
                rc0Var.r.addView(rc0Var.a, 0, n0f.c(-2.0f, -1));
            }
            ul.X2(rc0Var.getParentActivity(), rc0Var.getClassGuid());
        }
        if (rc0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) rc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) rc0Var.y.getLayoutParams()).rightMargin = ul.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) rc0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) rc0Var.W.getLayoutParams()).topMargin = ul.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).bottomMargin = ul.M(64.0f);
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) rc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) rc0Var.y.getLayoutParams()).rightMargin = ul.M(16.0f);
            ((ViewGroup.MarginLayoutParams) rc0Var.X.getLayoutParams()).topMargin = ul.M(10.0f);
            ((ViewGroup.MarginLayoutParams) rc0Var.W.getLayoutParams()).topMargin = ul.M(18.0f);
        }
        boolean z3 = rc0Var.M;
        if (this.f >= ul.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        rc0Var.M = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (rc0Var.M) {
                aVar = ((e) rc0Var).actionBar;
                i3 = ul.M(8.0f) + aVar.getMeasuredHeight() + (-rc0Var.b.getTop());
            } else {
                i3 = 0;
            }
            gwb gwbVar = rc0Var.r;
            gwbVar.setTranslationY((gwbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = rc0Var.M;
            if (!rc0Var.V) {
                float f3 = rc0Var.O;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                rc0Var.N = ValueAnimator.ofFloat(f3, f);
                float f4 = ((rc0Var.d - rc0Var.c) - ul.m) * rc0Var.F;
                if (z4) {
                    rc0Var.a.setExpanded(false);
                    f4 = rc0Var.r.getTranslationY();
                } else {
                    f2 = rc0Var.r.getTranslationY();
                }
                if (rc0Var.G && !z4) {
                    rc0Var.a.setExpanded(true);
                } else {
                    rc0Var.G = false;
                }
                rc0Var.N.addUpdateListener(new lc0(rc0Var, f4, f2, z4));
                rc0Var.N.addListener(new ec0(rc0Var, (byte) 1));
                rc0Var.N.setDuration(250L);
                rc0Var.N.setInterpolator(jb.w);
                rc0Var.N.start();
            }
        }
        super.onMeasure(i, i2);
        rc0Var.c = rc0Var.a.getMeasuredHeight();
        rc0Var.d = rc0Var.a.getMeasuredWidth();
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
        rc0 rc0Var = this.U;
        if (rc0Var.O <= 0.0f && !rc0Var.V && i2 > 0 && rc0Var.F > 0.0f) {
            rc0Var.h0();
            rc0Var.n0(true, Utilities.i(rc0Var.F - (i2 / rc0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        rc0 rc0Var = this.U;
        if (rc0Var.O <= 0.0f && !rc0Var.V && i4 != 0) {
            rc0Var.h0();
            rc0Var.n0(true, Utilities.i(rc0Var.F - (i4 / rc0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.T.b = i;
        this.U.h0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        rc0 rc0Var = this.U;
        if (rc0Var.O <= 0.0f && !rc0Var.V) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.T.b = 0;
        rc0 rc0Var = this.U;
        if (rc0Var.F > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        rc0Var.l0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        rc0 rc0Var = this.c0;
        if (!rc0Var.L.b(motionEvent)) {
            if (!rc0Var.V) {
                if (motionEvent.getAction() == 0) {
                    kc0 kc0Var = rc0Var.b;
                    Rect rect = ul.Q;
                    kc0Var.getHitRect(rect);
                    rect.offset(0, (int) rc0Var.r.getY());
                    if (rc0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.V = true;
                        motionEvent.getX();
                        this.b0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.V) || this.W)) {
                    float f = this.b0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > ul.e) {
                            this.V = false;
                            this.W = true;
                            this.a0 = rc0Var.F;
                            motionEvent.getX();
                            this.b0 = motionEvent.getY();
                        }
                    } else {
                        rc0Var.n0(true, Utilities.i(((-(f - motionEvent.getY())) / rc0Var.d) + this.a0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.W) {
                        if (rc0Var.F > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        rc0Var.l0(z, false, false);
                    }
                    this.V = false;
                    this.W = false;
                }
            }
            if (!this.W && !super.onTouchEvent(motionEvent) && !this.V) {
                return false;
            }
        }
        return true;
    }
}

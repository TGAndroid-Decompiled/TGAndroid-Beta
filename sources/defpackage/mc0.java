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
public final class mc0 extends hva {
    public final t89 T;
    public final wc0 U;
    public boolean V;
    public boolean W;
    public float a0;
    public float b0;
    public final wc0 c0;

    public mc0(wc0 wc0Var, Context context) {
        super(context, null);
        this.c0 = wc0Var;
        this.U = wc0Var;
        this.T = new t89((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        wc0 wc0Var = this.c0;
        if (!wc0Var.V) {
            if (!wc0Var.h) {
                canvas.save();
                float x = wc0Var.a.getX() + wc0Var.r.getX();
                float y = wc0Var.a.getY() + wc0Var.r.getY();
                int i = wc0Var.d - wc0Var.c;
                float U1 = bm.U1(y, bm.m + ((a.getCurrentActionBarHeight() - wc0Var.c) >> 1), wc0Var.O);
                canvas.translate(x, U1);
                wc0Var.a.draw(canvas);
                RectF rectF = bm.P;
                float f2 = i / 2.0f;
                rectF.set(x, U1 - (wc0Var.F * f2), wc0Var.a.getMeasuredWidth() + x, (f2 * wc0Var.F) + wc0Var.a.getMeasuredHeight() + U1);
                nc0 nc0Var = wc0Var.a;
                float f3 = x + nc0Var.E;
                float f4 = U1 + nc0Var.F;
                kc1 kc1Var = wc0Var.L;
                float f5 = nc0Var.y;
                kc1Var.getClass();
                rectF.set((int) (f3 - f5), (int) (f4 - f5), (int) (f3 + f5), (int) (f4 + f5));
                kc1Var.i = false;
                kc1Var.c = 0;
                kc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float f6 = wc0Var.a.s.c;
            if (wc0Var.e.getVisibility() == 0) {
                f = wc0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f7 = (1.0f - f) * f6;
            int i2 = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
            a aVar = wc0Var.I;
            if (i2 != 0) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(wc0Var.I.getX(), wc0Var.I.getY());
                if (f7 != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, wc0Var.I.getMeasuredWidth(), wc0Var.I.getMeasuredHeight(), (int) (f7 * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                wc0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (wc0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        wc0 wc0Var = this.c0;
        Paint paint = wc0Var.P;
        if (view != wc0Var.I) {
            aVar = ((e) wc0Var).actionBar;
            if (view == aVar && wc0Var.O > 0.0f) {
                paint.setColor(nwb.x0(null, nwb.d6, false));
                paint.setAlpha((int) (wc0Var.O * 255.0f));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
                ((ActionBarLayout) wc0Var.getParentLayout()).n(canvas2, (int) (wc0Var.O * 255.0f), view.getMeasuredHeight());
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
        wc0 wc0Var = this.c0;
        float f2 = 0.0f;
        if (z != wc0Var.V) {
            wc0Var.V = z;
            bm.E2(wc0Var.a);
            bm.X2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
            if (wc0Var.V) {
                wc0Var.n0(false, 0.0f);
                wc0Var.a.setExpanded(false);
                addView(wc0Var.a, 0, k1f.c(-1.0f, -1));
            } else {
                wc0Var.r.addView(wc0Var.a, 0, k1f.c(-2.0f, -1));
            }
            bm.Y2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
        }
        if (wc0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) wc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) wc0Var.y.getLayoutParams()).rightMargin = bm.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) wc0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.W.getLayoutParams()).topMargin = bm.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).bottomMargin = bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.y.getLayoutParams()).rightMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.X.getLayoutParams()).topMargin = bm.M(10.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.W.getLayoutParams()).topMargin = bm.M(18.0f);
        }
        boolean z3 = wc0Var.M;
        if (this.f >= bm.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        wc0Var.M = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (wc0Var.M) {
                aVar = ((e) wc0Var).actionBar;
                i3 = bm.M(8.0f) + aVar.getMeasuredHeight() + (-wc0Var.b.getTop());
            } else {
                i3 = 0;
            }
            bxb bxbVar = wc0Var.r;
            bxbVar.setTranslationY((bxbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = wc0Var.M;
            if (!wc0Var.V) {
                float f3 = wc0Var.O;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                wc0Var.N = ValueAnimator.ofFloat(f3, f);
                float f4 = ((wc0Var.d - wc0Var.c) - bm.m) * wc0Var.F;
                if (z4) {
                    wc0Var.a.setExpanded(false);
                    f4 = wc0Var.r.getTranslationY();
                } else {
                    f2 = wc0Var.r.getTranslationY();
                }
                if (wc0Var.G && !z4) {
                    wc0Var.a.setExpanded(true);
                } else {
                    wc0Var.G = false;
                }
                wc0Var.N.addUpdateListener(new qc0(wc0Var, f4, f2, z4));
                wc0Var.N.addListener(new jc0(wc0Var, (byte) 1));
                wc0Var.N.setDuration(250L);
                wc0Var.N.setInterpolator(kb.w);
                wc0Var.N.start();
            }
        }
        super.onMeasure(i, i2);
        wc0Var.c = wc0Var.a.getMeasuredHeight();
        wc0Var.d = wc0Var.a.getMeasuredWidth();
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
        wc0 wc0Var = this.U;
        if (wc0Var.O <= 0.0f && !wc0Var.V && i2 > 0 && wc0Var.F > 0.0f) {
            wc0Var.h0();
            wc0Var.n0(true, Utilities.i(wc0Var.F - (i2 / wc0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        wc0 wc0Var = this.U;
        if (wc0Var.O <= 0.0f && !wc0Var.V && i4 != 0) {
            wc0Var.h0();
            wc0Var.n0(true, Utilities.i(wc0Var.F - (i4 / wc0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.T.b = i;
        this.U.h0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        wc0 wc0Var = this.U;
        if (wc0Var.O <= 0.0f && !wc0Var.V) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.T.b = 0;
        wc0 wc0Var = this.U;
        if (wc0Var.F > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        wc0Var.l0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        wc0 wc0Var = this.c0;
        if (!wc0Var.L.b(motionEvent)) {
            if (!wc0Var.V) {
                if (motionEvent.getAction() == 0) {
                    pc0 pc0Var = wc0Var.b;
                    Rect rect = bm.Q;
                    pc0Var.getHitRect(rect);
                    rect.offset(0, (int) wc0Var.r.getY());
                    if (wc0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.V = true;
                        motionEvent.getX();
                        this.b0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.V) || this.W)) {
                    float f = this.b0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > bm.e) {
                            this.V = false;
                            this.W = true;
                            this.a0 = wc0Var.F;
                            motionEvent.getX();
                            this.b0 = motionEvent.getY();
                        }
                    } else {
                        wc0Var.n0(true, Utilities.i(((-(f - motionEvent.getY())) / wc0Var.d) + this.a0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.W) {
                        if (wc0Var.F > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wc0Var.l0(z, false, false);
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

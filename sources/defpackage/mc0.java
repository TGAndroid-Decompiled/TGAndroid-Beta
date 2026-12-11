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
public final class mc0 extends bva {
    public final k89 T;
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
        this.T = new k89((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        qta qtaVar;
        qta qtaVar2;
        y35 y35Var;
        qta qtaVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        wc0 wc0Var = this.c0;
        if (!wc0Var.T) {
            float f2 = wc0Var.N;
            Paint paint = wc0Var.O;
            if (f2 > 0.0f) {
                paint.setColor(wc0Var.getThemedColor(jwb.a7));
                paint.setAlpha((int) (wc0Var.N * 255.0f));
                float measuredWidth = getMeasuredWidth();
                qtaVar3 = ((e) wc0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, qtaVar3.getMeasuredHeight(), paint);
            }
            if (!wc0Var.h) {
                canvas.save();
                float x = wc0Var.a.getX() + wc0Var.r.getX();
                float y = wc0Var.a.getY() + wc0Var.r.getY();
                int i = wc0Var.d - wc0Var.c;
                float U1 = am.U1(y, am.m + ((a.getCurrentActionBarHeight() - wc0Var.c) >> 1), wc0Var.N);
                canvas.translate(x, U1);
                wc0Var.a.draw(canvas);
                nc0 nc0Var = wc0Var.a;
                wc0 wc0Var2 = nc0Var.P;
                nc0Var.G = x;
                nc0Var.H = U1;
                float f3 = nc0Var.s.c;
                if (nc0Var.I != x || nc0Var.J != U1 || nc0Var.K != nc0Var.E || nc0Var.L != nc0Var.y || nc0Var.M != f3 || nc0Var.N != nc0Var.f || nc0Var.O != nc0Var.h) {
                    nc0Var.I = x;
                    nc0Var.J = U1;
                    nc0Var.K = nc0Var.E;
                    nc0Var.L = nc0Var.y;
                    nc0Var.M = f3;
                    nc0Var.N = nc0Var.f;
                    nc0Var.O = nc0Var.h;
                    y35Var = ((e) wc0Var2).glassEngine;
                    y35Var.g();
                }
                wc0Var2.v0();
                RectF rectF = am.P;
                float f4 = i / 2.0f;
                rectF.set(x, U1 - (wc0Var.F * f4), wc0Var.a.getMeasuredWidth() + x, (f4 * wc0Var.F) + wc0Var.a.getMeasuredHeight() + U1);
                nc0 nc0Var2 = wc0Var.a;
                float f5 = x + nc0Var2.E;
                float f6 = U1 + nc0Var2.F;
                kc1 kc1Var = wc0Var.K;
                float f7 = nc0Var2.y;
                kc1Var.getClass();
                rectF.set((int) (f5 - f7), (int) (f6 - f7), (int) (f5 + f7), (int) (f6 + f7));
                kc1Var.i = false;
                kc1Var.c = 0;
                kc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            if (wc0Var.e.getVisibility() == 0) {
                f = wc0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f8 = 1.0f - f;
            if (f8 > 0.0f && !wc0Var.h) {
                int i2 = (f8 > 1.0f ? 1 : (f8 == 1.0f ? 0 : -1));
                if (i2 < 0) {
                    float measuredWidth2 = getMeasuredWidth();
                    qtaVar2 = ((e) wc0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, qtaVar2.getBottom(), (int) (f8 * 255.0f));
                }
                qtaVar = ((e) wc0Var).simpleActionBar;
                super.drawChild(canvas, qtaVar, getDrawingTime());
                if (i2 < 0) {
                    canvas.restore();
                }
            }
        }
        if (wc0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qta qtaVar;
        wc0 wc0Var = this.c0;
        qtaVar = ((e) wc0Var).simpleActionBar;
        if (view == qtaVar && !wc0Var.T) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.T.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.c0.N == 0.0f) {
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
        qta qtaVar;
        J();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        wc0 wc0Var = this.c0;
        float f2 = 0.0f;
        if (z != wc0Var.T) {
            wc0Var.T = z;
            am.E2(wc0Var.a);
            am.X2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
            if (wc0Var.T) {
                wc0Var.q0(false, 0.0f);
                wc0Var.a.setExpanded(false);
                addView(wc0Var.a, 0, b1f.c(-1.0f, -1));
            } else {
                wc0Var.r.addView(wc0Var.a, 0, b1f.c(-2.0f, -1));
            }
            am.Y2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
        }
        if (wc0Var.T) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) wc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) wc0Var.y.getLayoutParams()).rightMargin = am.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) wc0Var.V.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.U.getLayoutParams()).topMargin = am.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).bottomMargin = am.M(64.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.y.getLayoutParams()).rightMargin = am.M(16.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.V.getLayoutParams()).topMargin = am.M(10.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.U.getLayoutParams()).topMargin = am.M(18.0f);
        }
        boolean z3 = wc0Var.L;
        if (this.f >= am.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        wc0Var.L = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (wc0Var.L) {
                qtaVar = ((e) wc0Var).simpleActionBar;
                i3 = am.M(8.0f) + qtaVar.getMeasuredHeight() + (-wc0Var.b.getTop());
            } else {
                i3 = 0;
            }
            xwb xwbVar = wc0Var.r;
            xwbVar.setTranslationY((xwbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = wc0Var.L;
            if (!wc0Var.T) {
                float f3 = wc0Var.N;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                wc0Var.M = ValueAnimator.ofFloat(f3, f);
                float f4 = ((wc0Var.d - wc0Var.c) - am.m) * wc0Var.F;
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
                wc0Var.M.addUpdateListener(new qc0(wc0Var, f4, f2, z4));
                wc0Var.M.addListener(new kc0(wc0Var, (byte) 1));
                wc0Var.M.setDuration(250L);
                wc0Var.M.setInterpolator(jb.w);
                wc0Var.M.start();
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
        if (wc0Var.N <= 0.0f && !wc0Var.T && i2 > 0 && wc0Var.F > 0.0f) {
            wc0Var.l0();
            wc0Var.q0(true, Utilities.i(wc0Var.F - (i2 / wc0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        wc0 wc0Var = this.U;
        if (wc0Var.N <= 0.0f && !wc0Var.T && i4 != 0) {
            wc0Var.l0();
            wc0Var.q0(true, Utilities.i(wc0Var.F - (i4 / wc0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.T.b = i;
        this.U.l0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        wc0 wc0Var = this.U;
        if (wc0Var.N <= 0.0f && !wc0Var.T) {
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
        wc0Var.o0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        wc0 wc0Var = this.c0;
        if (!wc0Var.K.b(motionEvent)) {
            if (!wc0Var.T) {
                if (motionEvent.getAction() == 0) {
                    pc0 pc0Var = wc0Var.b;
                    Rect rect = am.Q;
                    pc0Var.getHitRect(rect);
                    rect.offset(0, (int) wc0Var.r.getY());
                    if (wc0Var.N == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.V = true;
                        motionEvent.getX();
                        this.b0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.V) || this.W)) {
                    float f = this.b0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > am.e) {
                            this.V = false;
                            this.W = true;
                            this.a0 = wc0Var.F;
                            motionEvent.getX();
                            this.b0 = motionEvent.getY();
                        }
                    } else {
                        wc0Var.q0(true, Utilities.i(((-(f - motionEvent.getY())) / wc0Var.d) + this.a0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.W) {
                        if (wc0Var.F > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wc0Var.o0(z, false, false);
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

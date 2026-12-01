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
public final class ob0 extends vra {
    public final c59 m0;
    public final yb0 n0;
    public boolean o0;
    public boolean p0;
    public float q0;
    public float r0;
    public final yb0 s0;

    public ob0(yb0 yb0Var, Context context) {
        super(context, null);
        this.s0 = yb0Var;
        this.n0 = yb0Var;
        this.m0 = new c59((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        yb0 yb0Var = this.s0;
        if (!yb0Var.V) {
            if (!yb0Var.h) {
                canvas.save();
                float x = yb0Var.a.getX() + yb0Var.r.getX();
                float y = yb0Var.a.getY() + yb0Var.r.getY();
                int i = yb0Var.d - yb0Var.c;
                float S1 = gl.S1(y, gl.m + ((a.getCurrentActionBarHeight() - yb0Var.c) >> 1), yb0Var.O);
                canvas.translate(x, S1);
                yb0Var.a.draw(canvas);
                RectF rectF = gl.P;
                float f2 = i / 2.0f;
                rectF.set(x, S1 - (yb0Var.F * f2), yb0Var.a.getMeasuredWidth() + x, (f2 * yb0Var.F) + yb0Var.a.getMeasuredHeight() + S1);
                pb0 pb0Var = yb0Var.a;
                float f3 = x + pb0Var.E;
                float f4 = S1 + pb0Var.F;
                nb1 nb1Var = yb0Var.L;
                float f5 = pb0Var.y;
                nb1Var.getClass();
                rectF.set((int) (f3 - f5), (int) (f4 - f5), (int) (f3 + f5), (int) (f4 + f5));
                nb1Var.i = false;
                nb1Var.c = 0;
                nb1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float f6 = yb0Var.a.s.c;
            if (yb0Var.e.getVisibility() == 0) {
                f = yb0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f7 = (1.0f - f) * f6;
            int i2 = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
            a aVar = yb0Var.I;
            if (i2 != 0) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(yb0Var.I.getX(), yb0Var.I.getY());
                if (f7 != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, yb0Var.I.getMeasuredWidth(), yb0Var.I.getMeasuredHeight(), (int) (f7 * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                yb0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (yb0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        yb0 yb0Var = this.s0;
        Paint paint = yb0Var.P;
        if (view != yb0Var.I) {
            aVar = ((e) yb0Var).actionBar;
            if (view == aVar && yb0Var.O > 0.0f) {
                paint.setColor(ctb.w0(null, ctb.d6, false));
                paint.setAlpha((int) (yb0Var.O * 255.0f));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
                ((ActionBarLayout) yb0Var.getParentLayout()).n(canvas2, (int) (yb0Var.O * 255.0f), view.getMeasuredHeight());
            } else {
                canvas2 = canvas;
            }
            return super.drawChild(canvas2, view, j);
        }
        return true;
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.m0.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s0.O == 0.0f) {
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
        Q();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        yb0 yb0Var = this.s0;
        float f2 = 0.0f;
        if (z != yb0Var.V) {
            yb0Var.V = z;
            gl.C2(yb0Var.a);
            gl.V2(yb0Var.getParentActivity(), yb0Var.getClassGuid());
            if (yb0Var.V) {
                yb0Var.m0(false, 0.0f);
                yb0Var.a.setExpanded(false);
                addView(yb0Var.a, 0, uxe.c(-1.0f, -1));
            } else {
                yb0Var.r.addView(yb0Var.a, 0, uxe.c(-2.0f, -1));
            }
            gl.W2(yb0Var.getParentActivity(), yb0Var.getClassGuid());
        }
        if (yb0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) yb0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) yb0Var.y.getLayoutParams()).rightMargin = gl.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) yb0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb0Var.W.getLayoutParams()).topMargin = gl.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).bottomMargin = gl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb0Var.y.getLayoutParams()).rightMargin = gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) yb0Var.X.getLayoutParams()).topMargin = gl.M(10.0f);
            ((ViewGroup.MarginLayoutParams) yb0Var.W.getLayoutParams()).topMargin = gl.M(18.0f);
        }
        boolean z3 = yb0Var.M;
        if (this.f >= gl.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        yb0Var.M = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (yb0Var.M) {
                aVar = ((e) yb0Var).actionBar;
                i3 = gl.M(8.0f) + aVar.getMeasuredHeight() + (-yb0Var.b.getTop());
            } else {
                i3 = 0;
            }
            qtb qtbVar = yb0Var.r;
            qtbVar.setTranslationY((qtbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = yb0Var.M;
            if (!yb0Var.V) {
                float f3 = yb0Var.O;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                yb0Var.N = ValueAnimator.ofFloat(f3, f);
                float f4 = ((yb0Var.d - yb0Var.c) - gl.m) * yb0Var.F;
                if (z4) {
                    yb0Var.a.setExpanded(false);
                    f4 = yb0Var.r.getTranslationY();
                } else {
                    f2 = yb0Var.r.getTranslationY();
                }
                if (yb0Var.G && !z4) {
                    yb0Var.a.setExpanded(true);
                } else {
                    yb0Var.G = false;
                }
                yb0Var.N.addUpdateListener(new sb0(yb0Var, f4, f2, z4));
                yb0Var.N.addListener(new lb0(yb0Var, (byte) 1));
                yb0Var.N.setDuration(250L);
                yb0Var.N.setInterpolator(gb.w);
                yb0Var.N.start();
            }
        }
        super.onMeasure(i, i2);
        yb0Var.c = yb0Var.a.getMeasuredHeight();
        yb0Var.d = yb0Var.a.getMeasuredWidth();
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
        yb0 yb0Var = this.n0;
        if (yb0Var.O <= 0.0f && !yb0Var.V && i2 > 0 && yb0Var.F > 0.0f) {
            yb0Var.g0();
            yb0Var.m0(true, Utilities.i(yb0Var.F - (i2 / yb0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        yb0 yb0Var = this.n0;
        if (yb0Var.O <= 0.0f && !yb0Var.V && i4 != 0) {
            yb0Var.g0();
            yb0Var.m0(true, Utilities.i(yb0Var.F - (i4 / yb0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.m0.b = i;
        this.n0.g0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        yb0 yb0Var = this.n0;
        if (yb0Var.O <= 0.0f && !yb0Var.V) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.m0.b = 0;
        yb0 yb0Var = this.n0;
        if (yb0Var.F > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        yb0Var.k0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        yb0 yb0Var = this.s0;
        if (!yb0Var.L.b(motionEvent)) {
            if (!yb0Var.V) {
                if (motionEvent.getAction() == 0) {
                    rb0 rb0Var = yb0Var.b;
                    Rect rect = gl.Q;
                    rb0Var.getHitRect(rect);
                    rect.offset(0, (int) yb0Var.r.getY());
                    if (yb0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.o0 = true;
                        motionEvent.getX();
                        this.r0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.o0) || this.p0)) {
                    float f = this.r0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > gl.e) {
                            this.o0 = false;
                            this.p0 = true;
                            this.q0 = yb0Var.F;
                            motionEvent.getX();
                            this.r0 = motionEvent.getY();
                        }
                    } else {
                        yb0Var.m0(true, Utilities.i(((-(f - motionEvent.getY())) / yb0Var.d) + this.q0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.p0) {
                        if (yb0Var.F > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yb0Var.k0(z, false, false);
                    }
                    this.o0 = false;
                    this.p0 = false;
                }
            }
            if (!this.p0 && !super.onTouchEvent(motionEvent) && !this.o0) {
                return false;
            }
        }
        return true;
    }
}
